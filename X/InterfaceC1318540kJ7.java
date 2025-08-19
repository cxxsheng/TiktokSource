package X;

import com.bytedance.ies.xbridge.annotation.XBridgeIntEnum;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0kJ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1318540kJ7 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "functionSwitch", required = true)
    Number getFunctionSwitch();

    @XBridgeParamField(isGetter = true, keyPath = "remind", required = true)
    Number getRemind();

    @XBridgeIntEnum(option = {1, 0})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "sceneType", required = true)
    Number getSceneType();
}
