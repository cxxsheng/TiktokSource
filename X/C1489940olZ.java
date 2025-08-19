package X;

import O.O;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0olZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1489940olZ {
    public final Aweme LIZ;
    public final Bundle LIZIZ;

    public final String LIZIZ() {
        String string;
        SimplePoiInfoStruct simplePoiInfoStruct;
        String rankCode;
        Aweme aweme = this.LIZ;
        if (aweme != null && (simplePoiInfoStruct = aweme.getSimplePoiInfoStruct()) != null && (rankCode = simplePoiInfoStruct.getRankCode()) != null && C041T.LIZ(rankCode)) {
            return rankCode;
        }
        Bundle bundle = this.LIZIZ;
        if (bundle == null || (string = bundle.getString("rank_code")) == null) {
            return "";
        }
        return string;
    }

    public final JSONObject LIZ() throws JSONException {
        AnchorInfo anchorInfo;
        String string;
        String extra;
        PoiStruct poiStruct;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        AnchorInfo anchorInfo2;
        Aweme aweme = this.LIZ;
        Map<String, String> logExtra = null;
        if (aweme != null) {
            anchorInfo = aweme.getAnchorInfo();
        } else {
            anchorInfo = null;
        }
        Bundle bundle = this.LIZIZ;
        String str = "{}";
        if (bundle != null) {
            string = bundle.getString("poi_anchor_log_extra", "{}");
        } else {
            string = null;
        }
        Aweme aweme2 = this.LIZ;
        if (aweme2 != null && (anchorInfo2 = aweme2.getAnchorInfo()) != null) {
            extra = anchorInfo2.getExtra();
        } else {
            extra = null;
        }
        try {
            if (string != null) {
                return new JSONObject(string);
            }
            if (anchorInfo != null) {
                String logExtra2 = anchorInfo.getLogExtra();
                if (logExtra2 == null) {
                    logExtra2 = "{}";
                }
                JSONObject jSONObject = new JSONObject(logExtra2);
                Integer type = anchorInfo.getType();
                int type2 = AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE();
                if (type == null || type.intValue() != type2) {
                    int type3 = AnchorBusinessType.POI_CITY.getTYPE();
                    if (type == null || type.intValue() != type3) {
                        int type4 = AnchorBusinessType.POI.getTYPE();
                        if (type != null && type.intValue() == type4) {
                            Aweme aweme3 = this.LIZ;
                            if (aweme3 != null && (poiStruct = aweme3.getPoiStruct()) != null && (poiExtJsonStruct = poiStruct.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null) {
                                logExtra = poiItemAnchorInfo.getLogExtra();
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
                }
                String logExtra3 = ((PoiTradeGoodsLifeComment) GsonUtil.fromJson(extra, PoiTradeGoodsLifeComment.class)).getLogExtra();
                if (logExtra3 != null) {
                    str = logExtra3;
                }
                ExtKt.merge(jSONObject, new JSONObject(str), true);
                return jSONObject;
            }
            return new JSONObject();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.mob.anc27", "gancexmpar", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("AnchorEventContext", O.C("context must filled with correct params, but ", extra, " and share:", string, " can't be parsed"), e);
            EnsureManager.ensureNotReachHere(e, "fill event anchor log extras failed");
            return new JSONObject();
        }
    }

    public C1489940olZ(Aweme aweme) {
        this.LIZ = aweme;
    }

    public C1489940olZ(Bundle bundle) {
        this.LIZIZ = bundle;
    }
}
