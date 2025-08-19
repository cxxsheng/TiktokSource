package X;

import android.content.Context;
import com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.permission.CGPermissionListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JFe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C493070JFe implements CGPermissionListener {
    public final BdpAppContext LIZ;

    public C493070JFe(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v2 */
    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.permission.CGPermissionListener
    public final void requestPermissionList(final List<String> permissionList, final Function1<? super List<Integer>, Unit> requestResultCallback) {
        Intrinsics.checkNotNullParameter(permissionList, "permissionList");
        Intrinsics.checkNotNullParameter(requestResultCallback, "requestResultCallback");
        int i = 1;
        BdpLogger.i("XGroundPermissionListener", "XGround requestPermissionList");
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setAutoSystemAuth(true);
        AppPermissionRequest.RequestExtra requestExtraBuild = builder.build();
        final ArrayList arrayList = new ArrayList();
        int size = permissionList.size();
        final int i2 = 0;
        while (i2 < size) {
            BdpPermission bdpPermission = MiniGamePermissions.LOCATION;
            String str = permissionList.get(i2);
            switch (str.hashCode()) {
                case -1611296843:
                    str.equals("LOCATION");
                    continue;
                    AppPermissionRequest appPermissionRequest = new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(bdpPermission), requestExtraBuild);
                    Object[] objArr = new Object[i];
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AppPermissionSerialRequester ");
                    sb.append(bdpPermission.getNameId());
                    objArr[0] = StringBuilderCache.release(sb);
                    BdpLogger.i("XGroundPermissionListener", objArr);
                    new AppPermissionSerialRequester(this.LIZ, appPermissionRequest, i, "bpea-miniapp_AppPermissionSerialRequester_permission").request(new AppPermissionSerialRequester.SerialAuthCallback() { // from class: X.0JFd
                        @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                        public final void onDenied(AppPermissionResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("AppPermissionSerialRequester back onDenied for ");
                            sb2.append(i2);
                            BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb2));
                            arrayList.add(0);
                            if (arrayList.size() == permissionList.size()) {
                                if (arrayList.contains(0)) {
                                    ToastUtils toastUtils = ToastUtils.INSTANCE;
                                    Context applicationContext = this.LIZ.getApplicationContext().getApplicationContext();
                                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                                    toastUtils.showToast(applicationContext, "暂无权限", 0);
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("requestResultCallback res ");
                                sb3.append(arrayList);
                                BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb3));
                                requestResultCallback.invoke(arrayList);
                            }
                        }

                        @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                        public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("AppPermissionSerialRequester back onFail for ");
                            sb2.append(i2);
                            BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb2));
                            arrayList.add(0);
                            if (arrayList.size() == permissionList.size()) {
                                if (arrayList.contains(0)) {
                                    ToastUtils toastUtils = ToastUtils.INSTANCE;
                                    Context applicationContext = this.LIZ.getApplicationContext().getApplicationContext();
                                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                                    toastUtils.showToast(applicationContext, "暂无权限", 0);
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("requestResultCallback res ");
                                sb3.append(arrayList);
                                BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb3));
                                requestResultCallback.invoke(arrayList);
                            }
                        }

                        @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                        public final void onGranted(AppPermissionResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("AppPermissionSerialRequester back onGranted for ");
                            sb2.append(i2);
                            BdpLogger.i("XGroundPermissionListener", StringBuilderCache.release(sb2));
                            arrayList.add(1);
                            if (arrayList.size() == permissionList.size()) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("requestResultCallback res ");
                                sb3.append(arrayList);
                                BdpLogger.i("XGroundPermissionListener", StringBuilderCache.release(sb3));
                                requestResultCallback.invoke(arrayList);
                            }
                        }
                    });
                    i2++;
                    i = 1;
                case 523054916:
                    if (!str.equals("WRITE_MEDIA")) {
                    }
                    AppPermissionRequest appPermissionRequest2 = new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(bdpPermission), requestExtraBuild);
                    Object[] objArr2 = new Object[i];
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("AppPermissionSerialRequester ");
                    sb2.append(bdpPermission.getNameId());
                    objArr2[0] = StringBuilderCache.release(sb2);
                    BdpLogger.i("XGroundPermissionListener", objArr2);
                    new AppPermissionSerialRequester(this.LIZ, appPermissionRequest2, i, "bpea-miniapp_AppPermissionSerialRequester_permission").request(new AppPermissionSerialRequester.SerialAuthCallback() { // from class: X.0JFd
                        @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                        public final void onDenied(AppPermissionResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            StringBuilder sb22 = StringBuilderCache.get();
                            sb22.append("AppPermissionSerialRequester back onDenied for ");
                            sb22.append(i2);
                            BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb22));
                            arrayList.add(0);
                            if (arrayList.size() == permissionList.size()) {
                                if (arrayList.contains(0)) {
                                    ToastUtils toastUtils = ToastUtils.INSTANCE;
                                    Context applicationContext = this.LIZ.getApplicationContext().getApplicationContext();
                                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                                    toastUtils.showToast(applicationContext, "暂无权限", 0);
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("requestResultCallback res ");
                                sb3.append(arrayList);
                                BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb3));
                                requestResultCallback.invoke(arrayList);
                            }
                        }

                        @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                        public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            StringBuilder sb22 = StringBuilderCache.get();
                            sb22.append("AppPermissionSerialRequester back onFail for ");
                            sb22.append(i2);
                            BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb22));
                            arrayList.add(0);
                            if (arrayList.size() == permissionList.size()) {
                                if (arrayList.contains(0)) {
                                    ToastUtils toastUtils = ToastUtils.INSTANCE;
                                    Context applicationContext = this.LIZ.getApplicationContext().getApplicationContext();
                                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                                    toastUtils.showToast(applicationContext, "暂无权限", 0);
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("requestResultCallback res ");
                                sb3.append(arrayList);
                                BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb3));
                                requestResultCallback.invoke(arrayList);
                            }
                        }

                        @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                        public final void onGranted(AppPermissionResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            StringBuilder sb22 = StringBuilderCache.get();
                            sb22.append("AppPermissionSerialRequester back onGranted for ");
                            sb22.append(i2);
                            BdpLogger.i("XGroundPermissionListener", StringBuilderCache.release(sb22));
                            arrayList.add(1);
                            if (arrayList.size() == permissionList.size()) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("requestResultCallback res ");
                                sb3.append(arrayList);
                                BdpLogger.i("XGroundPermissionListener", StringBuilderCache.release(sb3));
                                requestResultCallback.invoke(arrayList);
                            }
                        }
                    });
                    i2++;
                    i = 1;
                    break;
                case 1107437128:
                    if (str.equals("RECORD_AUDIO")) {
                        bdpPermission = MiniGamePermissions.RECORD_AUDIO;
                    } else {
                        continue;
                    }
                    AppPermissionRequest appPermissionRequest22 = new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(bdpPermission), requestExtraBuild);
                    Object[] objArr22 = new Object[i];
                    StringBuilder sb22 = StringBuilderCache.get();
                    sb22.append("AppPermissionSerialRequester ");
                    sb22.append(bdpPermission.getNameId());
                    objArr22[0] = StringBuilderCache.release(sb22);
                    BdpLogger.i("XGroundPermissionListener", objArr22);
                    new AppPermissionSerialRequester(this.LIZ, appPermissionRequest22, i, "bpea-miniapp_AppPermissionSerialRequester_permission").request(new AppPermissionSerialRequester.SerialAuthCallback() { // from class: X.0JFd
                        @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                        public final void onDenied(AppPermissionResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            StringBuilder sb222 = StringBuilderCache.get();
                            sb222.append("AppPermissionSerialRequester back onDenied for ");
                            sb222.append(i2);
                            BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb222));
                            arrayList.add(0);
                            if (arrayList.size() == permissionList.size()) {
                                if (arrayList.contains(0)) {
                                    ToastUtils toastUtils = ToastUtils.INSTANCE;
                                    Context applicationContext = this.LIZ.getApplicationContext().getApplicationContext();
                                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                                    toastUtils.showToast(applicationContext, "暂无权限", 0);
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("requestResultCallback res ");
                                sb3.append(arrayList);
                                BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb3));
                                requestResultCallback.invoke(arrayList);
                            }
                        }

                        @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                        public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            StringBuilder sb222 = StringBuilderCache.get();
                            sb222.append("AppPermissionSerialRequester back onFail for ");
                            sb222.append(i2);
                            BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb222));
                            arrayList.add(0);
                            if (arrayList.size() == permissionList.size()) {
                                if (arrayList.contains(0)) {
                                    ToastUtils toastUtils = ToastUtils.INSTANCE;
                                    Context applicationContext = this.LIZ.getApplicationContext().getApplicationContext();
                                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                                    toastUtils.showToast(applicationContext, "暂无权限", 0);
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("requestResultCallback res ");
                                sb3.append(arrayList);
                                BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb3));
                                requestResultCallback.invoke(arrayList);
                            }
                        }

                        @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                        public final void onGranted(AppPermissionResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            StringBuilder sb222 = StringBuilderCache.get();
                            sb222.append("AppPermissionSerialRequester back onGranted for ");
                            sb222.append(i2);
                            BdpLogger.i("XGroundPermissionListener", StringBuilderCache.release(sb222));
                            arrayList.add(1);
                            if (arrayList.size() == permissionList.size()) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("requestResultCallback res ");
                                sb3.append(arrayList);
                                BdpLogger.i("XGroundPermissionListener", StringBuilderCache.release(sb3));
                                requestResultCallback.invoke(arrayList);
                            }
                        }
                    });
                    i2++;
                    i = 1;
                case 1237722075:
                    if (!str.equals("READ_MEDIA")) {
                    }
                    AppPermissionRequest appPermissionRequest222 = new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(bdpPermission), requestExtraBuild);
                    Object[] objArr222 = new Object[i];
                    StringBuilder sb222 = StringBuilderCache.get();
                    sb222.append("AppPermissionSerialRequester ");
                    sb222.append(bdpPermission.getNameId());
                    objArr222[0] = StringBuilderCache.release(sb222);
                    BdpLogger.i("XGroundPermissionListener", objArr222);
                    new AppPermissionSerialRequester(this.LIZ, appPermissionRequest222, i, "bpea-miniapp_AppPermissionSerialRequester_permission").request(new AppPermissionSerialRequester.SerialAuthCallback() { // from class: X.0JFd
                        @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                        public final void onDenied(AppPermissionResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            StringBuilder sb2222 = StringBuilderCache.get();
                            sb2222.append("AppPermissionSerialRequester back onDenied for ");
                            sb2222.append(i2);
                            BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb2222));
                            arrayList.add(0);
                            if (arrayList.size() == permissionList.size()) {
                                if (arrayList.contains(0)) {
                                    ToastUtils toastUtils = ToastUtils.INSTANCE;
                                    Context applicationContext = this.LIZ.getApplicationContext().getApplicationContext();
                                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                                    toastUtils.showToast(applicationContext, "暂无权限", 0);
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("requestResultCallback res ");
                                sb3.append(arrayList);
                                BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb3));
                                requestResultCallback.invoke(arrayList);
                            }
                        }

                        @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                        public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            StringBuilder sb2222 = StringBuilderCache.get();
                            sb2222.append("AppPermissionSerialRequester back onFail for ");
                            sb2222.append(i2);
                            BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb2222));
                            arrayList.add(0);
                            if (arrayList.size() == permissionList.size()) {
                                if (arrayList.contains(0)) {
                                    ToastUtils toastUtils = ToastUtils.INSTANCE;
                                    Context applicationContext = this.LIZ.getApplicationContext().getApplicationContext();
                                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                                    toastUtils.showToast(applicationContext, "暂无权限", 0);
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("requestResultCallback res ");
                                sb3.append(arrayList);
                                BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb3));
                                requestResultCallback.invoke(arrayList);
                            }
                        }

                        @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                        public final void onGranted(AppPermissionResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            StringBuilder sb2222 = StringBuilderCache.get();
                            sb2222.append("AppPermissionSerialRequester back onGranted for ");
                            sb2222.append(i2);
                            BdpLogger.i("XGroundPermissionListener", StringBuilderCache.release(sb2222));
                            arrayList.add(1);
                            if (arrayList.size() == permissionList.size()) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("requestResultCallback res ");
                                sb3.append(arrayList);
                                BdpLogger.i("XGroundPermissionListener", StringBuilderCache.release(sb3));
                                requestResultCallback.invoke(arrayList);
                            }
                        }
                    });
                    i2++;
                    i = 1;
                    break;
                default:
                    AppPermissionRequest appPermissionRequest2222 = new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(bdpPermission), requestExtraBuild);
                    Object[] objArr2222 = new Object[i];
                    StringBuilder sb2222 = StringBuilderCache.get();
                    sb2222.append("AppPermissionSerialRequester ");
                    sb2222.append(bdpPermission.getNameId());
                    objArr2222[0] = StringBuilderCache.release(sb2222);
                    BdpLogger.i("XGroundPermissionListener", objArr2222);
                    new AppPermissionSerialRequester(this.LIZ, appPermissionRequest2222, i, "bpea-miniapp_AppPermissionSerialRequester_permission").request(new AppPermissionSerialRequester.SerialAuthCallback() { // from class: X.0JFd
                        @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                        public final void onDenied(AppPermissionResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            StringBuilder sb22222 = StringBuilderCache.get();
                            sb22222.append("AppPermissionSerialRequester back onDenied for ");
                            sb22222.append(i2);
                            BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb22222));
                            arrayList.add(0);
                            if (arrayList.size() == permissionList.size()) {
                                if (arrayList.contains(0)) {
                                    ToastUtils toastUtils = ToastUtils.INSTANCE;
                                    Context applicationContext = this.LIZ.getApplicationContext().getApplicationContext();
                                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                                    toastUtils.showToast(applicationContext, "暂无权限", 0);
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("requestResultCallback res ");
                                sb3.append(arrayList);
                                BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb3));
                                requestResultCallback.invoke(arrayList);
                            }
                        }

                        @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                        public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            StringBuilder sb22222 = StringBuilderCache.get();
                            sb22222.append("AppPermissionSerialRequester back onFail for ");
                            sb22222.append(i2);
                            BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb22222));
                            arrayList.add(0);
                            if (arrayList.size() == permissionList.size()) {
                                if (arrayList.contains(0)) {
                                    ToastUtils toastUtils = ToastUtils.INSTANCE;
                                    Context applicationContext = this.LIZ.getApplicationContext().getApplicationContext();
                                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                                    toastUtils.showToast(applicationContext, "暂无权限", 0);
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("requestResultCallback res ");
                                sb3.append(arrayList);
                                BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb3));
                                requestResultCallback.invoke(arrayList);
                            }
                        }

                        @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                        public final void onGranted(AppPermissionResult result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            StringBuilder sb22222 = StringBuilderCache.get();
                            sb22222.append("AppPermissionSerialRequester back onGranted for ");
                            sb22222.append(i2);
                            BdpLogger.i("XGroundPermissionListener", StringBuilderCache.release(sb22222));
                            arrayList.add(1);
                            if (arrayList.size() == permissionList.size()) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("requestResultCallback res ");
                                sb3.append(arrayList);
                                BdpLogger.i("XGroundPermissionListener", StringBuilderCache.release(sb3));
                                requestResultCallback.invoke(arrayList);
                            }
                        }
                    });
                    i2++;
                    i = 1;
            }
            bdpPermission = MiniGamePermissions.ALBUM;
            AppPermissionRequest appPermissionRequest22222 = new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(bdpPermission), requestExtraBuild);
            Object[] objArr22222 = new Object[i];
            StringBuilder sb22222 = StringBuilderCache.get();
            sb22222.append("AppPermissionSerialRequester ");
            sb22222.append(bdpPermission.getNameId());
            objArr22222[0] = StringBuilderCache.release(sb22222);
            BdpLogger.i("XGroundPermissionListener", objArr22222);
            new AppPermissionSerialRequester(this.LIZ, appPermissionRequest22222, i, "bpea-miniapp_AppPermissionSerialRequester_permission").request(new AppPermissionSerialRequester.SerialAuthCallback() { // from class: X.0JFd
                @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                public final void onDenied(AppPermissionResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    StringBuilder sb222222 = StringBuilderCache.get();
                    sb222222.append("AppPermissionSerialRequester back onDenied for ");
                    sb222222.append(i2);
                    BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb222222));
                    arrayList.add(0);
                    if (arrayList.size() == permissionList.size()) {
                        if (arrayList.contains(0)) {
                            ToastUtils toastUtils = ToastUtils.INSTANCE;
                            Context applicationContext = this.LIZ.getApplicationContext().getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                            toastUtils.showToast(applicationContext, "暂无权限", 0);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("requestResultCallback res ");
                        sb3.append(arrayList);
                        BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb3));
                        requestResultCallback.invoke(arrayList);
                    }
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    StringBuilder sb222222 = StringBuilderCache.get();
                    sb222222.append("AppPermissionSerialRequester back onFail for ");
                    sb222222.append(i2);
                    BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb222222));
                    arrayList.add(0);
                    if (arrayList.size() == permissionList.size()) {
                        if (arrayList.contains(0)) {
                            ToastUtils toastUtils = ToastUtils.INSTANCE;
                            Context applicationContext = this.LIZ.getApplicationContext().getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                            toastUtils.showToast(applicationContext, "暂无权限", 0);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("requestResultCallback res ");
                        sb3.append(arrayList);
                        BdpLogger.e("XGroundPermissionListener", StringBuilderCache.release(sb3));
                        requestResultCallback.invoke(arrayList);
                    }
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
                public final void onGranted(AppPermissionResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    StringBuilder sb222222 = StringBuilderCache.get();
                    sb222222.append("AppPermissionSerialRequester back onGranted for ");
                    sb222222.append(i2);
                    BdpLogger.i("XGroundPermissionListener", StringBuilderCache.release(sb222222));
                    arrayList.add(1);
                    if (arrayList.size() == permissionList.size()) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("requestResultCallback res ");
                        sb3.append(arrayList);
                        BdpLogger.i("XGroundPermissionListener", StringBuilderCache.release(sb3));
                        requestResultCallback.invoke(arrayList);
                    }
                }
            });
            i2++;
            i = 1;
        }
    }
}
