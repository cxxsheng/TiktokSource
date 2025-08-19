package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorInfoExtra;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.167J, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C167J {
    public static final C167J LIZ = new C167J();

    public static Map LIZ(String str) {
        JSONObject jSONObject;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ut.fee", "getAdExtraDataMapFromJsonString", "org/json/JSONException", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap.put(next, jSONObject.optString(next));
            }
        }
        return linkedHashMap;
    }

    public final void LJI(Aweme aweme, String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Object objCreateFailure;
        String str2;
        PoiStruct poiAnchorStructV2;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiAnchorInfoExtra poiAnchorInfoExtra;
        String bizId;
        PoiStruct poiAnchorStructV22;
        HashMap<String, String> mobParams;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        String str3;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        boolean z = true;
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (((awemeRawAdLIZIZ3 != null && awemeRawAdLIZIZ3.getDouPlusType() == 1) || ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getDouPlusType() == 2)) && 1 != 0 && this != null) {
                C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
                c19810812WhLIZ.LIZ = str;
                c19810812WhLIZ.LIZIZ = "realtime_click";
                c19810812WhLIZ.LJIIIZ("poi_point");
                if (aweme != null) {
                    awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ2 = null;
                }
                c19810812WhLIZ.LJFF(awemeRawAdLIZIZ2);
                JSONObject jSONObject = new JSONObject();
                if (aweme == null || (commonAnchorStruct = aweme.commonAnchor) == null || (commonAnchorBasicInfoStruct2 = commonAnchorStruct.basicInfo) == null || commonAnchorBasicInfoStruct2.type != 13010) {
                    z = false;
                }
                String str4 = "";
                if (z) {
                    CommonAnchorStruct commonAnchorStruct2 = aweme.commonAnchor;
                    if (commonAnchorStruct2 != null && (commonAnchorBasicInfoStruct = commonAnchorStruct2.basicInfo) != null && (str3 = commonAnchorBasicInfoStruct.extra) != null) {
                        try {
                            PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = (PoiTradeGoodsLifeComment) GsonUtil.fromJson(str3, PoiTradeGoodsLifeComment.class);
                            JSONObject jSONObject2 = new JSONObject();
                            String spuId = poiTradeGoodsLifeComment.getSpuId();
                            if (spuId != null) {
                                str4 = spuId;
                            }
                            jSONObject2.put("groupon_id", str4);
                            Result.m1866constructorimpl(jSONObject.put("ad_extra_data", jSONObject2));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ut.fee", "logOnlyDouPlusAdV2", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                } else {
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        if (aweme == null || (((poiAnchorStructV22 = aweme.getPoiAnchorStructV2()) == null || (str2 = poiAnchorStructV22.poiId) == null) && ((mobParams = aweme.getMobParams()) == null || (str2 = mobParams.get("poi_id")) == null))) {
                            str2 = "";
                        }
                        jSONObject3.put("poi_id", str2);
                        if (aweme != null && (poiAnchorStructV2 = aweme.getPoiAnchorStructV2()) != null && (poiExtJsonStruct = poiAnchorStructV2.poiJsonStruct) != null && (poiAnchorInfoExtra = poiExtJsonStruct.getPoiAnchorInfoExtra()) != null && (bizId = poiAnchorInfoExtra.getBizId()) != null) {
                            str4 = bizId;
                        }
                        jSONObject3.put("groupon_id", str4);
                        objCreateFailure = jSONObject.put("ad_extra_data", jSONObject3);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.ut.fee", "logOnlyDouPlusAdV2", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1865boximpl(objCreateFailure);
                }
                c19810812WhLIZ.LJI(jSONObject);
                c19810812WhLIZ.LJIIJ(null);
            }
        }
    }

    public static void LJII(Context context, String str, String str2) {
        AnonymousClass1662.LIZIZ().LJIIJJI(context, AwemeService.LJIJI().LJI(str), str2);
    }

    public final void LJFF(Aweme aweme, String str, String str2) throws JSONException {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        String str3;
        PoiStruct poiStruct;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiAnchorInfoExtra poiAnchorInfoExtra;
        String bizId;
        PoiStruct poiStruct2;
        HashMap<String, String> mobParams;
        AnchorInfo anchorInfo;
        String extra;
        AnchorInfo anchorInfo2;
        Integer type;
        boolean z = true;
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (((awemeRawAdLIZIZ3 != null && awemeRawAdLIZIZ3.getDouPlusType() == 1) || ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getDouPlusType() == 2)) && 1 != 0 && this != null) {
                C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
                c19810812WhLIZ.LIZ = str;
                c19810812WhLIZ.LIZIZ = "realtime_click";
                c19810812WhLIZ.LJIIIZ(str2);
                if (aweme != null) {
                    awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ2 = null;
                }
                c19810812WhLIZ.LJFF(awemeRawAdLIZIZ2);
                JSONObject jSONObject = new JSONObject();
                if (aweme == null || (anchorInfo2 = aweme.getAnchorInfo()) == null || (type = anchorInfo2.getType()) == null || type.intValue() != 13010) {
                    z = false;
                }
                String str4 = "";
                if (z) {
                    if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null) {
                        try {
                            PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = (PoiTradeGoodsLifeComment) GsonUtil.fromJson(extra, PoiTradeGoodsLifeComment.class);
                            JSONObject jSONObject2 = new JSONObject();
                            String spuId = poiTradeGoodsLifeComment.getSpuId();
                            if (spuId != null) {
                                str4 = spuId;
                            }
                            jSONObject2.put("groupon_id", str4);
                            jSONObject.put("ad_extra_data", jSONObject2);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ut.fee", "logOnlyDouPlusAd", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                } else {
                    JSONObject jSONObject3 = new JSONObject();
                    if (aweme == null || (((poiStruct2 = aweme.getPoiStruct()) == null || (str3 = poiStruct2.poiId) == null) && ((mobParams = aweme.getMobParams()) == null || (str3 = mobParams.get("poi_id")) == null))) {
                        str3 = "";
                    }
                    jSONObject3.put("poi_id", str3);
                    if (aweme != null && (poiStruct = aweme.getPoiStruct()) != null && (poiExtJsonStruct = poiStruct.poiJsonStruct) != null && (poiAnchorInfoExtra = poiExtJsonStruct.getPoiAnchorInfoExtra()) != null && (bizId = poiAnchorInfoExtra.getBizId()) != null) {
                        str4 = bizId;
                    }
                    jSONObject3.put("groupon_id", str4);
                    jSONObject.put("ad_extra_data", jSONObject3);
                }
                c19810812WhLIZ.LJI(jSONObject);
                c19810812WhLIZ.LJIIJ(null);
            }
        }
    }

    public final void LIZLLL(Aweme aweme, String str, String str2, String str3) throws JSONException {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        String str4;
        String authorUid;
        PoiStruct poiStruct;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiAnchorInfoExtra poiAnchorInfoExtra;
        String bizId;
        PoiStruct poiStruct2;
        AnchorInfo anchorInfo;
        String extra;
        AnchorInfo anchorInfo2;
        Integer type;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        boolean z = true;
        if (((aweme != null && (((awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ3.getSystemOrigin() == 0) || ((awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ4.getSystemOrigin() == 1))) || ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getOriginalSystemOrigin() == 72)) && 1 != 0 && this != null) {
            C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
            c19810812WhLIZ.LIZ = str;
            c19810812WhLIZ.LIZIZ = str2;
            c19810812WhLIZ.LJIIIZ(str3);
            if (aweme != null) {
                awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ2 = null;
            }
            c19810812WhLIZ.LJFF(awemeRawAdLIZIZ2);
            JSONObject jSONObject = new JSONObject();
            if (aweme == null || (anchorInfo2 = aweme.getAnchorInfo()) == null || (type = anchorInfo2.getType()) == null || type.intValue() != 13010) {
                z = false;
            }
            String str5 = "";
            if (z) {
                if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null) {
                    try {
                        PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = (PoiTradeGoodsLifeComment) GsonUtil.fromJson(extra, PoiTradeGoodsLifeComment.class);
                        JSONObject jSONObject2 = new JSONObject();
                        String spuId = poiTradeGoodsLifeComment.getSpuId();
                        if (spuId == null) {
                            spuId = "";
                        }
                        jSONObject2.put("groupon_id", spuId);
                        String strLIZ = C167U.LIZ(aweme);
                        if (strLIZ != null) {
                            str5 = strLIZ;
                        }
                        jSONObject2.put("group_id", str5);
                        jSONObject2.put("author_id", aweme.getAuthorUid());
                        jSONObject.put("ad_extra_data", jSONObject2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ut.fee", "logDouPlusAd", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            } else {
                JSONObject jSONObject3 = new JSONObject();
                if (aweme == null || (poiStruct2 = aweme.getPoiStruct()) == null || (str4 = poiStruct2.poiId) == null) {
                    str4 = "";
                }
                jSONObject3.put("poi_id", str4);
                String strLIZ2 = C167U.LIZ(aweme);
                if (strLIZ2 == null) {
                    strLIZ2 = "";
                }
                jSONObject3.put("group_id", strLIZ2);
                if (aweme != null) {
                    authorUid = aweme.getAuthorUid();
                } else {
                    authorUid = null;
                }
                jSONObject3.put("author_id", authorUid);
                if (aweme != null && (poiStruct = aweme.getPoiStruct()) != null && (poiExtJsonStruct = poiStruct.poiJsonStruct) != null && (poiAnchorInfoExtra = poiExtJsonStruct.getPoiAnchorInfoExtra()) != null && (bizId = poiAnchorInfoExtra.getBizId()) != null) {
                    str5 = bizId;
                }
                jSONObject3.put("groupon_id", str5);
                jSONObject.put("ad_extra_data", jSONObject3);
            }
            c19810812WhLIZ.LJI(jSONObject);
            c19810812WhLIZ.LJIIJ(null);
        }
    }

    public final void LJ(Aweme aweme, String str, String str2, String str3) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Object objCreateFailure;
        String str4;
        String authorUid;
        PoiStruct poiAnchorStructV2;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiAnchorInfoExtra poiAnchorInfoExtra;
        String bizId;
        PoiStruct poiAnchorStructV22;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        String str5;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        boolean z = true;
        if (((aweme != null && (((awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ3.getSystemOrigin() == 0) || ((awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ4.getSystemOrigin() == 1))) || ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getOriginalSystemOrigin() == 72)) && 1 != 0 && this != null) {
            C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
            c19810812WhLIZ.LIZ = str;
            c19810812WhLIZ.LIZIZ = str2;
            c19810812WhLIZ.LJIIIZ(str3);
            if (aweme != null) {
                awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ2 = null;
            }
            c19810812WhLIZ.LJFF(awemeRawAdLIZIZ2);
            JSONObject jSONObject = new JSONObject();
            if (aweme == null || (commonAnchorStruct = aweme.commonAnchor) == null || (commonAnchorBasicInfoStruct2 = commonAnchorStruct.basicInfo) == null || commonAnchorBasicInfoStruct2.type != 13010) {
                z = false;
            }
            String str6 = "";
            if (z) {
                CommonAnchorStruct commonAnchorStruct2 = aweme.commonAnchor;
                if (commonAnchorStruct2 != null && (commonAnchorBasicInfoStruct = commonAnchorStruct2.basicInfo) != null && (str5 = commonAnchorBasicInfoStruct.extra) != null) {
                    try {
                        PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = (PoiTradeGoodsLifeComment) GsonUtil.fromJson(str5, PoiTradeGoodsLifeComment.class);
                        JSONObject jSONObject2 = new JSONObject();
                        String spuId = poiTradeGoodsLifeComment.getSpuId();
                        if (spuId == null) {
                            spuId = "";
                        }
                        jSONObject2.put("groupon_id", spuId);
                        String strLIZ = C167U.LIZ(aweme);
                        if (strLIZ != null) {
                            str6 = strLIZ;
                        }
                        jSONObject2.put("group_id", str6);
                        jSONObject2.put("author_id", aweme.getAuthorUid());
                        Result.m1866constructorimpl(jSONObject.put("ad_extra_data", jSONObject2));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ut.fee", "logDouPlusAdV2", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            } else {
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    if (aweme == null || (poiAnchorStructV22 = aweme.getPoiAnchorStructV2()) == null || (str4 = poiAnchorStructV22.poiId) == null) {
                        str4 = "";
                    }
                    jSONObject3.put("poi_id", str4);
                    String strLIZ2 = C167U.LIZ(aweme);
                    if (strLIZ2 == null) {
                        strLIZ2 = "";
                    }
                    jSONObject3.put("group_id", strLIZ2);
                    if (aweme == null) {
                        authorUid = null;
                    } else {
                        authorUid = aweme.getAuthorUid();
                    }
                    jSONObject3.put("author_id", authorUid);
                    if (aweme != null && (poiAnchorStructV2 = aweme.getPoiAnchorStructV2()) != null && (poiExtJsonStruct = poiAnchorStructV2.poiJsonStruct) != null && (poiAnchorInfoExtra = poiExtJsonStruct.getPoiAnchorInfoExtra()) != null && (bizId = poiAnchorInfoExtra.getBizId()) != null) {
                        str6 = bizId;
                    }
                    jSONObject3.put("groupon_id", str6);
                    objCreateFailure = jSONObject.put("ad_extra_data", jSONObject3);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.ut.fee", "logDouPlusAdV2", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            }
            c19810812WhLIZ.LJI(jSONObject);
            c19810812WhLIZ.LJIIJ(null);
        }
    }

    public static void LIZIZ(String str, String str2, String str3, String str4, String str5, String str6, Map map) {
        C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ(str, str2, str4, str5, str6, null);
        c19818112ZcLIZ.LIZLLL(str3, "refer");
        c19818112ZcLIZ.LIZ(map);
        c19818112ZcLIZ.LJIIIZ();
    }

    public static void LIZJ(String tag, String label, String refer, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(refer, "refer");
        if (C041T.LIZ(str)) {
            Intrinsics.checkNotNull(str);
            LIZIZ(tag, label, refer, str, str2, str3, LIZ(str4));
        }
    }
}
