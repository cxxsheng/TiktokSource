package X;

import Y.AConsumerS112S0100000_25;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeTriggerServiceImpl;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantTypeService;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import com.ss.android.ugc.pendant_base.impl.PendantTypeService;
import com.ss.android.ugc.pendant_base.presenter.active.FloatViewActiveStatusManager;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fSP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132100fSP {
    public static Disposable LIZ;
    public static Disposable LIZIZ;
    public static volatile boolean LIZJ = true;

    public static String LIZIZ() {
        int pendantHideStatus = PendantConfigImpl.LIZ().getPendantHideStatus();
        if (pendantHideStatus != 0 && pendantHideStatus != 1 && pendantHideStatus == 2) {
            return "0";
        }
        return ProfileManager.VERSION;
    }

    public static void LIZLLL(String reason) {
        String str;
        Intrinsics.checkNotNullParameter(reason, "reason");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, reason);
        if (AccountProxyService.userService().isLogin()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_login", str);
        TrackerAttributionWrapper.LIZJ("dylite_gold_pendant_not_show", "com.ss.android.ugc.pendant_base.util.VideoEventUtils", "com.ss.android.ugc.pendant_base.util.VideoEventUtils", "mobPendantNoShow", "(Ljava/lang/String;)V", "0", eventMapBuilderNewBuilder.builder());
    }

    public static void LJIIIIZZ(boolean z) {
        String str;
        if (z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        TrackerAttributionWrapper.LIZJ("read_progress_bar_move", "com.ss.android.ugc.pendant_base.util.VideoEventUtils", "com.ss.android.ugc.pendant_base.util.VideoEventUtils", "progressBarMove", "(Z)V", "0", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("move_type", str)));
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZ(boolean r5) {
        /*
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            r3 = 1
            if (r0 == 0) goto Lba
            java.lang.String r4 = r0.currentShowTab(r3)
            if (r4 == 0) goto Lba
            int r1 = r4.hashCode()
            r0 = -1271119582(0xffffffffb43c4122, float:-1.753256E-7)
            if (r1 == r0) goto Lae
            r0 = -1051643920(0xffffffffc1512ff0, float:-13.0742035)
            if (r1 == r0) goto La3
            r0 = 1691937916(0x64d8ec7c, float:3.2012298E22)
            if (r1 != r0) goto Lba
            java.lang.String r0 = "homepage_hot"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Lba
            java.lang.String r1 = "feed"
        L2f:
            java.lang.String r0 = "page_scene"
            r2.put(r0, r1)
            com.ss.android.ugc.pendant.ability.GoldPendantService r4 = com.ss.android.ugc.pendant.ability.GoldPendantService.INSTANCE
            java.lang.Class<X.0fSS> r0 = X.InterfaceC1132130fSS.class
            com.ss.android.ugc.pendant.ability.IGoldPendantAbility r0 = r4.query(r0)
            X.0fSS r0 = (X.InterfaceC1132130fSS) r0
            if (r0 == 0) goto La0
            boolean r0 = r0.LLIIIZ()
            if (r0 != r3) goto La0
            java.lang.String r1 = "2.0"
        L48:
            java.lang.String r0 = "bar_version"
            r2.put(r0, r1)
            boolean r0 = com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceVideoInfoManager.LIZJ()
            if (r0 == 0) goto L9d
            java.lang.String r1 = "strengthen"
        L55:
            java.lang.String r0 = "incentive_strength"
            r2.put(r0, r1)
            java.lang.Class<X.0fSS> r0 = X.InterfaceC1132130fSS.class
            com.ss.android.ugc.pendant.ability.IGoldPendantAbility r0 = r4.query(r0)
            X.0fSS r0 = (X.InterfaceC1132130fSS) r0
            if (r0 == 0) goto L9a
            boolean r0 = r0.LL()
            if (r0 != r3) goto L9a
            java.lang.String r1 = "manual"
        L6c:
            java.lang.String r0 = "reward_mode"
            r2.put(r0, r1)
            java.lang.Class<X.0fSS> r0 = X.InterfaceC1132130fSS.class
            com.ss.android.ugc.pendant.ability.IGoldPendantAbility r0 = r4.query(r0)
            X.0fSS r0 = (X.InterfaceC1132130fSS) r0
            if (r0 == 0) goto L96
            boolean r0 = r0.LL()
            if (r0 != r3) goto L96
            if (r5 == 0) goto L96
            boolean r0 = com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceVideoInfoManager.LIZJ()
            if (r0 == 0) goto L97
            kotlin.Lazy r0 = com.ss.android.ugc.pendant_base.enhance_pendant.VideoPendantAwardManager.LIZ
            int r0 = com.ss.android.ugc.pendant_base.enhance_pendant.VideoPendantAwardManager.LIZJ
            java.lang.String r1 = java.lang.String.valueOf(r0)
        L91:
            java.lang.String r0 = "reward_amount"
            r2.put(r0, r1)
        L96:
            return r2
        L97:
            java.lang.String r1 = "0"
            goto L91
        L9a:
            java.lang.String r1 = "auto"
            goto L6c
        L9d:
            java.lang.String r1 = "normal"
            goto L55
        La0:
            java.lang.String r1 = "1.0"
            goto L48
        La3:
            java.lang.String r0 = "homepage_nearby"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Lba
            java.lang.String r1 = "city"
            goto L2f
        Lae:
            java.lang.String r0 = "homepage_follow"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Lba
            java.lang.String r1 = "follow"
            goto L2f
        Lba:
            java.lang.String r1 = ""
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1132100fSP.LIZ(boolean):java.util.Map");
    }

    public static void LJIIIZ(Map map) {
        String str;
        String str2;
        boolean z;
        String strLJJJJZ;
        Object obj;
        String strLJJL;
        String enterFrom;
        HashMap map2 = new HashMap();
        try {
            C1134430fWA.LIZ.getClass();
            String str3 = "";
            if (!C1134430fWA.LJIILLIIL.get()) {
                InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) GoldPendantService.INSTANCE.query(InterfaceC1128920fNH.class);
                if (interfaceC1126420fJF == null || (enterFrom = interfaceC1126420fJF.getEnterFrom()) == null) {
                    enterFrom = "";
                }
                map2.put("enter_from", enterFrom);
            } else {
                map2.put("enter_from", "playlet");
                String strLIZLLL = C1134430fWA.LIZLLL();
                if (strLIZLLL != null) {
                    map2.put("playlet_type", new JSONObject(strLIZLLL).optString("playlet_type"));
                }
            }
            map2.put("fold_status", LIZIZ());
            GoldPendantService goldPendantService = GoldPendantService.INSTANCE;
            InterfaceC1132180fSX interfaceC1132180fSX = (InterfaceC1132180fSX) goldPendantService.query(InterfaceC1132180fSX.class);
            if (interfaceC1132180fSX != null && (strLJJL = interfaceC1132180fSX.LJJL()) != null) {
                str3 = strLJJL;
            }
            map2.put("group_id", str3);
            if (AccountProxyService.userService().isLogin()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            map2.put("is_login", str2);
            InterfaceC1132150fSU interfaceC1132150fSU = (InterfaceC1132150fSU) goldPendantService.query(InterfaceC1132150fSU.class);
            if (interfaceC1132150fSU == null || !interfaceC1132150fSU.LLILLL()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                map2.put("activity_name", "liuliang_diaodu");
                map2.put("task_id", interfaceC1132150fSU.getTaskId());
                map2.put("page", "liuliang_diaodu_yihua");
            } else {
                map2.put("page", "other");
            }
            if (map != null) {
                map2.putAll(map);
            }
            Map mapLIZIZ = C1134430fWA.LIZIZ();
            if (mapLIZIZ != null && (obj = mapLIZIZ.get("previous_page")) != null) {
                map2.put("previous_page", obj);
            }
            InterfaceC1134890fWu interfaceC1134890fWu = C1134430fWA.LJJ.get("playlet");
            if (interfaceC1134890fWu != null && (strLJJJJZ = interfaceC1134890fWu.LJJJJZ()) != null && strLJJJJZ.length() > 0) {
                String strOptString = new JSONObject(strLJJJJZ).optString("first_page");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() > 0) {
                    map2.put("first_page", strOptString);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.uti.vid35", "pro2bars", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        map2.putAll(LIZ(false));
        if (LIZJ) {
            LIZJ = false;
            map2.put("launch_duration", String.valueOf(System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ));
        }
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            LIZ = DowngradeTriggerServiceImpl.LJI().LJ().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(map2, (HashMap<String, String>) 327), 170));
            LIZIZ = DowngradeTriggerServiceImpl.LJI().LIZLLL().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(map2, (HashMap<String, String>) 328), 170));
        } else {
            TrackerAttributionWrapper.LIZJ("read_progress_bar_show", "com.ss.android.ugc.pendant_base.util.VideoEventUtils", "com.ss.android.ugc.pendant_base.util.VideoEventUtils", "sendReadProgressBarShowEvent", "(Ljava/util/HashMap;)V", "0", map2);
        }
        IPendantTypeService iPendantTypeServiceLJIIJ = PendantTypeService.LJIIJ();
        if (iPendantTypeServiceLJIIJ != null && !iPendantTypeServiceLJIIJ.LIZJ()) {
            str = "lucky_allowance_progress";
        } else {
            str = "lucky_progress";
        }
        C1138780fdB.LIZIZ(str);
    }

    public static void LIZJ(String barType, String mainText, String secText) {
        Intrinsics.checkNotNullParameter(barType, "barType");
        Intrinsics.checkNotNullParameter(mainText, "mainText");
        Intrinsics.checkNotNullParameter(secText, "secText");
        HashMap map = new HashMap();
        map.put("bar_type", barType);
        map.put("maintext", mainText);
        map.put("sectext", secText);
        TrackerAttributionWrapper.LIZJ("read_progress_bar_show_bar_change_show", "com.ss.android.ugc.pendant_base.util.VideoEventUtils", "com.ss.android.ugc.pendant_base.util.VideoEventUtils", "mobBarChangeShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0", map);
    }

    public static void LJ(String str, String reason, String enterFrom) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (FloatViewActiveStatusManager.a.LJJIJL() && !C1131490fRQ.LIZIZ()) {
            HashMap map = new HashMap();
            if (str == null) {
                str = "0";
            }
            map.put("group_id", str);
            map.put(MiPushCommandMessage.KEY_REASON, reason);
            map.put("enter_from", enterFrom);
            TrackerAttributionWrapper.LIZJ("read_progress_time_out", "com.ss.android.ugc.pendant_base.util.VideoEventUtils", "com.ss.android.ugc.pendant_base.util.VideoEventUtils", "mocVideoPlayPause", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0", map);
        }
    }

    public static void LJFF(C1131800fRv c1131800fRv, float f, String enterFrom) {
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (FloatViewActiveStatusManager.a.LJJIJL() && !C1131490fRQ.LIZIZ()) {
            HashMap map = new HashMap();
            if (c1131800fRv == null || (strLIZLLL = c1131800fRv.LIZLLL()) == null) {
                strLIZLLL = "0";
            }
            map.put("group_id", strLIZLLL);
            map.put("prc", String.valueOf(f));
            map.put("enter_from", enterFrom);
            map.put("fold_status", LIZIZ());
            map.put("bar_finish_duration", String.valueOf(((long) (FloatViewActiveStatusManager.e * f)) / 1000));
            map.put("bar_all_duration", String.valueOf(FloatViewActiveStatusManager.e / 1000));
            TrackerAttributionWrapper.LIZJ("read_progress_bar_duration", "com.ss.android.ugc.pendant_base.util.VideoEventUtils", "com.ss.android.ugc.pendant_base.util.VideoEventUtils", "mocVideoPlayProgress", "(Lcom/ss/android/ugc/pendant_base/pipeline/video/VideoPlayerState;FLjava/lang/String;)V", "0", map);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(java.lang.String r16, java.util.Map r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1132100fSP.LJI(java.lang.String, java.util.Map, boolean):void");
    }
}
