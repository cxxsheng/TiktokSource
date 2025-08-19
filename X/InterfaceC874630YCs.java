package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0YCs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC874630YCs extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "aweme", required = false)
    Map<String, Object> getAweme();

    @XBridgeParamField(isGetter = true, keyPath = "event_type", required = false)
    String getEvent_type();

    @XBridgeParamField(isGetter = true, keyPath = "log", nestedClassType = InterfaceC874570YCm.class, required = false)
    InterfaceC874570YCm getLog();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "panelStatus", required = false)
    @XBridgeStringEnum(option = {"closed", "opened"})
    String getPanelStatus();

    @XBridgeParamField(isGetter = true, keyPath = "search_id", required = false)
    String getSearch_id();

    @XBridgeParamField(isGetter = true, keyPath = "showStyle", required = false)
    Number getShowStyle();
}
