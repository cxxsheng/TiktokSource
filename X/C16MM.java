package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.16MM, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16MM extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "click_event_name", required = false)
    String getClickEventName();

    @XBridgeParamField(isGetter = true, keyPath = "click_event_params", required = false)
    Object getClickEventParams();

    @XBridgeParamField(isGetter = true, keyPath = "enter_from_merge", required = false)
    String getEnterFromMerge();

    @XBridgeParamField(isGetter = true, keyPath = "enter_method", required = false)
    String getEnterMethod();

    @XBridgeParamField(isGetter = true, keyPath = "extra_params", required = false)
    Object getExtraParams();

    @XBridgeParamField(isGetter = true, keyPath = "room_id", required = false)
    String getRoomId();

    @XBridgeParamField(isGetter = true, keyPath = "schema", required = false)
    String getSchema();

    @XBridgeParamField(isGetter = true, keyPath = "is_mute", required = false)
    Boolean isMute();
}
