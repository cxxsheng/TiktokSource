package X;

import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YJ4, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YJ4 {
    @JvmStatic
    public static final boolean LIZJ(SearchAggregateCommodity searchAggregateCommodity) {
        AwemeRawAd awemeRawAd;
        AwemeRawAd awemeRawAd2;
        AwemeRawAd awemeRawAd3;
        if (searchAggregateCommodity != null) {
            awemeRawAd = searchAggregateCommodity.getAwemeRawAd();
        } else {
            awemeRawAd = null;
        }
        if (awemeRawAd != null && searchAggregateCommodity != null && (awemeRawAd2 = searchAggregateCommodity.getAwemeRawAd()) != null && awemeRawAd2.getAdStyleType() == 29 && (awemeRawAd3 = searchAggregateCommodity.getAwemeRawAd()) != null && awemeRawAd3.getLive2ImageIsGoodsDetails()) {
            return true;
        }
        return false;
    }

    public static JSONObject LIZ(AwemeRawAd awemeRawAd, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!C861680XkR.LIZ()) {
            return jSONObject;
        }
        String str2 = "";
        if (str == null) {
            str = "";
        }
        try {
            jSONObject.put("search_id", str);
            String creativeIdStr = awemeRawAd.getCreativeIdStr();
            if (creativeIdStr != null) {
                str2 = creativeIdStr;
            }
            jSONObject.put("search_result_id", str2);
            jSONObject.put("value", awemeRawAd.getCreativeIdStr());
            jSONObject.put("is_ad", "true");
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.uti.sea41", "buseap", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r3, org.json.JSONObject r4) {
        /*
            java.lang.String r0 = "entranceInfoJson"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r1 = "room_id"
            r2 = 0
            if (r3 == 0) goto L52
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = r3.getAwemeRawAd()     // Catch: java.lang.Exception -> L55
            if (r0 == 0) goto L52
            java.lang.String r0 = r0.getLive2ImageRoomId()     // Catch: java.lang.Exception -> L55
        L14:
            r4.putOpt(r1, r0)     // Catch: java.lang.Exception -> L55
            java.lang.String r1 = "anchor_id"
            if (r3 == 0) goto L50
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = r3.getAwemeRawAd()     // Catch: java.lang.Exception -> L55
            if (r0 == 0) goto L50
            java.lang.String r0 = r0.getLive2ImageAnchorId()     // Catch: java.lang.Exception -> L55
        L25:
            r4.putOpt(r1, r0)     // Catch: java.lang.Exception -> L55
            java.lang.String r1 = "product_id"
            if (r3 == 0) goto L36
            com.ss.android.ugc.aweme.discover.model.Commodity r0 = r3.getCommodity()     // Catch: java.lang.Exception -> L55
            if (r0 == 0) goto L36
            java.lang.String r2 = r0.getGid()     // Catch: java.lang.Exception -> L55
        L36:
            r4.putOpt(r1, r2)     // Catch: java.lang.Exception -> L55
            java.lang.String r1 = "uid"
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()     // Catch: java.lang.Exception -> L55
            java.lang.String r0 = r0.getCurUserId()     // Catch: java.lang.Exception -> L55
            r4.putOpt(r1, r0)     // Catch: java.lang.Exception -> L55
            java.lang.String r1 = "log_extra"
            java.lang.String r0 = X.C0YNF.LIZ(r3)     // Catch: java.lang.Exception -> L55
            r4.putOpt(r1, r0)     // Catch: java.lang.Exception -> L55
            goto L54
        L50:
            r0 = r2
            goto L25
        L52:
            r0 = r2
            goto L14
        L54:
            return
        L55:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.d.com5.uti.sea41"
            java.lang.String r2 = "puadpar1tenti"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YJ4.LIZLLL(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, org.json.JSONObject):void");
    }

    @JvmStatic
    public static final void LJ(SearchAggregateCommodity searchAggregateCommodity, IEntranceInfo iEntranceInfo) {
        String live2ImageRoomId;
        String live2ImageAnchorId;
        Commodity commodity;
        AwemeRawAd awemeRawAd;
        AwemeRawAd awemeRawAd2;
        if (iEntranceInfo != null) {
            try {
                Pair<String, ? extends Object>[] pairArr = new Pair[5];
                String gid = null;
                if (searchAggregateCommodity != null && (awemeRawAd2 = searchAggregateCommodity.getAwemeRawAd()) != null) {
                    live2ImageRoomId = awemeRawAd2.getLive2ImageRoomId();
                } else {
                    live2ImageRoomId = null;
                }
                pairArr[0] = TuplesKt.to("room_id", live2ImageRoomId);
                if (searchAggregateCommodity != null && (awemeRawAd = searchAggregateCommodity.getAwemeRawAd()) != null) {
                    live2ImageAnchorId = awemeRawAd.getLive2ImageAnchorId();
                } else {
                    live2ImageAnchorId = null;
                }
                pairArr[1] = TuplesKt.to("anchor_id", live2ImageAnchorId);
                if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null) {
                    gid = commodity.getGid();
                }
                pairArr[2] = TuplesKt.to("product_id", gid);
                pairArr[3] = TuplesKt.to("uid", AccountProxyService.userService().getCurUserId());
                pairArr[4] = TuplesKt.to("log_extra", C0YNF.LIZ(searchAggregateCommodity));
                iEntranceInfo.putAll(pairArr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.uti.sea41", "puadpar1tentisdk", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @JvmStatic
    public static final JSONObject LIZIZ(String str, AwemeRawAd awemeRawAd, String carrierSource) throws JSONException {
        Intrinsics.checkNotNullParameter(carrierSource, "carrierSource");
        JSONObject jSONObject = new JSONObject();
        if (!C861680XkR.LIZ()) {
            return jSONObject;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("search_params", LIZ(awemeRawAd, str));
            jSONObject2.put("carrier_source", carrierSource);
            jSONObject2.put("source_method", "product_card");
            jSONObject.put("entrance_info", jSONObject2);
            jSONObject2.put("log_extra", awemeRawAd.getLogExtra());
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.uti.sea41", "con6met1entip", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJFF(android.content.Context r3, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r4, org.json.JSONObject r5) throws org.json.JSONException {
        /*
            java.lang.String r0 = "searchParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r1 = "search_result_id"
            r2 = 0
            if (r4 == 0) goto L39
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = r4.getAwemeRawAd()     // Catch: java.lang.Exception -> L3c
            if (r0 == 0) goto L39
            java.lang.String r0 = r0.getCreativeIdStr()     // Catch: java.lang.Exception -> L3c
        L14:
            r5.putOpt(r1, r0)     // Catch: java.lang.Exception -> L3c
            java.lang.String r1 = "value"
            if (r4 == 0) goto L25
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = r4.getAwemeRawAd()     // Catch: java.lang.Exception -> L3c
            if (r0 == 0) goto L25
            java.lang.String r2 = r0.getCreativeIdStr()     // Catch: java.lang.Exception -> L3c
        L25:
            r5.putOpt(r1, r2)     // Catch: java.lang.Exception -> L3c
            java.lang.String r1 = "is_ad"
            java.lang.String r0 = "true"
            r5.putOpt(r1, r0)     // Catch: java.lang.Exception -> L3c
            java.lang.String r1 = "search_enter_from_merge"
            java.lang.String r0 = X.C0YNF.LIZLLL(r3)     // Catch: java.lang.Exception -> L3c
            r5.putOpt(r1, r0)     // Catch: java.lang.Exception -> L3c
            goto L3b
        L39:
            r0 = r2
            goto L14
        L3b:
            return
        L3c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.d.com5.uti.sea41"
            java.lang.String r2 = "puadpar1tseap"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YJ4.LJFF(android.content.Context, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, org.json.JSONObject):void");
    }
}
