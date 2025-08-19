package X;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.comonui.VerifyConfirmDialogActivity;
import com.bytedance.bdturing.identityverify.IdentityVerifyService;
import com.bytedance.bdturing.livedetect.LiveDetectService;
import com.bytedance.bdturing.livedetect.pty.TuringPTYManager;
import com.bytedance.bdturing.loginverify.LoginVerifyService;
import com.bytedance.bdturing.senseless.SenselessVerifyService;
import com.bytedance.bdturing.ttnet.BdTuringInterceptor;
import com.bytedance.bdturing.ttnet.TTNetHttpClient;
import com.bytedance.bdturing.uc_twiceverify.UCTwiceVerifyService;
import com.bytedance.bdturing.verify.ITuringVerifyService;
import com.bytedance.bdturing.verify.RiskControlService;
import com.bytedance.bdturing.verify.TwiceVerifyService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ttnet.utils.RetrofitUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WKk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C825670WKk {
    public BdTuringConfig LIZ;
    public boolean LIZIZ;
    public RiskControlService LIZJ;
    public C0WJY LJ;
    public C0WK6 LJFF;
    public final HashMap<String, InterfaceC825710WKo> LIZLLL = new HashMap<>();
    public long LJI = 0;

    public final void LIZLLL() {
        if (this.LIZ.getInjectHeader()) {
            RetrofitUtils.addInterceptor(BdTuringInterceptor.LIZ());
        }
        if (this.LIZ.isTTNetProcessorEnable()) {
            NetworkParams.setRetryRequestCallback(new C825720WKp());
        }
        if (this.LIZ.isBypassBdTuring()) {
            final HashMap map = new HashMap();
            map.put("x-tt-bypass-bdturing", ProfileManager.VERSION);
            RetrofitUtils.addInterceptor(new Interceptor() { // from class: X.0Hwe
                @Override // com.bytedance.retrofit2.intercept.Interceptor
                public final SsResponse intercept(Interceptor.Chain chain) {
                    Request request = chain.request();
                    LinkedList linkedList = new LinkedList();
                    linkedList.addAll(request.getHeaders());
                    for (String str : map.keySet()) {
                        linkedList.add(new Header(str, (String) map.get(str)));
                    }
                    Request.Builder builderNewBuilder = request.newBuilder();
                    builderNewBuilder.headers(linkedList);
                    return chain.proceed(builderNewBuilder.build());
                }
            });
        }
    }

    public final void LJFF() {
        RiskControlService riskControlService = RiskControlService.INSTANCE;
        this.LIZJ = riskControlService;
        LIZ(riskControlService);
        LIZ(new TwiceVerifyService());
        LIZ(new UCTwiceVerifyService());
        LIZ(IdentityVerifyService.getInstance());
        LIZ(new LoginVerifyService());
        LIZ(LiveDetectService.getInstance());
        LIZ(SenselessVerifyService.getInstance());
        try {
            LIZ((InterfaceC825710WKo) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.bdturing.verify.IdentityService").newInstance());
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.BdTuring", "inser", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bdt.BdTuring", "inser", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e2);
        } catch (InstantiationException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bdt.BdTuring", "inser", "java/lang/InstantiationException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e3);
        }
    }

    public final void LIZ(InterfaceC825710WKo interfaceC825710WKo) {
        if (this.LIZLLL.containsKey(interfaceC825710WKo.getClass().getName())) {
            return;
        }
        this.LIZLLL.put(interfaceC825710WKo.getClass().getName(), interfaceC825710WKo);
    }

    public static void LIZIZ(BdTuringConfig bdTuringConfig) {
        if (bdTuringConfig != null && bdTuringConfig.getApplicationContext() != null) {
            if (bdTuringConfig.getHttpClient() == null) {
                bdTuringConfig.setHttpClient(new TTNetHttpClient(bdTuringConfig.getApplicationContext()));
            }
            if (bdTuringConfig.getHttpClient() != null && bdTuringConfig.getEventClient() != null) {
                if (bdTuringConfig.getUcTwiceVerifyDepend() != null) {
                    if (bdTuringConfig.getLoginVerifyDepend() != null) {
                        if (!TextUtils.isEmpty(bdTuringConfig.getAppId())) {
                            if (!TextUtils.isEmpty(bdTuringConfig.getAppVersion())) {
                                if (!TextUtils.isEmpty(bdTuringConfig.getAppVersionCode())) {
                                    if (!TextUtils.isEmpty(bdTuringConfig.getAppName())) {
                                        return;
                                    } else {
                                        throw new RuntimeException("appName is null");
                                    }
                                }
                                throw new RuntimeException("appVersionCode is null");
                            }
                            throw new RuntimeException("appVersion is null");
                        }
                        throw new RuntimeException("appId is null");
                    }
                    throw new RuntimeException("LoginVerifyDepend is null");
                }
                throw new RuntimeException("TwiceVerifyDepend is null");
            }
            throw new RuntimeException("httpClient or eventClient is null");
        }
        throw new RuntimeException("config or applicationContext is null");
    }

    public final void LJ(AbstractC825440WJn abstractC825440WJn, C0WJB c0wjb) throws JSONException {
        int i;
        boolean zExecute;
        boolean z;
        InterfaceC825710WKo next;
        String name;
        Iterator<InterfaceC825710WKo> it = this.LIZLLL.values().iterator();
        while (true) {
            i = 1;
            if (it.hasNext()) {
                next = it.next();
                if (next.isProcess(abstractC825440WJn.LJI())) {
                    zExecute = next.execute(abstractC825440WJn, c0wjb);
                    z = true;
                    break;
                }
            } else {
                zExecute = false;
                z = false;
                next = null;
                break;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "handle_verify");
            if (next != null) {
                name = next.getClass().getName();
            } else {
                name = "";
            }
            jSONObject.put("custom", name);
            if (zExecute) {
                i = 0;
            }
            jSONObject.put("result", i);
            EventReport.onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "doVerify", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (!z) {
            c0wjb.LIZ(996, null);
        }
    }

    public final void LJII(Activity activity, final AbstractC825440WJn abstractC825440WJn, final C0WJB c0wjb) {
        LJIIIIZZ(activity, abstractC825440WJn, new C0WJB() { // from class: X.0WKn
            @Override // X.C0WJB
            public final void LIZ(int i, JSONObject jSONObject) throws JSONException {
                EventReport.LJII(i, jSONObject, abstractC825440WJn);
                C0WJB c0wjb2 = c0wjb;
                if (c0wjb2 != null) {
                    c0wjb2.LIZ(i, jSONObject);
                }
            }

            @Override // X.C0WJB
            public final void onSuccess(int i, JSONObject jSONObject) throws JSONException {
                EventReport.LJII(i, jSONObject, abstractC825440WJn);
                C0WJB c0wjb2 = c0wjb;
                if (c0wjb2 != null) {
                    c0wjb2.onSuccess(i, jSONObject);
                }
            }
        }, true);
    }

    public final synchronized void LJI(Activity activity, AbstractC825440WJn abstractC825440WJn, C0WJB c0wjb) {
        Iterator<InterfaceC825710WKo> it = this.LIZLLL.values().iterator();
        while (true) {
            if (it.hasNext()) {
                InterfaceC825710WKo next = it.next();
                if ((next instanceof ITuringVerifyService) && ((ITuringVerifyService) next).isOnVerify()) {
                    break;
                }
            } else if (this.LJ == null) {
                if (abstractC825440WJn != null && (abstractC825440WJn instanceof C0WK6)) {
                    this.LJFF = (C0WK6) abstractC825440WJn;
                }
                this.LJ = new C0WJY(this, abstractC825440WJn, c0wjb);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, new Intent(activity, (Class<?>) VerifyConfirmDialogActivity.class));
                EventReport.LJJIJIIJI(abstractC825440WJn, VerifyConfirmDialogActivity.class.getName(), true);
                return;
            }
        }
        c0wjb.LIZ(998, null);
        EventReport.LJJJJL(abstractC825440WJn, "popConfirmDialog");
        C0WLE.LIZ().LIZLLL(abstractC825440WJn);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if ("nocaptcha_collect".equals(r8.LJIIL) != false) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.util.Pair<java.lang.Boolean, java.lang.String> LIZJ(android.app.Activity r7, X.AbstractC825440WJn r8, X.C0WJB r9) {
        /*
            r6 = this;
            if (r9 != 0) goto Lc
            android.util.Pair r2 = new android.util.Pair
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            java.lang.String r0 = "callBack is null"
            r2.<init>(r1, r0)
            return r2
        Lc:
            boolean r0 = r6.LIZIZ
            r3 = 0
            if (r0 == 0) goto L50
            if (r7 != 0) goto L29
        L13:
            if (r8 == 0) goto L5d
            java.lang.String r1 = r8.LJIIL
            java.lang.String r0 = "nocaptcha"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L29
            java.lang.String r1 = r8.LJIIL
            java.lang.String r0 = "nocaptcha_collect"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L5d
        L29:
            long r4 = java.lang.System.currentTimeMillis()
            long r0 = r6.LJI
            long r4 = r4 - r0
            r1 = 500(0x1f4, double:2.47E-321)
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto L4e
            r2 = 1
        L37:
            long r0 = java.lang.System.currentTimeMillis()
            r6.LJI = r0
            if (r2 == 0) goto L53
            r0 = 1000(0x3e8, float:1.401E-42)
            r9.LIZ(r0, r3)
            android.util.Pair r2 = new android.util.Pair
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            java.lang.String r0 = "invoke multi times"
            r2.<init>(r1, r0)
            return r2
        L4e:
            r2 = 0
            goto L37
        L50:
            if (r7 != 0) goto L5d
            goto L13
        L53:
            android.util.Pair r2 = new android.util.Pair
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.String r0 = ""
            r2.<init>(r1, r0)
            return r2
        L5d:
            r0 = 2
            r9.LIZ(r0, r3)
            android.util.Pair r3 = new android.util.Pair
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isInitDone="
            r1.append(r0)
            boolean r0 = r6.LIZIZ
            r1.append(r0)
            java.lang.String r0 = ";activity="
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.<init>(r2, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C825670WKk.LIZJ(android.app.Activity, X.0WJn, X.0WJB):android.util.Pair");
    }

    public final void LJIIIZ(Activity activity, String str, C0WJB c0wjb, JSONObject jSONObject) throws JSONException {
        if (c0wjb == null) {
            return;
        }
        if (activity == null || TextUtils.isEmpty(str)) {
            c0wjb.LIZ(1, null);
        }
        C0WK6 c0wk6 = new C0WK6(str);
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("key", "verify_protect_start");
            jSONObject2.put("custom", str);
            EventReport.onEvent("turing_verify_sdk", jSONObject2, c0wk6);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "verifyProtectStart", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        c0wk6.LJIIIIZZ = 3;
        EventReport.LJJI(c0wk6);
        if (!((Boolean) LIZJ(activity, c0wk6, c0wjb).first).booleanValue()) {
            c0wjb.LIZ(1, null);
            return;
        }
        EventReport.LJJII(c0wk6);
        C0WJB c825940WLl = new C825940WLl(c0wjb, c0wk6, jSONObject);
        if (c0wk6.LJFF) {
            LJI(activity, c0wk6, c825940WLl);
        } else {
            LJ(c0wk6, c825940WLl);
        }
    }

    public final void LJIIIIZZ(Activity activity, AbstractC825440WJn abstractC825440WJn, C0WJB c0wjb, boolean z) {
        if (abstractC825440WJn.LJIIIIZZ == -1) {
            if (abstractC825440WJn instanceof C0WK6) {
                abstractC825440WJn.LJIIIIZZ = 1;
            } else {
                abstractC825440WJn.LJIIIIZZ = 2;
            }
        }
        EventReport.LJJI(abstractC825440WJn);
        if (z) {
            Pair<Boolean, String> pairLIZJ = LIZJ(activity, abstractC825440WJn, c0wjb);
            if (!((Boolean) pairLIZJ.first).booleanValue()) {
                C0WLE.LIZ().LIZLLL(abstractC825440WJn);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BdTuring_");
                sb.append((String) pairLIZJ.second);
                EventReport.LJJIII(abstractC825440WJn, StringBuilderCache.release(sb));
                return;
            }
        }
        abstractC825440WJn.LJI();
        EventReport.LJJII(abstractC825440WJn);
        if (C0WL5.LIZ == null) {
            synchronized (C0WL5.class) {
                if (C0WL5.LIZ == null) {
                    C0WL5.LIZ = new C0WL5();
                }
            }
        }
        C0WL5 c0wl5 = C0WL5.LIZ;
        C825680WKl c825680WKl = new C825680WKl(this, activity, c0wjb, abstractC825440WJn);
        c0wl5.getClass();
        if (!(abstractC825440WJn instanceof C0WK6)) {
            c825680WKl.LIZ();
            return;
        }
        try {
            Pair pairLIZIZ = C0WL5.LIZIZ(abstractC825440WJn);
            String str = (String) pairLIZIZ.second;
            EventReport.LJIILIIL(abstractC825440WJn, (String) pairLIZIZ.second, ((Boolean) pairLIZIZ.first).booleanValue());
            if (!((Boolean) pairLIZIZ.first).booleanValue()) {
                c825680WKl.LIZ();
            } else if (TuringPTYManager.LIZIZ().LJ() && !TuringPTYManager.LIZIZ().LJI.get()) {
                TuringPTYManager.LIZIZ().LJII("live_fall_back_strategy", new C0WMX(c0wl5, abstractC825440WJn, c0wjb, c825680WKl, str));
            } else {
                c0wl5.LIZ((C0WK6) abstractC825440WJn, c0wjb, c825680WKl, str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.LiveFallbackStrategy", "int", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("errorMessage:");
            sb2.append(e);
            EventReport.LJIJI(abstractC825440WJn, "_1", StringBuilderCache.release(sb2), false);
            c825680WKl.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
