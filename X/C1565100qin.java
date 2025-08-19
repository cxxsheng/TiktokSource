package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.commercialize.track.AutoTrackerHostTrackServiceKt;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live_ad.utils.LiveAdUtilsKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0qin, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565100qin extends AbsAdRouterHandler {
    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
    public final String LJI() {
        return "profile_local_open_url_im_poi";
    }

    public final JSONObject LJIIL() {
        JSONObject jSONObject = new JSONObject();
        try {
            String queryParameter = LJIIIZ().getQueryParameter("enterExt");
            if (queryParameter != null && AutoTrackerHostTrackServiceKt.isNotEmptyStr(queryParameter)) {
                jSONObject = new JSONObject(queryParameter);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.adr.re.pr.ProfileOpenUrlPoiIMHandler", "getEnterExtJson", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONObject;
        }
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean canHandle() {
        String openUrl;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LIZLLL());
        Aweme awemeLIZLLL = LIZLLL();
        if (awemeLIZLLL != null && AwemeAdRankUtilsKt.LIZ(awemeLIZLLL) && awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getOriginalSystemOrigin() == 72 && (openUrl = awemeRawAdLIZIZ.getOpenUrl()) != null && StringsKt__StringsKt.contains$default((CharSequence) openUrl, (CharSequence) "im/poi", false, 2, (Object) null)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean LIZ() {
        long jLongValue;
        String logExtra;
        String string;
        Long creativeId;
        if (LIZLLL() == null) {
            string = LJIIIIZZ();
        } else {
            String strLJIIIIZZ = LJIIIIZZ();
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LIZLLL());
            if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
                jLongValue = creativeId.longValue();
            } else {
                jLongValue = 0;
            }
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(LIZLLL());
            if (awemeRawAdLIZIZ2 == null || (logExtra = awemeRawAdLIZIZ2.getLogExtra()) == null) {
                logExtra = "";
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cid", jLongValue);
                jSONObject.put("log_extra", logExtra);
                JSONObject jSONObjectLJIIJJI = LJIIJJI(jSONObject);
                Uri uriLJIIIZ = LJIIIZ();
                Intrinsics.checkNotNullExpressionValue(uriLJIIIZ, "<get-uri>(...)");
                string = LiveAdUtilsKt.LIZ(uriLJIIIZ, "enterExt", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIIJJI)).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                try {
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    th = th;
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.adr.re.pr.ProfileOpenUrlPoiIMHandler", "urlAppendAdInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    SmartRouter.buildRoute(LJFF(), string).open();
                    return true;
                }
            } catch (Throwable th2) {
                th = th2;
                string = strLJIIIIZZ;
            }
        }
        SmartRouter.buildRoute(LJFF(), string).open();
        return true;
    }

    public final JSONObject LJIIJJI(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2 = LJIIL();
            JSONObject jSONObject3 = new JSONObject();
            String strOptString = jSONObject2.optString("leads_extra", "");
            if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                jSONObject3 = new JSONObject(strOptString);
            }
            jSONObject3.put("ad_info", jSONObject);
            Result.m1866constructorimpl(jSONObject2.put("leads_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3)));
            return jSONObject2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.adr.re.pr.ProfileOpenUrlPoiIMHandler", "enterExtAddAdInfo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONObject2;
        }
    }
}
