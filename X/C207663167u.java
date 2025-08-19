package X;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorInfoExtra;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.167u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207663167u {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(String str) throws JSONException {
        boolean z;
        JSONObject jSONObject;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return str;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.uti.poi5", "apunuordpar", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        if (jSONObject.has("unused_order_ids")) {
            jSONObject.put("has_unused_order_label", ProfileManager.VERSION);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        return str;
    }

    public static String LJI(FragmentActivity fragmentActivity, FeedParam feedParam) {
        HashMap<String, String> map;
        String str;
        Intent intent;
        Bundle extras;
        String string;
        if (fragmentActivity != null && (intent = fragmentActivity.getIntent()) != null && (extras = intent.getExtras()) != null && (string = extras.getString("previous_enter_from")) != null) {
            return string;
        }
        if (feedParam != null && (map = feedParam.logExtra) != null && (str = map.get("previous_enter_from")) != null) {
            return str;
        }
        return null;
    }

    public static String LJII(FragmentActivity fragmentActivity, FeedParam feedParam) {
        HashMap<String, String> map;
        String str;
        Intent intent;
        Bundle extras;
        String string;
        if (fragmentActivity != null && (intent = fragmentActivity.getIntent()) != null && (extras = intent.getExtras()) != null && (string = extras.getString("previous_enter_method")) != null) {
            return string;
        }
        if (feedParam != null && (map = feedParam.logExtra) != null && (str = map.get("previous_enter_method")) != null) {
            return str;
        }
        return null;
    }

    public static void LJIIIIZZ(String jsonStr, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jsonObject.put(next, jSONObject.get(next));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.uti.poi5", "mertjobj", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void LIZJ(Aweme aweme, PoiBundle poiBundle) throws JSONException {
        String str;
        String creativeIdStr;
        String logExtra;
        String bizId;
        JSONObject jSONObject;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiAnchorInfoExtra poiAnchorInfoExtra;
        PoiExtJsonStruct poiExtJsonStruct2;
        PoiAnchorInfoExtra poiAnchorInfoExtra2;
        String string;
        String string2;
        Pair[] pairArr = new Pair[5];
        if (CommonAdDataBaseUtils.LJJJJL(aweme)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[0] = TuplesKt.to("ad_entrance", str);
        pairArr[1] = TuplesKt.to("entrance_enter_method", "video_anchor");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        String str2 = "";
        if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        pairArr[2] = TuplesKt.to("creative_id", creativeIdStr);
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 == null || (logExtra = awemeRawAdLIZIZ2.getLogExtra()) == null) {
            logExtra = "";
        }
        pairArr[3] = TuplesKt.to("log_extra", logExtra);
        pairArr[4] = TuplesKt.to("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(aweme));
        HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        poiBundle.adParams = mapHashMapOf;
        if (mapHashMapOf == null) {
            poiBundle.adParams = new HashMap<>();
        }
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 != null) {
            HashMap<String, String> adParams = poiBundle.adParams;
            Intrinsics.checkNotNullExpressionValue(adParams, "adParams");
            Long groupId = awemeRawAdLIZIZ3.getGroupId();
            if (groupId == null || (string = groupId.toString()) == null) {
                string = "";
            }
            adParams.put("group_id", string);
            HashMap<String, String> adParams2 = poiBundle.adParams;
            Intrinsics.checkNotNullExpressionValue(adParams2, "adParams");
            Long adId = awemeRawAdLIZIZ3.getAdId();
            if (adId == null || (string2 = adId.toString()) == null) {
                string2 = "";
            }
            adParams2.put("ad_id", string2);
            HashMap<String, String> adParams3 = poiBundle.adParams;
            Intrinsics.checkNotNullExpressionValue(adParams3, "adParams");
            adParams3.put("system_origin", String.valueOf(awemeRawAdLIZIZ3.getSystemOrigin()));
        }
        PoiStruct poiStruct = aweme.getPoiStruct();
        String str3 = null;
        if (poiStruct != null && (poiExtJsonStruct2 = poiStruct.poiJsonStruct) != null && (poiAnchorInfoExtra2 = poiExtJsonStruct2.getPoiAnchorInfoExtra()) != null) {
            bizId = poiAnchorInfoExtra2.getBizId();
        } else {
            bizId = null;
        }
        if (StringExtKt.isNotNullOrEmpty(bizId)) {
            PoiStruct poiStruct2 = aweme.getPoiStruct();
            if (poiStruct2 != null && (poiExtJsonStruct = poiStruct2.poiJsonStruct) != null && (poiAnchorInfoExtra = poiExtJsonStruct.getPoiAnchorInfoExtra()) != null) {
                HashMap<String, String> adParams4 = poiBundle.adParams;
                Intrinsics.checkNotNullExpressionValue(adParams4, "adParams");
                adParams4.put("groupon_id", poiAnchorInfoExtra.getBizId());
                HashMap<String, String> adParams5 = poiBundle.adParams;
                Intrinsics.checkNotNullExpressionValue(adParams5, "adParams");
                adParams5.put("poi_id", poiAnchorInfoExtra.getPoiId());
            }
        } else {
            HashMap<String, String> adParams6 = poiBundle.adParams;
            Intrinsics.checkNotNullExpressionValue(adParams6, "adParams");
            adParams6.put("groupon_id", poiBundle.grouponProductId);
            HashMap<String, String> adParams7 = poiBundle.adParams;
            Intrinsics.checkNotNullExpressionValue(adParams7, "adParams");
            adParams7.put("poi_id", poiBundle.poiId);
            HashMap<String, String> adParams8 = poiBundle.adParams;
            Intrinsics.checkNotNullExpressionValue(adParams8, "adParams");
            adParams8.put("author_id", poiBundle.authorId);
        }
        try {
            jSONObject = new JSONObject("{}");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.uti.poi5", "res5scadp", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt("poi_id", poiBundle.poiId);
        jSONObject2.putOpt("groupon_id", poiBundle.grouponProductId);
        String str4 = poiBundle.authorId;
        if (str4 == null) {
            str4 = "";
        }
        jSONObject2.putOpt("author_id", str4);
        String str5 = poiBundle.awemeid;
        if (str5 != null) {
            str2 = str5;
        }
        jSONObject2.putOpt("group_id", str2);
        HashMap<String, String> map = poiBundle.adParams;
        if (map != null) {
            str3 = map.get("ad_id");
        }
        jSONObject2.putOpt("ad_id", str3);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            if (StringExtKt.isNotNullOrEmpty(next) && StringExtKt.isNotNullOrEmpty(strOptString)) {
                jSONObject2.put(next, strOptString);
            }
        }
        poiBundle.adExtraData = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
    }

    public static String LIZ(int i, int i2, String str) throws JSONException {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return str;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put("life_label_type", i);
            jSONObject.put("life_subtype", i2);
            str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            return str;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.uti.poi5", "apliftagpar", "org/json/JSONException", ProfileManager.VERSION);
            ALog.e("PoiDetailUtil", "appendLifeTagParam error", e);
            return str;
        }
    }

    public static String LJFF(FragmentActivity fragmentActivity, Aweme aweme, String str) {
        String string;
        Intent intent;
        Bundle extras;
        if (fragmentActivity != null && (intent = fragmentActivity.getIntent()) != null && (extras = intent.getExtras()) != null) {
            string = extras.getString("life_track_params");
        } else {
            string = null;
        }
        C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
        boolean zLLIIIJ = c2401111IsM.LLIIIJ(aweme, str);
        if ((string == null || string.length() == 0) && !zLLIIIJ) {
            return c2401111IsM.LJIJJLI().injectLifeExtraInfo();
        }
        return string;
    }

    public static String LIZLLL(Aweme aweme, VideoItemParams videoItemParams, String str) throws JSONException {
        JSONObject jSONObject;
        String tabName;
        Object objCreateFailure;
        JSONObject jSONObjectLIZ;
        FeedParam feedParamLJJ;
        String str2;
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject = new JSONObject(str);
            } else {
                jSONObject = new JSONObject();
            }
            if (aweme != null && (str2 = aweme.respFrom) != null) {
                jSONObject.put("resp_from", str2);
            }
            String lifeVideoFavoriteInfo = null;
            if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
                tabName = feedParamLJJ.getTabName();
            } else {
                tabName = null;
            }
            if (Intrinsics.areEqual(tabName, "like")) {
                if (aweme != null) {
                    lifeVideoFavoriteInfo = aweme.getLifeVideoFavoriteInfo();
                }
            } else if (Intrinsics.areEqual(tabName, "collection")) {
                if (aweme != null) {
                    lifeVideoFavoriteInfo = aweme.getLifeVideoCollectInfo();
                }
            } else if (aweme != null) {
                lifeVideoFavoriteInfo = aweme.getLifeVideoFavoriteInfo();
            }
            if (lifeVideoFavoriteInfo != null && (jSONObjectLIZ = C1014680cP1.LIZ(lifeVideoFavoriteInfo)) != null) {
                Iterator<String> itKeys = jSONObjectLIZ.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectLIZ.get(next));
                }
            }
            Map<String, String> mapLJJIJ = C2401111IsM.LIZIZ.LJJIJ("general_search");
            if (mapLJJIJ != null) {
                try {
                    for (Map.Entry<String, String> entry : mapLJJIJ.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.uti.poi5", "bulifexi", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.uti.poi5", "bulifexi", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x076e  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x05fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.poi.model.PoiBundle LJ(com.ss.android.ugc.aweme.feed.model.Aweme r24, androidx.fragment.app.FragmentActivity r25, com.ss.android.ugc.aweme.poi.model.PoiStruct r26, java.lang.String r27, com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo r28, com.ss.android.ugc.aweme.feed.param.FeedParam r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1915
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C207663167u.LJ(com.ss.android.ugc.aweme.feed.model.Aweme, androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.poi.model.PoiStruct, java.lang.String, com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo, com.ss.android.ugc.aweme.feed.param.FeedParam):com.ss.android.ugc.aweme.poi.model.PoiBundle");
    }
}
