package X;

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
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1Drm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class FragmentC2273351Drm extends Fragment {
    public static final /* synthetic */ int c = 0;
    public final RenamedSparseArrayCompat<C2273371Dro> a = new RenamedSparseArrayCompat<>();
    public final RenamedSparseArrayCompat<C2273371Dro> b = new RenamedSparseArrayCompat<>();

    public static Intent LIZJ(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("package:");
        sb.append(context.getPackageName());
        return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse(StringBuilderCache.release(sb)));
    }

    public final void LJII(final C2273371Dro c2273371Dro) {
        InterfaceC1304604wr interfaceC1304604wr = new InterfaceC1304604wr() { // from class: X.1Drn
            @Override // X.InterfaceC1304604wr
            public final void cancel() {
                c2273371Dro.LIZJ();
            }

            @Override // X.InterfaceC1304604wr
            public final void execute() {
                FragmentC2273351Drm fragmentC2273351Drm = this.LIZIZ;
                C2273371Dro c2273371Dro2 = c2273371Dro;
                fragmentC2273351Drm.getClass();
                int iLIZ = (C2273321Drj.LIZ(c2273371Dro2.LIZIZ) & (-65536)) >>> 16;
                try {
                    Activity activity = fragmentC2273351Drm.getActivity();
                    Activity activity2 = fragmentC2273351Drm.getActivity();
                    Map<String, InterfaceC454930Hlw> map = C454900Hlt.LIZIZ;
                    C454900Hlt c454900Hlt = C454940Hlx.LIZ;
                    if (FragmentC2273351Drm.LJFF(activity, c454900Hlt.LIZ(activity2))) {
                        fragmentC2273351Drm.startActivityForResult(c454900Hlt.LIZ(fragmentC2273351Drm.getActivity()), iLIZ);
                        fragmentC2273351Drm.b.put(iLIZ, c2273371Dro2);
                    } else {
                        fragmentC2273351Drm.LIZLLL(c2273371Dro2, iLIZ);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.co.per.per14", "gotappset", "java/lang/Exception", ProfileManager.VERSION);
                    fragmentC2273351Drm.LIZLLL(c2273371Dro2, iLIZ);
                }
                c2273371Dro.LIZIZ();
            }
        };
        c2273371Dro.LJFF.LIZ(getActivity(), interfaceC1304604wr, c2273371Dro.LIZIZ);
    }

    public static String LIZ(String str) {
        HashMap map = new HashMap();
        map.put("android.permission.CAMERA", "91100930");
        map.put("android.permission.RECORD_AUDIO", "1019459842");
        map.put("audio_camera", "1026219778");
        return (String) map.get(str);
    }

    public static FragmentC2273351Drm LIZIZ(Activity activity) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        FragmentC2273351Drm fragmentC2273351Drm = (FragmentC2273351Drm) fragmentManager.findFragmentByTag("PermissionFragment");
        if (fragmentC2273351Drm == null) {
            FragmentC2273351Drm fragmentC2273351Drm2 = new FragmentC2273351Drm();
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(fragmentManager.beginTransaction(), fragmentC2273351Drm2, "PermissionFragment").commitAllowingStateLoss();
            fragmentManager.executePendingTransactions();
            return fragmentC2273351Drm2;
        }
        return fragmentC2273351Drm;
    }

    public final void LJ(C2273371Dro c2273371Dro, int i) {
        try {
            getActivity();
            startActivityForResult(new Intent("android.settings.APPLICATION_SETTINGS"), i);
            this.b.put(i, c2273371Dro);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.per.per14", "gotoriset", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static boolean LJFF(Context context, Intent intent) {
        ActivityInfo activityInfo;
        ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        if (resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null || activityInfo.name.toLowerCase().contains("resolver")) {
            return false;
        }
        String str = resolveInfoResolveActivity.activityInfo.permission;
        if (!TextUtils.isEmpty(str) && context.checkCallingOrSelfPermission(str) != 0) {
            return false;
        }
        return true;
    }

    public final void LIZLLL(C2273371Dro c2273371Dro, int i) {
        try {
            if (LJFF(getActivity(), LIZJ(getActivity()))) {
                startActivityForResult(LIZJ(getActivity()), i);
                this.b.put(i, c2273371Dro);
            } else {
                LJ(c2273371Dro, i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.per.per14", "gotappi", "java/lang/Exception", ProfileManager.VERSION);
            LJ(c2273371Dro, i);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(FragmentC2273351Drm.class.getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        C2273371Dro c2273371Dro = this.b.get(i);
        this.b.remove(i);
        if (c2273371Dro != null && C197309121o.LJ(getActivity(), c2273371Dro.LIZIZ)) {
            c2273371Dro.LIZLLL(true);
        }
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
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
            r1 = 1
            if (r0 != 0) goto L64
            r0 = 3
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r12)
            r2 = 0
            r8[r2] = r0
            r8[r1] = r13
            r0 = 2
            r8[r0] = r14
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L64
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I[Ljava/lang/String;[I)V"
            r10.<init>(r2, r0)
            r0 = 1729718544(0x67196910, float:7.244601E23)
            r10.setHashTokenValue(r0)
            r10.psm = r2
            r4 = 102612(0x190d4, float:1.4379E-40)
            java.lang.String r5 = "android/app/Fragment"
            java.lang.String r6 = "onRequestPermissionsResult"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L64
        L47:
            androidx.collection.RenamedSparseArrayCompat<X.1Dro> r0 = r7.a
            java.lang.Object r3 = r0.get(r12)
            X.1Dro r3 = (X.C2273371Dro) r3
            androidx.collection.RenamedSparseArrayCompat<X.1Dro> r0 = r7.a
            r0.remove(r12)
            if (r3 == 0) goto L63
            android.app.Activity r0 = r7.getActivity()
            boolean r0 = X.C197309121o.LJI(r0, r13, r14)
            if (r0 == 0) goto L68
            r3.LIZLLL(r1)
        L63:
            return
        L64:
            super.onRequestPermissionsResult(r12, r13, r14)
            goto L47
        L68:
            android.app.Activity r0 = r7.getActivity()
            boolean r0 = X.C197309121o.LJFF(r0, r13)
            if (r0 == 0) goto L76
            r3.LIZJ()
            return
        L76:
            android.app.Activity r2 = r7.getActivity()
            android.app.Activity r1 = r7.getActivity()
            java.util.Map<java.lang.String, X.0Hlw> r0 = X.C454900Hlt.LIZIZ
            X.0Hlt r0 = X.C454940Hlx.LIZ
            android.content.Intent r0 = r0.LIZ(r1)
            boolean r0 = LJFF(r2, r0)
            if (r0 != 0) goto Lb6
            android.app.Activity r1 = r7.getActivity()
            android.app.Activity r0 = r7.getActivity()
            android.content.Intent r0 = LIZJ(r0)
            boolean r0 = LJFF(r1, r0)
            if (r0 != 0) goto Lb6
            android.app.Activity r2 = r7.getActivity()
            r7.getActivity()
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r0 = "android.settings.APPLICATION_SETTINGS"
            r1.<init>(r0)
            boolean r0 = LJFF(r2, r1)
            if (r0 != 0) goto Lb6
            r3.LIZJ()
            return
        Lb6:
            android.app.Activity r1 = r7.getActivity()
            java.lang.String[] r0 = r3.LIZIZ
            java.lang.String[] r0 = X.C197309121o.LIZ(r1, r0)
            r3.LIZJ = r0
            r7.LJII(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.FragmentC2273351Drm.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }

    public static void LJI(Activity activity, InterfaceC1774330wAG interfaceC1774330wAG, InterfaceC2273451Drw interfaceC2273451Drw, Runnable runnable, C0WW2 c0ww2, C0WW4 c0ww4, Runnable runnable2, Cert cert, String... strArr) {
        String strCertToken;
        final C2273371Dro c2273371Dro = new C2273371Dro(strArr, runnable, interfaceC1774330wAG, interfaceC2273451Drw, c0ww2, runnable2, c0ww4, cert);
        c2273371Dro.LIZJ = C197309121o.LIZ(activity, strArr);
        if (LiveInfraSettingKeys.LIVE_EZPERMISSION_REQUEST.getValue().booleanValue() && !C442650HHg.LIZIZ()) {
            if (LiveInfraSettingKeys.LIVE_SHOW_NEVER_ASK_DIALOG.getValue().booleanValue()) {
                Map<String, InterfaceC454930Hlw> map = C454900Hlt.LIZIZ;
                if (C454940Hlx.LIZ.LIZIZ()) {
                    ALogger.i("PermissionFragment", "requestPermissions use old PermissionFragment instead of ezpermission");
                    FragmentC2273351Drm fragmentC2273351DrmLIZIZ = LIZIZ(activity);
                    if (c2273371Dro.LIZJ.length == 0) {
                        c2273371Dro.LIZLLL(false);
                        return;
                    } else {
                        c2273371Dro.LIZ();
                        fragmentC2273351DrmLIZIZ.LJII(c2273371Dro);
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
            ALogger.i("PermissionFragment", strCertToken);
            ((IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class)).requestPermissions(activity, new C2273411Drs(c2273371Dro, activity, strArr, c0ww4), cert, strArr);
            return;
        }
        ALogger.i("PermissionFragment", "requestPermissions use old PermissionFragment");
        final FragmentC2273351Drm fragmentC2273351DrmLIZIZ2 = LIZIZ(activity);
        if (c2273371Dro.LIZJ.length == 0) {
            c2273371Dro.LIZLLL(false);
            return;
        }
        c2273371Dro.LIZ();
        Map<String, InterfaceC454930Hlw> map2 = C454900Hlt.LIZIZ;
        if (C454940Hlx.LIZ.LIZIZ()) {
            fragmentC2273351DrmLIZIZ2.LJII(c2273371Dro);
            return;
        }
        InterfaceC1304604wr interfaceC1304604wr = new InterfaceC1304604wr() { // from class: X.1Drp
            @Override // X.InterfaceC1304604wr
            public final void cancel() {
                c2273371Dro.LIZJ();
            }

            @Override // X.InterfaceC1304604wr
            public final void execute() {
                FragmentC2273351Drm fragmentC2273351Drm = this.LIZIZ;
                C2273371Dro c2273371Dro2 = c2273371Dro;
                fragmentC2273351Drm.getClass();
                int iLIZ = C2273321Drj.LIZ(c2273371Dro2.LIZIZ) & 65535;
                fragmentC2273351Drm.a.put(iLIZ, c2273371Dro2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_PermissionLancet_requestPermissionsFragment(fragmentC2273351Drm, c2273371Dro2.LIZJ, iLIZ);
            }
        };
        fragmentC2273351DrmLIZIZ2.getActivity();
        c0ww2.getClass();
        interfaceC1304604wr.execute();
    }
}
