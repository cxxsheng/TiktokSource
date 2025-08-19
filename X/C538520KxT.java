package X;

import Y.ARunnableS79S0300000_12;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.permission.IAdPermissionDepend;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0KxT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C538520KxT implements IAdPermissionDepend {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0072  */
    @Override // com.bytedance.android.ad.sdk.api.permission.IAdPermissionDepend
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean hasPermissions(android.content.Context r15, java.util.List<java.lang.String> r16) {
        /*
            r14 = this;
            java.lang.String r0 = "context"
            r10 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "permissions"
            r1 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.util.Iterator r5 = r1.iterator()
        L11:
            boolean r0 = r5.hasNext()
            r2 = 1
            if (r0 == 0) goto L77
            java.lang.Object r4 = r5.next()
            java.lang.String r4 = (java.lang.String) r4
            r1 = 102608(0x190d0, float:1.43784E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r10)
            r3 = 0
            if (r0 != 0) goto L72
            java.lang.Object[] r11 = new java.lang.Object[r2]
            r11[r3] = r4
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r10, r11)
            if (r0 != 0) goto L72
            com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r6.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r13.<init>(r3, r0)
            r2 = -537063600(0xffffffffdffd0f50, float:-3.6469763E19)
            java.lang.String r1 = java.lang.String.valueOf(r2)
            java.lang.String r0 = "auto_cert_"
            java.lang.String r0 = r0.concat(r1)
            r13.proxyCallerToken = r0
            r13.setHashTokenValue(r2)
            r13.psm = r3
            r7 = 102608(0x190d0, float:1.43784E-40)
            java.lang.String r8 = "android/content/Context"
            java.lang.String r9 = "checkSelfPermission"
            java.lang.String r12 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L72
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L6f:
            if (r0 == 0) goto L11
            return r3
        L72:
            int r0 = r10.checkSelfPermission(r4)
            goto L6f
        L77:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C538520KxT.hasPermissions(android.content.Context, java.util.List):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, X.0KxV] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, X.0KxV, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // com.bytedance.android.ad.sdk.api.permission.IAdPermissionDepend
    public boolean requestPermission(Activity activity, List<String> permissions, C0KY8 callback) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (hasPermissions(activity, permissions)) {
            callback.onResult(true, permissions, CollectionsKt__CollectionsKt.emptyList());
            return true;
        }
        if (activity.isFinishing()) {
            callback.onResult(false, CollectionsKt__CollectionsKt.emptyList(), permissions);
            return false;
        }
        ?? r6 = 0;
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            try {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("AdPermissionRequestFragment");
                if (fragmentFindFragmentByTag instanceof C538540KxV) {
                    r6 = (C538540KxV) fragmentFindFragmentByTag;
                }
                objectRef.element = r6;
                if (r6 != 0) {
                    r6.c = callback;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_fragmentRequestPermissions(r6, (String[]) permissions.toArray(new String[0]), r6.hashCode());
                    return true;
                }
                objectRef.element = new C538540KxV();
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.add((Fragment) objectRef.element, "AdPermissionRequestFragment");
                fragmentTransactionBeginTransaction.runOnCommit(new ARunnableS79S0300000_12(objectRef, callback, permissions, 3));
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.sd.im.per.AdPermissionDepend", "repe", "java/lang/Exception", ProfileManager.VERSION);
                callback.onResult(false, CollectionsKt__CollectionsKt.emptyList(), permissions);
                return false;
            }
        }
        callback.onResult(false, CollectionsKt__CollectionsKt.emptyList(), permissions);
        return false;
    }
}
