package X;

import com.bytedance.ies.xbridge.annotation.XBridgeIntEnum;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0fdY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1139010fdY extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "enter_from", required = false)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "next_loop_duration", required = false)
    Number getNextLoopDuration();

    @XBridgeParamField(isGetter = true, keyPath = "pendant", required = false)
    Map<String, Object> getPendant();

    @XBridgeIntEnum(option = {0, 1, 2})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "pendant_type", required = true)
    Number getPendantType();

    @XBridgeParamField(isGetter = true, keyPath = "is_bottom_home_tab", required = false)
    Boolean isBottomHomeTab();
}
