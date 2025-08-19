package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.common.api.RoomInfo;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.model.ECMActionConditionData;
import com.bytedance.android.ec.sdk.ECSdk;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OWb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C624860OWb {
    public static final /* synthetic */ int LIZ = 0;

    public static ECMActionConditionData.RuleData LIZ(String action) {
        List<ECMActionConditionData.RuleData> ruleDataList;
        String action2;
        Intrinsics.checkNotNullParameter(action, "action");
        ECMActionConditionData ec_marketing_action_config = ECSettingKeys.getEC_MARKETING_ACTION_CONFIG();
        if (ec_marketing_action_config == null || (ruleDataList = ec_marketing_action_config.getRuleDataList()) == null) {
            return null;
        }
        ECMActionConditionData.RuleData ruleData = null;
        for (ECMActionConditionData.RuleData ruleData2 : ruleDataList) {
            if (ruleData2 != null) {
                action2 = ruleData2.getAction();
            } else {
                action2 = null;
            }
            if (TextUtils.equals(action2, action)) {
                ruleData = ruleData2;
            }
        }
        return ruleData;
    }

    public static String LIZIZ(String scene) throws JSONException {
        String roomId;
        RoomInfo roomInfo;
        RoomInfo roomInfo2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        boolean zEquals = TextUtils.equals("live", scene);
        String anchorId = null;
        if (!zEquals) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        ECSdk eCSdk = ECSdk.INSTANCE;
        ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) eCSdk.getService(ILiveCommerceService.class);
        if (iLiveCommerceService != null && (roomInfo2 = iLiveCommerceService.getRoomInfo()) != null) {
            roomId = roomInfo2.getRoomId();
        } else {
            roomId = null;
        }
        jSONObject.putOpt("room_id", roomId);
        ILiveCommerceService iLiveCommerceService2 = (ILiveCommerceService) eCSdk.getService(ILiveCommerceService.class);
        if (iLiveCommerceService2 != null && (roomInfo = iLiveCommerceService2.getRoomInfo()) != null) {
            anchorId = roomInfo.getAnchorId();
        }
        jSONObject.putOpt("kol_uid", anchorId);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }
}
