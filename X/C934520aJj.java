package X;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.ies.ugc.aweme.commercialize.splash.show.SplashAdActivity;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aJj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934520aJj implements InterfaceC934490aJg {
    public final /* synthetic */ SplashAdActivity LIZ;
    public final /* synthetic */ C18YM LIZIZ;

    public final void LIZIZ() {
        this.LIZ.l = true;
    }

    @Override // X.InterfaceC934490aJg
    public final void onFallback() {
        SplashAdActivity splashAdActivity = this.LIZ;
        splashAdActivity.l = false;
        C18YM c18ym = this.LIZIZ;
        if (c18ym != null) {
            C1569190qpO.LIZ(splashAdActivity, c18ym.LJIIIZ, c18ym.LIZ, c18ym.LJ, true, c18ym, c18ym.LJIIZILJ);
        }
        SplashAdLogger.SHOW.d("SplashAdActivity", "finish by click");
        splashAdActivity.finish();
    }

    @Override // X.InterfaceC934490aJg
    public final void LIZ(C934460aJd liveState) {
        long jLongValue;
        String logExtra;
        String string;
        Intrinsics.checkNotNullParameter(liveState, "liveState");
        this.LIZ.l = false;
        long jLongValue2 = 0;
        String str = "";
        if (liveState.LIZIZ() && liveState.LIZ()) {
            SplashAdLogger.SHOW.i("SplashAdActivity", "直播间开播");
            Long l = liveState.LIZ;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            Bundle bundle = new Bundle();
            bundle.putString("enter_method", "video_head");
            bundle.putLong("live.intent.extra.ROOM_ID", jLongValue);
            bundle.putBoolean("enter_from_effect_ad", true);
            HashMap map = new HashMap();
            InterfaceC1569450qpo interfaceC1569450qpo = this.LIZ.k;
            if (interfaceC1569450qpo == null || (logExtra = interfaceC1569450qpo.getLogExtra()) == null) {
                logExtra = "";
            }
            map.put("log_extra", logExtra);
            InterfaceC1569450qpo interfaceC1569450qpo2 = this.LIZ.k;
            if (interfaceC1569450qpo2 == null || (string = Long.valueOf(interfaceC1569450qpo2.getId()).toString()) == null) {
                string = "";
            }
            map.put("value", string);
            map.put("enter_from_merge", "aweme_splash");
            bundle.putSerializable("live_effect_ad_log_extra_map", map);
            Activity mainActivity = ActivityStack.getMainActivity();
            if (mainActivity != null && jLongValue > 0) {
                LiveOuterService.LLLLLLIL().LJJLIL();
                C937470aOU c937470aOU = C620150ODy.LIZ;
                Intrinsics.checkNotNullExpressionValue(c937470aOU, "getLiveWatcherUtils(...)");
                C923160a1P c923160a1P = new C923160a1P(mainActivity, jLongValue);
                AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
                abstractC922680a0d.LJ = "aweme_splash";
                abstractC922680a0d.LJII = bundle;
                c937470aOU.LIZJ(c923160a1P);
            }
            this.LIZ.finish();
        } else {
            SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
            splashAdLogger.i("SplashAdActivity", "直播间未开播");
            SplashAdActivity splashAdActivity = this.LIZ;
            C18YM c18ym = this.LIZIZ;
            splashAdActivity.getClass();
            if (c18ym != null) {
                C1569190qpO.LIZ(splashAdActivity, c18ym.LJIIIZ, c18ym.LIZ, c18ym.LJ, true, c18ym, c18ym.LJIIZILJ);
            }
            splashAdLogger.d("SplashAdActivity", "finish by click");
            splashAdActivity.finish();
        }
        C18YM splashAdInfo = this.LIZIZ;
        String str2 = liveState.LIZIZ;
        if (str2 != null) {
            str = str2;
        }
        Long l2 = liveState.LIZ;
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        long j = liveState.LIZJ;
        Intrinsics.checkNotNullParameter(splashAdInfo, "splashAdInfo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("error_des", str);
        linkedHashMap.put("room_id", Long.valueOf(jLongValue2));
        linkedHashMap.put("duration", Long.valueOf(j));
        C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("splash_ad", "splash_raw_live_check", String.valueOf(splashAdInfo.LIZ), splashAdInfo.LJ, "0", null);
        c19818112ZcLIZ.LIZ(linkedHashMap);
        c19818112ZcLIZ.LJIIIZ();
    }

    public C934520aJj(SplashAdActivity splashAdActivity, C18YM c18ym) {
        this.LIZ = splashAdActivity;
        this.LIZIZ = c18ym;
    }
}
