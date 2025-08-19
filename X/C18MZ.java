package X;

import com.bytedance.ies.xbridge.annotation.XBridgeIntEnum;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.18MZ, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18MZ extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "ad_count", required = true)
    Number getAdCount();

    @XBridgeParamField(isGetter = true, keyPath = "ad_from", required = true)
    String getAdFrom();

    @XBridgeParamField(isGetter = true, keyPath = "creator_id", required = true)
    String getCreatorId();

    @XBridgeParamField(isGetter = true, keyPath = "enter_from", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_EXTRA, required = false)
    Map<String, Object> getExtra();

    @XBridgeParamField(isGetter = true, keyPath = "need_reward", required = false)
    Boolean getNeedReward();

    @XBridgeParamField(isGetter = true, keyPath = "reward_amount", required = false)
    Number getRewardAmount();

    @XBridgeParamField(isGetter = true, keyPath = "reward_amount_list", primitiveClassType = Number.class, required = false)
    List<Number> getRewardAmountList();

    @XBridgeIntEnum(option = {1, 2, 3, 4})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "reward_type", required = true)
    Number getRewardType();

    @XBridgeParamField(isGetter = true, keyPath = Scene.SCENE_SERVICE, required = false)
    String getScene();

    @XBridgeParamField(isGetter = true, keyPath = "task_key", required = false)
    String getTaskKey();
}
