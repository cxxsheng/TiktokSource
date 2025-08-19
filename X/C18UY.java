package X;

import android.graphics.Rect;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.InnerService;
import com.bytedance.ies.ugc.aweme.commercialize.splash.log.TopviewBootMonitorTask;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18UY, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18UY {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    public static void LJIIJ() {
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add((LegoTask) new TopviewBootMonitorTask());
        transaction.commit();
    }

    public static void LJIIIZ() {
        long jCurrentTimeMillis;
        String str = null;
        C1572920qvP c1572920qvP = new C1572920qvP("draw_ad", "splash_request_show_interval", str, str, str, str, str, 124);
        Keva repo = Keva.getRepo("splash_keva_repo");
        if (repo.getLong("splash_last_request_time_stamp", 0L) == 0) {
            jCurrentTimeMillis = -1;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() - repo.getLong("splash_last_request_time_stamp", 0L);
        }
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(c1572920qvP);
        c1570200qr1LIZ.LJIILIIL.LIZJ(Long.valueOf(jCurrentTimeMillis), "interval");
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(repo.getInt("splash_last_request_scene", -1)), Scene.SCENE_SERVICE);
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(InnerService.LIZIZ.LIZ().LIZIZ ? 1 : 0), "is_cold_start");
        c1570200qr1LIZ.LIZIZ();
    }

    public static String LIZLLL(Aweme aweme) {
        if (CommonAdDataBaseUtils.LJJLJ(aweme)) {
            return "top_live";
        }
        return "top_view";
    }

    public static void LJIIIIZZ(final long j) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Task.call(new Callable() { // from class: X.18Ob
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "splash_fake_screen_duration", null, null, null, null, null, 124));
                c1570200qr1LIZ.LJIILIIL.LIZLLL(Float.valueOf(j / 1000.0f), "duration");
                c1570200qr1LIZ.LJIILIIL.LIZLLL(Integer.valueOf(!InnerService.LIZIZ.LIZ().LIZIZ ? 1 : 0), "is_hot");
                c1570200qr1LIZ.LJIILIIL.LIZLLL(ProfileManager.VERSION, "is_combine");
                c1570200qr1LIZ.LJIILIIL.LIZJ(Long.valueOf(jCurrentTimeMillis - C18UY.LIZ), "boot_duration");
                c1570200qr1LIZ.LIZIZ();
                return Unit.INSTANCE;
            }
        }, Task.BACKGROUND_EXECUTOR);
    }

    public static Integer LIZ(String str) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("rit")) {
                    return Integer.valueOf(jSONObject.optInt("rit"));
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.log.spl31", "gadrit", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    @JvmStatic
    public static final String LIZIZ(Aweme aweme) {
        AwemeSplashInfo.ClickArea clickArea;
        AwemeSplashInfo splashInfo;
        Gson gson = GsonProvider.CC.get().getGson();
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null) {
            clickArea = splashInfo.getClickArea();
        } else {
            clickArea = null;
        }
        String json = GsonProtectorUtils.toJson(gson, clickArea);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public static void LJI(C18U6 splashPickModel, C934460aJd liveState) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(splashPickModel, "splashPickModel");
        Intrinsics.checkNotNullParameter(liveState, "liveState");
        String str = liveState.LIZIZ;
        if (str == null) {
            str = "";
        }
        Long l = liveState.LIZ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        long j = liveState.LIZJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("error_des", str);
        linkedHashMap.put("room_id", Long.valueOf(jLongValue));
        linkedHashMap.put("duration", Long.valueOf(j));
        linkedHashMap.put("is_topview", Boolean.valueOf(!splashPickModel.LJIIIZ));
        linkedHashMap.put("is_timeout", Boolean.valueOf(Intrinsics.areEqual(liveState.LIZIZ, "timeout")));
        C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("splash_ad", "splash_live_check", String.valueOf(splashPickModel.LJ), splashPickModel.LIZLLL, "0", null);
        c19818112ZcLIZ.LIZ(linkedHashMap);
        c19818112ZcLIZ.LJIIIZ();
    }

    public static int LIZJ(float f, float f2, Rect rect) {
        float fMin = Math.min(Math.abs(f - rect.left), Math.abs(f - rect.right));
        float fMin2 = Math.min(Math.abs(f2 - rect.top), Math.abs(f2 - rect.bottom));
        if (fMin > rect.left && fMin < rect.right) {
            return (int) fMin2;
        }
        if (fMin2 <= rect.bottom || fMin2 >= rect.top) {
            fMin = (float) Math.sqrt((fMin * fMin) + (fMin2 * fMin2));
        }
        return (int) fMin;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(java.lang.String r10, X.C18UK r11, androidx.fragment.app.Fragment r12) {
        /*
            java.lang.String r0 = "buttonLocation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            if (r11 != 0) goto L8
            return
        L8:
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = r11.LJI
            r2 = 0
            r3 = 0
            androidx.lifecycle.ViewModelProvider r1 = X.C951690alQ.LIZ(r12, r2, r3)
            if (r1 == 0) goto L8e
            java.lang.Class<com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM> r0 = com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)
            com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM r0 = (com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM) r0
            if (r0 == 0) goto L8e
            if (r6 == 0) goto L22
            java.lang.String r2 = r6.getAid()
        L22:
            X.18UZ r0 = r0.C
            if (r0 == 0) goto L8e
            X.0UZd r0 = r0.a1(r2)
            if (r0 == 0) goto L8e
            long r0 = r0.LIZIZ
        L2e:
            boolean r2 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJLIIIJLJLI(r6)
            if (r2 == 0) goto L3b
            long r0 = java.lang.System.currentTimeMillis()
            long r4 = r11.LJII
            long r0 = r0 - r4
        L3b:
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            java.lang.String r2 = "duration"
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r9.put(r2, r0)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            float r0 = r11.LJIIIIZZ
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "click_x"
            r2.put(r0, r1)
            float r0 = r11.LJIIIZ
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "click_y"
            r2.put(r0, r1)
            java.lang.String r0 = "button_location"
            r2.put(r0, r10)
            java.lang.String r1 = "ad_extra_data"
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r2)
            r9.put(r1, r0)
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r2 = r0.getApplicationContext()
            org.json.JSONObject r1 = X.AnonymousClass1980.LJIILJJIL(r2, r6, r9, r3)
            java.lang.String r0 = "skip"
            X.AnonymousClass1980.onRawAdEvent(r2, r0, r6, r1)
            com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService r5 = com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices.getSplashAdService()
            java.lang.String r7 = "draw_ad"
            java.lang.String r8 = "topview_splash_skip"
            r10 = 0
            r5.LJIIJ(r6, r7, r8, r9, r10)
            return
        L8e:
            r0 = 0
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18UY.LJII(java.lang.String, X.18UK, androidx.fragment.app.Fragment):void");
    }

    @JvmStatic
    public static final void LJ(Aweme aweme, int i, Integer num, Integer num2) {
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "ad_click", null);
        c19818112ZcLJ.LIZLLL(LIZLLL(aweme), "refer");
        c19818112ZcLJ.LIZJ(LIZIZ(aweme), "click_area");
        c19818112ZcLJ.LIZJ(Integer.valueOf(i), "click_type");
        if (num2 != null) {
            c19818112ZcLJ.LIZJ(num2, "button_diff");
        }
        if (num != null) {
            c19818112ZcLJ.LIZJ(num, "breath_diff");
        }
        c19818112ZcLJ.LJIIIZ();
    }

    public static void LJFF(long j, long j2, Aweme aweme, String errorMsg) {
        AwemeSplashInfo splashInfo;
        String logExtra;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("error_des", errorMsg);
        linkedHashMap.put("room_id", Long.valueOf(j));
        linkedHashMap.put("duration", Long.valueOf(j2));
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null) {
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            String strValueOf = String.valueOf(splashInfo.splashCreateId);
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                logExtra = awemeRawAdLIZIZ2.getLogExtra();
            } else {
                logExtra = null;
            }
            C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("draw_ad", "splash_raw_live_check", strValueOf, logExtra, "0", null);
            c19818112ZcLIZ.LIZ(linkedHashMap);
            c19818112ZcLIZ.LJIIIZ();
        }
    }
}
