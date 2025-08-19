package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.DefaultType;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeDefaultValue;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0xeQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1831470xeQ extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "activity_type", required = true)
    String getActivityType();

    @XBridgeParamField(isGetter = true, keyPath = "button_text", required = false)
    String getButtonText();

    @XBridgeParamField(isGetter = true, keyPath = "enter_from", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "enter_method", required = true)
    String getEnterMethod();

    @XBridgeParamField(isGetter = true, keyPath = "message_content", required = true)
    String getMessageContent();

    @XBridgeParamField(isGetter = true, keyPath = PushMessageHelper.MESSAGE_TYPE, required = true)
    Number getMessageType();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(boolValue = true, type = DefaultType.BOOL), isGetter = true, keyPath = "need_with_text", required = false)
    boolean getNeedWithText();

    @XBridgeParamField(isGetter = true, keyPath = "open_schema", required = false)
    String getOpenSchema();

    @XBridgeParamField(isGetter = true, keyPath = "track_ext", required = false)
    Map<String, Object> getTrackExt();
}
