package X;

import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.livereplay.model.ECScrollProductCardData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OGp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C620840OGp {
    public static final C620830OGo LIZ(ECScrollProductCardData eCScrollProductCardData, String replayId, long j) throws JSONException {
        Intrinsics.checkNotNullParameter(eCScrollProductCardData, "<this>");
        Intrinsics.checkNotNullParameter(replayId, "replayId");
        ECUIPromotion eCUIPromotionLJFF = C0OP7.LJFF(eCScrollProductCardData.getPromotion(), C625110OXa.LIZ(), j, Boolean.FALSE, 0L);
        JSONObject extraTransmissibleLogParams = eCUIPromotionLJFF.getExtraTransmissibleLogParams();
        if (extraTransmissibleLogParams == null) {
            extraTransmissibleLogParams = new JSONObject();
        }
        extraTransmissibleLogParams.put("episode_id", replayId);
        extraTransmissibleLogParams.put("ecom_entrance_form", "replay_live_card");
        eCUIPromotionLJFF.setExtraTransmissibleLogParams(extraTransmissibleLogParams);
        Map<String, String> eventParams = eCUIPromotionLJFF.getEventParams();
        if (eventParams == null) {
            eventParams = new LinkedHashMap<>();
        }
        eventParams.put("episode_id", replayId);
        eventParams.put("ecom_entrance_form", "replay_live_card");
        eCUIPromotionLJFF.setEventParams(eventParams);
        eCUIPromotionLJFF.setExplainType(1);
        eCUIPromotionLJFF.getClientData().LIZIZ = true;
        return new C620830OGo(eCUIPromotionLJFF, eCScrollProductCardData.getExplainStartTime(), eCScrollProductCardData.getExplainEndTime(), eCScrollProductCardData.isGenera());
    }
}
