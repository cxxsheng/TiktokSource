package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.18GG, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18GG extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "activity_enter_from", required = true)
    String getActivityEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "activity_enter_method", required = true)
    String getActivityEnterMethod();

    @XBridgeParamField(isGetter = true, keyPath = "cid", required = true)
    String getCid();

    @XBridgeParamField(isGetter = true, keyPath = "from_page", required = true)
    String getFromPage();

    @XBridgeParamField(isGetter = true, keyPath = "only_send_message", required = true)
    boolean getOnlySendMessage();

    @XBridgeParamField(isGetter = true, keyPath = "sec_answer_user_id", required = true)
    String getSecAnswerUserId();

    @XBridgeParamField(isGetter = true, keyPath = "sec_exercise_id", required = true)
    String getSecExerciseId();

    @XBridgeParamField(isGetter = true, keyPath = "sec_exercise_user_id", required = true)
    String getSecExerciseUserId();

    @XBridgeParamField(isGetter = true, keyPath = "share_config", required = true)
    String getShareConfig();
}
