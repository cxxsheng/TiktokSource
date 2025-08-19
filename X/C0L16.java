package X;

import android.app.Fragment;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0L16, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L16 extends Fragment {
    public Function1<? super Boolean, Unit> a;

    @Override // android.app.Fragment
    public final /* synthetic */ void onDestroyView() {
        super.onDestroyView();
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean zPush = SceneContextTracker.push(this, "onCreate", "fragment");
        super.onCreate(bundle);
        C194855115e.LIZ("ReadContactsPermissionFragment: request start...");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_PermissionLancet_requestPermissionsFragment(this, new String[]{"android.permission.READ_CONTACTS"}, 1);
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
    @Override // android.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRequestPermissionsResult(int r12, java.lang.String[] r13, int[] r14) {
        /*
            r11 = this;
            r3 = 102612(0x190d4, float:1.4379E-40)
            r7 = r11
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            r2 = 0
            r1 = 1
            if (r0 != 0) goto L85
            r0 = 3
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r12)
            r8[r2] = r0
            r8[r1] = r13
            r0 = 2
            r8[r0] = r14
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L85
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I[Ljava/lang/String;[I)V"
            r10.<init>(r2, r0)
            r0 = -981700404(0xffffffffc57c70cc, float:-4039.0498)
            r10.setHashTokenValue(r0)
            r10.psm = r2
            r4 = 102612(0x190d4, float:1.4379E-40)
            java.lang.String r5 = "android/app/Fragment"
            java.lang.String r6 = "onRequestPermissionsResult"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L85
        L47:
            if (r12 != r1) goto L51
            int r0 = r14.length
            if (r0 == 0) goto L51
            r0 = r14[r2]
            if (r0 != 0) goto L51
            r2 = 1
        L51:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ReadContactsPermissionFragment: request result="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C194855115e.LIZ(r0)
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r1 = r7.a
            if (r1 == 0) goto L6f
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r1.invoke(r0)
        L6f:
            android.app.FragmentManager r0 = r7.getFragmentManager()
            if (r0 == 0) goto L84
            android.app.FragmentTransaction r0 = r0.beginTransaction()
            if (r0 == 0) goto L84
            android.app.FragmentTransaction r0 = r0.remove(r7)
            if (r0 == 0) goto L84
            r0.commitAllowingStateLoss()
        L84:
            return
        L85:
            super.onRequestPermissionsResult(r12, r13, r14)
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0L16.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }
}
