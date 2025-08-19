package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0Yv5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC893760Yv5 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "card_bottom_offset", required = true)
    Number getCardBottomOffset();

    @XBridgeParamField(isGetter = true, keyPath = "card_top_offset", required = true)
    Number getCardTopOffset();

    @XBridgeParamField(isGetter = true, keyPath = "container_height", required = true)
    Number getContainerHeight();

    @XBridgeParamField(isGetter = false, keyPath = "card_bottom_offset", required = true)
    void setCardBottomOffset(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "card_top_offset", required = true)
    void setCardTopOffset(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "container_height", required = true)
    void setContainerHeight(Number number);
}
