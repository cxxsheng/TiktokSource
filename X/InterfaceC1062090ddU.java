package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0ddU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1062090ddU extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "businessParams", required = false)
    Map<String, Object> getBusinessParams();

    @XBridgeParamField(isGetter = true, keyPath = "commentGroupData", nestedClassType = InterfaceC1062130ddY.class, required = true)
    InterfaceC1062130ddY getCommentGroupData();

    @XBridgeParamField(isGetter = true, keyPath = "configItem", nestedClassType = InterfaceC1062140ddZ.class, required = false)
    InterfaceC1062140ddZ getConfigItem();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "generalCommentScene", required = true)
    @XBridgeIntEnum(option = {0, 1})
    Number getGeneralCommentScene();

    @XBridgeParamField(isGetter = true, keyPath = "insertCommentIDs", primitiveClassType = String.class, required = false)
    List<String> getInsertCommentIDs();

    @XBridgeParamField(isGetter = true, keyPath = "serviceID", required = true)
    Number getServiceID();

    @XBridgeParamField(isGetter = true, keyPath = "trackParams", nestedClassType = InterfaceC1062170ddc.class, required = true)
    InterfaceC1062170ddc getTrackParams();
}
