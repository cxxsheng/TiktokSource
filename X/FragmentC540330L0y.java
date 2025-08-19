package X;

import android.app.Fragment;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.permission.Permissions;

/* renamed from: X.0L0y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class FragmentC540330L0y extends Fragment {
    public Permissions.Callback a;

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean zPush = SceneContextTracker.push(this, "onCreate", "fragment");
        super.onCreate(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_PermissionLancet_requestPermissionsFragment(this, getArguments().getStringArray("permissions"), 1);
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005e  */
    @Override // android.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRequestPermissionsResult(int r11, java.lang.String[] r12, int[] r13) {
        /*
            r10 = this;
            r2 = 102612(0x190d4, float:1.4379E-40)
            r6 = r10
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L5e
            r0 = 3
            java.lang.Object[] r7 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            r1 = 0
            r7[r1] = r0
            r0 = 1
            r7[r0] = r12
            r0 = 2
            r7[r0] = r13
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L5e
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I[Ljava/lang/String;[I)V"
            r9.<init>(r1, r0)
            r0 = 417196104(0x18dde848, float:5.7361705E-24)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 102612(0x190d4, float:1.4379E-40)
            java.lang.String r4 = "android/app/Fragment"
            java.lang.String r5 = "onRequestPermissionsResult"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L5e
        L47:
            com.ss.android.ugc.aweme.permission.Permissions$Callback r0 = r6.a
            if (r0 == 0) goto L4e
            r0.onRequestPermissionResult(r12, r13)
        L4e:
            android.app.FragmentManager r0 = r6.getFragmentManager()
            android.app.FragmentTransaction r0 = r0.beginTransaction()
            android.app.FragmentTransaction r0 = r0.remove(r6)
            r0.commitAllowingStateLoss()
            return
        L5e:
            super.onRequestPermissionsResult(r11, r12, r13)
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: X.FragmentC540330L0y.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }
}
