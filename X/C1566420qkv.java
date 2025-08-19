package X;

import android.content.Context;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.AdRouterTask;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qkv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566420qkv {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r21, org.json.JSONObject r22, org.json.JSONObject r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 519
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1566420qkv.LIZ(android.content.Context, org.json.JSONObject, org.json.JSONObject):void");
    }

    public static void LIZIZ(Context context, String openUrl, JSONObject jsbParams, JSONObject res) {
        String strOptString;
        AwemeRawAd awemeRawAdLIZIZ;
        Map<String, CardStruct> cardInfos;
        CardStruct cardStruct;
        JSONObject cardData;
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        Intrinsics.checkNotNullParameter(jsbParams, "jsbParams");
        Intrinsics.checkNotNullParameter(res, "res");
        if (context == null) {
            return;
        }
        IAdRouterTaskFactoryService iAdRouterTaskFactoryService = C1555220qSr.LIZ;
        C1554520qRj c1554520qRjLJIIIIZZ = iAdRouterTaskFactoryService.LJIIIIZZ(C1566440qkx.i, "draw_ad");
        c1554520qRjLJIIIIZZ.LIZIZ.LJIILJJIL = true;
        c1554520qRjLJIIIIZZ.LIZ.LJI = 25;
        C1554600qRr c1554600qRr = c1554520qRjLJIIIIZZ.LIZJ;
        c1554600qRr.getClass();
        c1554600qRr.LIZ = openUrl;
        C1554530qRk c1554530qRk = c1554520qRjLJIIIIZZ.LIZLLL;
        String strOptString2 = jsbParams.optString("mp_url");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        c1554530qRk.getClass();
        c1554530qRk.LIZ = strOptString2;
        c1554520qRjLJIIIIZZ.LJIIIIZZ.LIZIZ = jsbParams.optString("lynx_url");
        C1554320qRP c1554320qRP = c1554520qRjLJIIIIZZ.LIZIZ;
        String strOptString3 = jsbParams.optString("web_url");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        c1554320qRP.getClass();
        c1554320qRP.LIZ = strOptString3;
        C1554320qRP c1554320qRP2 = c1554520qRjLJIIIIZZ.LIZIZ;
        String strOptString4 = jsbParams.optString("web_title");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        c1554320qRP2.getClass();
        c1554320qRP2.LIZIZ = strOptString4;
        Aweme aweme = C1566440qkx.i;
        String strLJI = null;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (cardInfos = awemeRawAdLIZIZ.getCardInfos()) != null && (cardStruct = cardInfos.get("3")) != null && (cardData = cardStruct.getCardData()) != null) {
            strOptString = cardData.optString("compliance_data");
        } else {
            strOptString = null;
        }
        c1554520qRjLJIIIIZZ.LJFF.LJIILIIL = strOptString;
        AdRouterTask adRouterTaskLJ = iAdRouterTaskFactoryService.LJ(c1554520qRjLJIIIIZZ, context);
        adRouterTaskLJ.execute();
        AbsAdRouterHandler absAdRouterHandler = adRouterTaskLJ.LIZLLL;
        if (absAdRouterHandler != null) {
            strLJI = absAdRouterHandler.LJI();
        }
        String str = AbsAdRouterHandler.LJIIIIZZ;
        if (Intrinsics.areEqual(strLJI, "mini_pro")) {
            res.put("mp_status", 1);
            return;
        }
        if (Intrinsics.areEqual(strLJI, "lynx_landpage")) {
            res.put("lynx_status", 1);
        } else if (!Intrinsics.areEqual(strLJI, "web_landpage") && !Intrinsics.areEqual(strLJI, AbsAdRouterHandler.LJIILJJIL)) {
            res.put("open_status", 1);
        } else {
            res.put("web_status", 1);
        }
    }
}
