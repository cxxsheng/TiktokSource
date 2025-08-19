package X;

import Y.ARunnableS147S0000000_10;
import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import androidx.collection.RenamedSparseArrayCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.setting.LiveInfraSettingKeys;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.1Drx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class FragmentC2273461Drx extends Fragment {
    public final RenamedSparseArrayCompat<C2273491Ds0> a = new RenamedSparseArrayCompat<>();
    public final RenamedSparseArrayCompat<C2273491Ds0> b = new RenamedSparseArrayCompat<>();

    public static Intent LIZIZ(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("package:");
        sb.append(context.getPackageName());
        return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse(StringBuilderCache.release(sb)));
    }

    public final void LJI(final C2273491Ds0 c2273491Ds0) {
        C0WVT c0wvt = new C0WVT() { // from class: X.1Dry
            @Override // X.C0WVT
            public final void cancel() {
                c2273491Ds0.LIZIZ();
            }

            @Override // X.C0WVT
            public final void execute() {
                int iHashCode;
                FragmentC2273461Drx fragmentC2273461Drx = this.LIZIZ;
                C2273491Ds0 c2273491Ds02 = c2273491Ds0;
                fragmentC2273461Drx.getClass();
                String[] strArr = c2273491Ds02.LIZIZ;
                int i = 0;
                if (strArr != null) {
                    i = 1;
                    for (String str : strArr) {
                        if (str == null) {
                            iHashCode = 0;
                        } else {
                            iHashCode = str.hashCode();
                        }
                        i = ((i << 5) - i) ^ iHashCode;
                    }
                }
                int i2 = ((-65536) & i) >>> 16;
                try {
                    Activity activity = fragmentC2273461Drx.getActivity();
                    Activity activity2 = fragmentC2273461Drx.getActivity();
                    Map<String, InterfaceC1791350wbi> map = C1791320wbf.LIZIZ;
                    C1791320wbf c1791320wbf = C1791360wbj.LIZ;
                    if (FragmentC2273461Drx.LJ(activity, c1791320wbf.LIZ(activity2))) {
                        fragmentC2273461Drx.startActivityForResult(c1791320wbf.LIZ(fragmentC2273461Drx.getActivity()), i2);
                        fragmentC2273461Drx.b.put(i2, c2273491Ds02);
                    } else {
                        fragmentC2273461Drx.LIZJ(c2273491Ds02, i2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.com.per.per14", "gotappset", "java/lang/Exception", ProfileManager.VERSION);
                    fragmentC2273461Drx.LIZJ(c2273491Ds02, i2);
                }
                c2273491Ds0.getClass();
            }
        };
        c2273491Ds0.LJ.LIZ(getActivity(), c0wvt, c2273491Ds0.LIZIZ);
    }

    public static FragmentC2273461Drx LIZ(Activity activity) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        FragmentC2273461Drx fragmentC2273461Drx = (FragmentC2273461Drx) fragmentManager.findFragmentByTag("PermissionFragment");
        if (fragmentC2273461Drx == null) {
            FragmentC2273461Drx fragmentC2273461Drx2 = new FragmentC2273461Drx();
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(fragmentManager.beginTransaction(), fragmentC2273461Drx2, "PermissionFragment").commitAllowingStateLoss();
            fragmentManager.executePendingTransactions();
            return fragmentC2273461Drx2;
        }
        return fragmentC2273461Drx;
    }

    public final void LIZLLL(C2273491Ds0 c2273491Ds0, int i) {
        try {
            getActivity();
            startActivityForResult(new Intent("android.settings.APPLICATION_SETTINGS"), i);
            this.b.put(i, c2273491Ds0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.per.per14", "gotoriset", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static boolean LJ(Context context, Intent intent) {
        ActivityInfo activityInfo;
        ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        if (resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null || activityInfo.name.toLowerCase(Locale.getDefault()).contains("resolver")) {
            return false;
        }
        String str = resolveInfoResolveActivity.activityInfo.permission;
        if (!TextUtils.isEmpty(str) && context.checkCallingOrSelfPermission(str) != 0) {
            return false;
        }
        return true;
    }

    public final void LIZJ(C2273491Ds0 c2273491Ds0, int i) {
        try {
            if (LJ(getActivity(), LIZIZ(getActivity()))) {
                startActivityForResult(LIZIZ(getActivity()), i);
                this.b.put(i, c2273491Ds0);
            } else {
                LIZLLL(c2273491Ds0, i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.per.per14", "gotappi", "java/lang/Exception", ProfileManager.VERSION);
            LIZLLL(c2273491Ds0, i);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(FragmentC2273461Drx.class.getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        C2273491Ds0 c2273491Ds0 = this.b.get(i);
        this.b.remove(i);
        if (c2273491Ds0 != null && C197308121n.LIZJ(getActivity(), c2273491Ds0.LIZIZ)) {
            c2273491Ds0.LIZJ(true);
        }
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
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
            if (r0 != 0) goto L68
            r0 = 3
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r12)
            r8[r2] = r0
            r8[r1] = r13
            r0 = 2
            r8[r0] = r14
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L68
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I[Ljava/lang/String;[I)V"
            r10.<init>(r2, r0)
            r0 = -1011272823(0xffffffffc3b93389, float:-370.40262)
            r10.setHashTokenValue(r0)
            r10.psm = r2
            r4 = 102612(0x190d4, float:1.4379E-40)
            java.lang.String r5 = "android/app/Fragment"
            java.lang.String r6 = "onRequestPermissionsResult"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L68
        L47:
            androidx.collection.RenamedSparseArrayCompat<X.1Ds0> r0 = r7.a
            java.lang.Object r4 = r0.get(r12)
            X.1Ds0 r4 = (X.C2273491Ds0) r4
            androidx.collection.RenamedSparseArrayCompat<X.1Ds0> r0 = r7.a
            r0.remove(r12)
            if (r4 == 0) goto L8d
            android.app.Activity r5 = r7.getActivity()
            int r0 = r14.length
            if (r0 == 0) goto L80
            int r3 = r14.length
            r2 = 0
        L5f:
            if (r2 >= r3) goto L6c
            r0 = r14[r2]
            if (r0 != 0) goto L80
            int r2 = r2 + 1
            goto L5f
        L68:
            super.onRequestPermissionsResult(r12, r13, r14)
            goto L47
        L6c:
            java.util.Map<java.lang.String, X.0wbi> r0 = X.C1791320wbf.LIZIZ
            X.0wbf r0 = X.C1791360wbj.LIZ
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L7c
            boolean r0 = X.C197308121n.LIZJ(r5, r13)
            if (r0 == 0) goto L80
        L7c:
            r4.LIZJ(r1)
            return
        L80:
            android.app.Activity r0 = r7.getActivity()
            boolean r0 = X.C197308121n.LIZLLL(r0, r13)
            if (r0 == 0) goto L8e
            r4.LIZIZ()
        L8d:
            return
        L8e:
            android.app.Activity r2 = r7.getActivity()
            android.app.Activity r1 = r7.getActivity()
            java.util.Map<java.lang.String, X.0wbi> r0 = X.C1791320wbf.LIZIZ
            X.0wbf r0 = X.C1791360wbj.LIZ
            android.content.Intent r0 = r0.LIZ(r1)
            boolean r0 = LJ(r2, r0)
            if (r0 != 0) goto Lce
            android.app.Activity r1 = r7.getActivity()
            android.app.Activity r0 = r7.getActivity()
            android.content.Intent r0 = LIZIZ(r0)
            boolean r0 = LJ(r1, r0)
            if (r0 != 0) goto Lce
            android.app.Activity r2 = r7.getActivity()
            r7.getActivity()
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r0 = "android.settings.APPLICATION_SETTINGS"
            r1.<init>(r0)
            boolean r0 = LJ(r2, r1)
            if (r0 != 0) goto Lce
            r4.LIZIZ()
            return
        Lce:
            android.app.Activity r1 = r7.getActivity()
            java.lang.String[] r0 = r4.LIZIZ
            java.lang.String[] r0 = X.C197308121n.LIZIZ(r1, r0)
            r4.LIZJ = r0
            r7.LJI(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.FragmentC2273461Drx.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }

    public static void LJFF(Activity activity, InterfaceC2273531Ds4 interfaceC2273531Ds4, ARunnableS147S0000000_10 aRunnableS147S0000000_10, C828640WVv c828640WVv, C0WW6 c0ww6, ARunnableS147S0000000_10 aRunnableS147S0000000_102, Cert cert, String... strArr) {
        String strCertToken;
        final C2273491Ds0 c2273491Ds0 = new C2273491Ds0(strArr, aRunnableS147S0000000_10, interfaceC2273531Ds4, c828640WVv, aRunnableS147S0000000_102, c0ww6, cert);
        c2273491Ds0.LIZJ = C197308121n.LIZIZ(activity, strArr);
        if (LiveInfraSettingKeys.LIVE_EZPERMISSION_REQUEST.getValue().booleanValue() && !C936210aMS.LIZ()) {
            if (LiveInfraSettingKeys.LIVE_SHOW_NEVER_ASK_DIALOG.getValue().booleanValue()) {
                Map<String, InterfaceC1791350wbi> map = C1791320wbf.LIZIZ;
                if (C1791360wbj.LIZ.LIZIZ()) {
                    C1EWE.LIZIZ(4, "PermissionFragment", "requestPermissions use old PermissionFragment instead of ezpermission");
                    FragmentC2273461Drx fragmentC2273461DrxLIZ = LIZ(activity);
                    if (c2273491Ds0.LIZJ.length == 0) {
                        c2273491Ds0.LIZJ(false);
                        return;
                    } else {
                        c2273491Ds0.LIZ();
                        fragmentC2273461DrxLIZ.LJI(c2273491Ds0);
                        return;
                    }
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestPermissions use ezpermission, cert=");
            sb.append(cert);
            if (StringBuilderCache.release(sb) == null) {
                strCertToken = "null";
            } else {
                strCertToken = cert.certToken();
            }
            C1EWE.LIZIZ(4, "PermissionFragment", strCertToken);
            HostProxy.getHostService().getHostAction().LJJJIL(activity, new C2273481Drz(c2273491Ds0, activity, strArr, c0ww6), cert, strArr);
            return;
        }
        C1EWE.LIZIZ(4, "PermissionFragment", "requestPermissions use old PermissionFragment");
        final FragmentC2273461Drx fragmentC2273461DrxLIZ2 = LIZ(activity);
        if (c2273491Ds0.LIZJ.length == 0) {
            c2273491Ds0.LIZJ(false);
            return;
        }
        c2273491Ds0.LIZ();
        Map<String, InterfaceC1791350wbi> map2 = C1791320wbf.LIZIZ;
        if (C1791360wbj.LIZ.LIZIZ()) {
            fragmentC2273461DrxLIZ2.LJI(c2273491Ds0);
            return;
        }
        C0WVT c0wvt = new C0WVT() { // from class: X.1Ds1
            @Override // X.C0WVT
            public final void cancel() {
                c2273491Ds0.LIZIZ();
            }

            @Override // X.C0WVT
            public final void execute() {
                int iHashCode;
                FragmentC2273461Drx fragmentC2273461Drx = this.LIZIZ;
                C2273491Ds0 c2273491Ds02 = c2273491Ds0;
                fragmentC2273461Drx.getClass();
                String[] strArr2 = c2273491Ds02.LIZIZ;
                int i = 0;
                if (strArr2 != null) {
                    i = 1;
                    for (String str : strArr2) {
                        if (str == null) {
                            iHashCode = 0;
                        } else {
                            iHashCode = str.hashCode();
                        }
                        i = ((i << 5) - i) ^ iHashCode;
                    }
                }
                int i2 = 65535 & i;
                fragmentC2273461Drx.a.put(i2, c2273491Ds02);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_PermissionLancet_requestPermissionsFragment(fragmentC2273461Drx, c2273491Ds02.LIZJ, i2);
            }
        };
        fragmentC2273461DrxLIZ2.getActivity();
        c828640WVv.getClass();
        c0wvt.execute();
    }
}
