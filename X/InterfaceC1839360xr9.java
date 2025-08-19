package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.DefaultType;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeDefaultValue;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0xr9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1839360xr9 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "bizExtension", required = true)
    Map<String, Object> getBizExtension();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(stringValue = "0", type = DefaultType.STRING), isGetter = true, keyPath = "createSource", required = false)
    String getCreateSource();

    @XBridgeParamField(isGetter = true, keyPath = "groupChatPanelType", required = true)
    String getGroupChatPanelType();

    @XBridgeParamField(isGetter = true, keyPath = "trackDict", required = true)
    Map<String, Object> getTrackDict();
}
