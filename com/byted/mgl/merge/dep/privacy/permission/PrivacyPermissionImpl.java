package com.byted.mgl.merge.dep.privacy.permission;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import com.byted.mgl.merge.dep.privacy.permission.request.SysPermitRequester;
import com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.IPrivacyPermission;
import com.byted.mgl.merge.service.api.privacy.permission.OnGlobalPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.bdp.serviceapi.defaults.log.BdpLogService;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.SoftReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PrivacyPermissionImpl implements IPrivacyPermission {
    public static final PrivacyPermissionImpl INSTANCE = new PrivacyPermissionImpl();
    public static final Set<String> mPendingRequests = new HashSet(1);
    public static final Set<String> mPermissions = new HashSet(1);
    public static final ArrayList<SoftReference<AbsPermitListener>> mPermitListeners = new ArrayList<>();
    public static final CopyOnWriteArrayList<SoftReference<OnGlobalPermitListener>> mGlobalPermitListeners = new CopyOnWriteArrayList<>();

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object obj;
        Field[] fields = Manifest.permission.class.getFields();
        Intrinsics.checkNotNullExpressionValue(fields, "fields");
        for (Field field : fields) {
            try {
                obj = field.get("");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            } catch (IllegalAccessException unused) {
                obj = null;
            }
            mPermissions.add(obj);
        }
    }

    @Override // com.byted.mgl.merge.service.api.privacy.permission.IPrivacyPermission
    public synchronized void addPermissionResultListener(OnGlobalPermitListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        mGlobalPermitListeners.add(new SoftReference<>(listener));
    }

    private final void unregisterPermitListener(AbsPermitListener absPermitListener) {
        Iterator<SoftReference<AbsPermitListener>> it = mPermitListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "mPermitListeners.iterator()");
        while (it.hasNext()) {
            SoftReference<AbsPermitListener> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
            SoftReference<AbsPermitListener> softReference = next;
            if (softReference.get() == absPermitListener || softReference.get() == null) {
                mPermitListeners.remove(softReference);
            }
        }
    }

    @Override // com.byted.mgl.merge.service.api.privacy.permission.IPrivacyPermission
    public synchronized void removePermissionResultListener(OnGlobalPermitListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator<SoftReference<OnGlobalPermitListener>> it = mGlobalPermitListeners.iterator();
        while (it.hasNext()) {
            SoftReference<OnGlobalPermitListener> next = it.next();
            if (next.get() == null || Intrinsics.areEqual(next.get(), listener)) {
                mGlobalPermitListeners.remove(next);
            }
        }
    }

    private final void registerPermitListener(Set<String> set, AbsPermitListener absPermitListener) {
        if (absPermitListener == null) {
            return;
        }
        absPermitListener.registerPermissions(set);
        mPermitListeners.add(new SoftReference<>(absPermitListener));
    }

    private final void requestPermission(final Activity activity, final String[] strArr) {
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).runOnUIThread(new Runnable() { // from class: com.byted.mgl.merge.dep.privacy.permission.PrivacyPermissionImpl.requestPermission.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SysPermitRequester sysPermitRequester = SysPermitRequester.INSTANCE;
                final Activity activity2 = activity;
                sysPermitRequester.requestPermissions(activity2, strArr, new SysPermitRequester.ResultCallback() { // from class: com.byted.mgl.merge.dep.privacy.permission.PrivacyPermissionImpl.requestPermission.1.1
                    @Override // com.byted.mgl.merge.dep.privacy.permission.request.SysPermitRequester.ResultCallback
                    public void onPermissionResult(String[] permissions, int[] grantResults) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
                        PrivacyPermissionImpl.INSTANCE.notifyPermissionsChange(activity2, permissions, grantResults);
                    }
                });
            }
        });
    }

    @Override // com.byted.mgl.merge.service.api.privacy.permission.IPrivacyPermission
    public synchronized boolean hasPermissions(Context context, String[] permissions) {
        boolean zHasPermission;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        zHasPermission = true;
        for (String str : permissions) {
            zHasPermission &= hasPermission(context, str);
        }
        return zHasPermission;
    }

    private final void callbackGlobalPermitResult(String str, PermitResult.Type type) {
        CopyOnWriteArrayList<SoftReference<OnGlobalPermitListener>> copyOnWriteArrayList = mGlobalPermitListeners;
        if (!copyOnWriteArrayList.isEmpty()) {
            Iterator<SoftReference<OnGlobalPermitListener>> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                SoftReference<OnGlobalPermitListener> next = it.next();
                OnGlobalPermitListener onGlobalPermitListener = next.get();
                if (onGlobalPermitListener == null) {
                    mGlobalPermitListeners.remove(next);
                } else {
                    onGlobalPermitListener.onPermissionResult(str, type);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    @Override // com.byted.mgl.merge.service.api.privacy.permission.IPrivacyPermission
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean hasPermission(android.content.Context r4, java.lang.String r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r0 = "permission"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)     // Catch: java.lang.Throwable -> L3c
            boolean r0 = com.bytedance.bdp.bdpbase.util.DevicesUtil.isMiui()     // Catch: java.lang.Throwable -> L3c
            r2 = 0
            if (r0 == 0) goto L29
            com.byted.mgl.merge.dep.privacy.permission.PermitCompat r1 = com.byted.mgl.merge.dep.privacy.permission.PermitCompat.INSTANCE     // Catch: java.lang.Throwable -> L3c
            boolean r0 = r1.checkPermissionForMiUI(r4, r5)     // Catch: java.lang.Throwable -> L3c
            if (r0 == 0) goto L3a
            int r0 = r1.checkSelfPermission(r4, r5)     // Catch: java.lang.Throwable -> L3c
            if (r0 == 0) goto L39
            java.util.Set<java.lang.String> r0 = com.byted.mgl.merge.dep.privacy.permission.PrivacyPermissionImpl.mPermissions     // Catch: java.lang.Throwable -> L3c
            boolean r0 = r0.contains(r5)     // Catch: java.lang.Throwable -> L3c
            if (r0 != 0) goto L3a
            goto L39
        L29:
            com.byted.mgl.merge.dep.privacy.permission.PermitCompat r0 = com.byted.mgl.merge.dep.privacy.permission.PermitCompat.INSTANCE     // Catch: java.lang.Throwable -> L3c
            int r0 = r0.checkSelfPermission(r4, r5)     // Catch: java.lang.Throwable -> L3c
            if (r0 == 0) goto L39
            java.util.Set<java.lang.String> r0 = com.byted.mgl.merge.dep.privacy.permission.PrivacyPermissionImpl.mPermissions     // Catch: java.lang.Throwable -> L3c
            boolean r0 = r0.contains(r5)     // Catch: java.lang.Throwable -> L3c
            if (r0 != 0) goto L3a
        L39:
            r2 = 1
        L3a:
            monitor-exit(r3)
            return r2
        L3c:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.mgl.merge.dep.privacy.permission.PrivacyPermissionImpl.hasPermission(android.content.Context, java.lang.String):boolean");
    }

    private final void callbackGlobalPermitNeverAsk(String[] strArr, int[] iArr, String[] strArr2) {
        CopyOnWriteArrayList<SoftReference<OnGlobalPermitListener>> copyOnWriteArrayList = mGlobalPermitListeners;
        if (!copyOnWriteArrayList.isEmpty()) {
            Iterator<SoftReference<OnGlobalPermitListener>> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                SoftReference<OnGlobalPermitListener> next = it.next();
                OnGlobalPermitListener onGlobalPermitListener = next.get();
                if (onGlobalPermitListener == null) {
                    mGlobalPermitListeners.remove(next);
                } else {
                    onGlobalPermitListener.onPermissionNeverAsk(strArr, iArr, strArr2);
                }
            }
        }
    }

    private final void doPermitBeforeAndroidM(Activity activity, Set<String> set, AbsPermitListener absPermitListener) {
        boolean zOnResult;
        for (String str : set) {
            if (absPermitListener != null) {
                try {
                    if (!mPermissions.contains(str)) {
                        PermitResult.Type type = PermitResult.Type.NOT_FOUND;
                        callbackGlobalPermitResult(str, type);
                        zOnResult = absPermitListener.onResult(str, type, false);
                    } else if (PermitCompat.INSTANCE.checkSelfPermission(activity, str) != 0) {
                        PermitResult.Type type2 = PermitResult.Type.DENIED;
                        callbackGlobalPermitResult(str, type2);
                        zOnResult = absPermitListener.onResult(str, type2, false);
                    } else {
                        PermitResult.Type type3 = PermitResult.Type.GRANTED;
                        callbackGlobalPermitResult(str, type3);
                        zOnResult = absPermitListener.onResult(str, type3, false);
                    }
                    if (zOnResult) {
                        break;
                    }
                } catch (Throwable th) {
                    BdpLogService bdpLogService = (BdpLogService) BdpManager.getInst().getService(BdpLogService.class);
                    if (bdpLogService != null) {
                        bdpLogService.e("privacy.def.permission", StackUtil.getStackInfoFromThrowable(th, 0, 10));
                    }
                }
            }
        }
        unregisterPermitListener(absPermitListener);
    }

    private final List<String> getPermissionsListToRequest(Activity activity, Set<String> set, AbsPermitListener absPermitListener) {
        ArrayList arrayList = new ArrayList(set.size());
        boolean z = false;
        for (String str : set) {
            if (!mPermissions.contains(str)) {
                PermitResult.Type type = PermitResult.Type.NOT_FOUND;
                callbackGlobalPermitResult(str, type);
                if (absPermitListener != null) {
                    absPermitListener.onResult(str, type, false);
                }
            } else if (!hasPermission(activity, str)) {
                if (!mPendingRequests.contains(str)) {
                    arrayList.add(str);
                } else {
                    z = true;
                }
            } else {
                PermitResult.Type type2 = PermitResult.Type.GRANTED;
                callbackGlobalPermitResult(str, type2);
                if (absPermitListener != null) {
                    absPermitListener.onResult(str, type2, false);
                }
            }
        }
        if (arrayList.isEmpty() && !z) {
            unregisterPermitListener(absPermitListener);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void notifyPermissionsChange(android.app.Activity r12, java.lang.String[] r13, int[] r14) {
        /*
            r11 = this;
            r4 = 1
            r3 = 0
            int r8 = r13.length     // Catch: java.lang.Throwable -> L7e
            r6 = 0
            r7 = 0
        L5:
            if (r7 >= r8) goto L6e
            r9 = r13[r7]     // Catch: java.lang.Throwable -> L7e
            r5 = r14[r7]     // Catch: java.lang.Throwable -> L7e
            r1 = -1
            if (r5 == r1) goto L22
            boolean r0 = com.bytedance.bdp.bdpbase.util.DevicesUtil.isMiui()     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto L20
            com.byted.mgl.merge.dep.privacy.permission.PermitCompat r0 = com.byted.mgl.merge.dep.privacy.permission.PermitCompat.INSTANCE     // Catch: java.lang.Throwable -> L7e
            boolean r0 = r0.checkPermissionForMiUI(r12, r9)     // Catch: java.lang.Throwable -> L7e
            if (r0 != 0) goto L20
            if (r5 == r1) goto L22
            r5 = -1
            goto L22
        L20:
            r2 = 0
            goto L36
        L22:
            com.byted.mgl.merge.dep.privacy.permission.PermitCompat r0 = com.byted.mgl.merge.dep.privacy.permission.PermitCompat.INSTANCE     // Catch: java.lang.Throwable -> L7e
            boolean r0 = r0.shouldShowRequestPermissionRationale(r12, r9)     // Catch: java.lang.Throwable -> L7e
            r2 = r0 ^ 1
            if (r2 == 0) goto L36
            if (r6 != 0) goto L33
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L7e
            r6.<init>()     // Catch: java.lang.Throwable -> L7e
        L33:
            r6.add(r9)     // Catch: java.lang.Throwable -> L7e
        L36:
            java.util.Set<java.lang.String> r0 = com.byted.mgl.merge.dep.privacy.permission.PrivacyPermissionImpl.mPendingRequests     // Catch: java.lang.Throwable -> L7e
            r0.remove(r9)     // Catch: java.lang.Throwable -> L7e
            if (r5 != 0) goto L3e
            goto L41
        L3e:
            com.byted.mgl.merge.service.api.privacy.permission.PermitResult$Type r0 = com.byted.mgl.merge.service.api.privacy.permission.PermitResult.Type.DENIED     // Catch: java.lang.Throwable -> L7e
            goto L43
        L41:
            com.byted.mgl.merge.service.api.privacy.permission.PermitResult$Type r0 = com.byted.mgl.merge.service.api.privacy.permission.PermitResult.Type.GRANTED     // Catch: java.lang.Throwable -> L7e
        L43:
            r11.callbackGlobalPermitResult(r9, r0)     // Catch: java.lang.Throwable -> L7e
            java.util.ArrayList<java.lang.ref.SoftReference<com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener>> r0 = com.byted.mgl.merge.dep.privacy.permission.PrivacyPermissionImpl.mPermitListeners     // Catch: java.lang.Throwable -> L7e
            java.util.Iterator r10 = r0.iterator()     // Catch: java.lang.Throwable -> L7e
        L4c:
            boolean r0 = r10.hasNext()     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto L6b
            java.lang.Object r1 = r10.next()     // Catch: java.lang.Throwable -> L7e
            java.lang.ref.SoftReference r1 = (java.lang.ref.SoftReference) r1     // Catch: java.lang.Throwable -> L7e
            java.lang.Object r0 = r1.get()     // Catch: java.lang.Throwable -> L7e
            com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener r0 = (com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener) r0     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto L66
            boolean r0 = r0.onResult(r9, r5, r2)     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto L4c
        L66:
            java.util.ArrayList<java.lang.ref.SoftReference<com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener>> r0 = com.byted.mgl.merge.dep.privacy.permission.PrivacyPermissionImpl.mPermitListeners     // Catch: java.lang.Throwable -> L7e
            r0.remove(r1)     // Catch: java.lang.Throwable -> L7e
        L6b:
            int r7 = r7 + 1
            goto L5
        L6e:
            if (r6 == 0) goto L88
            com.byted.mgl.merge.dep.privacy.permission.PrivacyPermissionImpl r1 = com.byted.mgl.merge.dep.privacy.permission.PrivacyPermissionImpl.INSTANCE     // Catch: java.lang.Throwable -> L7e
            java.lang.String[] r0 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L7e
            java.lang.Object[] r0 = r6.toArray(r0)     // Catch: java.lang.Throwable -> L7e
            java.lang.String[] r0 = (java.lang.String[]) r0     // Catch: java.lang.Throwable -> L7e
            r1.callbackGlobalPermitNeverAsk(r13, r14, r0)     // Catch: java.lang.Throwable -> L7e
            return
        L7e:
            r0 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r4]
            r1[r3] = r0
            java.lang.String r0 = "privacy.def.permission"
            com.tt.miniapphost.AppBrandLogger.e(r0, r1)
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.mgl.merge.dep.privacy.permission.PrivacyPermissionImpl.notifyPermissionsChange(android.app.Activity, java.lang.String[], int[]):void");
    }

    @Override // com.byted.mgl.merge.service.api.privacy.permission.IPrivacyPermission
    public void requestPermissions(Activity activity, String token, String[] permissions, AbsPermitListener absPermitListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        requestPermissions(activity, token, new LinkedHashSet(CollectionsKt__CollectionsKt.listOf(Arrays.copyOf(permissions, permissions.length))), absPermitListener);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:9|(1:19)(4:13|(4:16|(3:51|18|55)(1:54)|53|14)|52|20)|21|(2:23|(1:31))(7:35|(1:37)|48|38|(1:40)|43|44)|32|(1:34)|48|38|(0)|43|44) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e2, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e3, code lost:
    
        com.tt.miniapphost.AppBrandLogger.e("privacy.def.permission", "requestPermissionsIfNecessaryForResult", r3.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d1 A[Catch: all -> 0x00e2, TRY_LEAVE, TryCatch #0 {all -> 0x00e2, blocks: (B:38:0x00c2, B:40:0x00d1), top: B:48:0x00c2, outer: #1 }] */
    @Override // com.byted.mgl.merge.service.api.privacy.permission.IPrivacyPermission
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void requestPermissions(android.app.Activity r8, java.lang.String r9, java.util.Set<java.lang.String> r10, com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener r11) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.mgl.merge.dep.privacy.permission.PrivacyPermissionImpl.requestPermissions(android.app.Activity, java.lang.String, java.util.Set, com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener):void");
    }
}
