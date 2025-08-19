package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0olY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1489930olY {
    public final Aweme LIZ;

    public final String LIZIZ() {
        SimplePoiInfoStruct simplePoiInfoStruct;
        String rankCode;
        Aweme aweme = this.LIZ;
        if (aweme != null && (simplePoiInfoStruct = aweme.getSimplePoiInfoStruct()) != null && (rankCode = simplePoiInfoStruct.getRankCode()) != null && C041T.LIZ(rankCode)) {
            return rankCode;
        }
        return "";
    }

    public final JSONObject LIZ() throws JSONException {
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        String str;
        Map<String, String> logExtra;
        PoiStruct poiAnchorStructV2;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        CommonAnchorStruct commonAnchorStruct2;
        Aweme aweme = this.LIZ;
        if (aweme != null && (commonAnchorStruct2 = aweme.commonAnchor) != null) {
            commonAnchorBasicInfoStruct = commonAnchorStruct2.basicInfo;
        } else {
            commonAnchorBasicInfoStruct = null;
        }
        if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct2 = commonAnchorStruct.basicInfo) != null) {
            str = commonAnchorBasicInfoStruct2.extra;
        } else {
            str = null;
        }
        try {
            if (commonAnchorBasicInfoStruct != null) {
                String str2 = commonAnchorBasicInfoStruct.tracerInfo;
                String str3 = "{}";
                if (str2 == null) {
                    str2 = "{}";
                }
                JSONObject jSONObject = new JSONObject(str2);
                int i = commonAnchorBasicInfoStruct.type;
                if (i != AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE() && i != AnchorBusinessType.POI_CITY.getTYPE()) {
                    if (i == AnchorBusinessType.POI.getTYPE()) {
                        Aweme aweme2 = this.LIZ;
                        if (aweme2 != null && (poiAnchorStructV2 = aweme2.getPoiAnchorStructV2()) != null && (poiExtJsonStruct = poiAnchorStructV2.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null) {
                            logExtra = poiItemAnchorInfo.getLogExtra();
                        } else {
                            logExtra = null;
                        }
                        if (logExtra != null) {
                            for (Map.Entry<String, String> entry : logExtra.entrySet()) {
                                jSONObject.put(entry.getKey(), entry.getValue());
                            }
                            return jSONObject;
                        }
                        return jSONObject;
                    }
                    return jSONObject;
                }
                String logExtra2 = ((PoiTradeGoodsLifeComment) GsonUtil.fromJson(str, PoiTradeGoodsLifeComment.class)).getLogExtra();
                if (logExtra2 != null) {
                    str3 = logExtra2;
                }
                ExtKt.merge(jSONObject, new JSONObject(str3), true);
                return jSONObject;
            }
            return new JSONObject();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.mob.anc26", "gancexmpar", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("AnchorEventContext", O.C("context must filled with correct params, but ", str, " and share:", null, " can't be parsed"), e);
            EnsureManager.ensureNotReachHere(e, "fill event anchor log extras failed");
            return new JSONObject();
        }
    }

    public C1489930olY(Aweme aweme) {
        this.LIZ = aweme;
    }
}
