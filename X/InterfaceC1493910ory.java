package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0ory, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1493910ory extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "actionList", nestedClassType = InterfaceC1493880orv.class, required = true)
    List<InterfaceC1493880orv> getActionList();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "actionType", required = true)
    @XBridgeStringEnum(option = {"closed"})
    String getActionType();
}
