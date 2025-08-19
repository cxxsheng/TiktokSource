package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0dcm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1061650dcm extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "businessParams", nestedClassType = InterfaceC1061860dd7.class, required = false)
    InterfaceC1061860dd7 getBusinessParams();

    @XBridgeParamField(isGetter = true, keyPath = "commentGroupData", nestedClassType = InterfaceC1061730dcu.class, required = true)
    InterfaceC1061730dcu getCommentGroupData();

    @XBridgeParamField(isGetter = true, keyPath = "commentModel", required = true)
    Map<String, Object> getCommentModel();

    @XBridgeParamField(isGetter = true, keyPath = "configItem", nestedClassType = InterfaceC1061720dct.class, required = false)
    InterfaceC1061720dct getConfigItem();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "generalCommentScene", required = true)
    @XBridgeIntEnum(option = {0, 1})
    Number getGeneralCommentScene();

    @XBridgeParamField(isGetter = true, keyPath = "insertCommentIDs", primitiveClassType = String.class, required = false)
    List<String> getInsertCommentIDs();

    @XBridgeParamField(isGetter = true, keyPath = "serviceID", required = true)
    Number getServiceID();

    @XBridgeParamField(isGetter = true, keyPath = "trackParams", nestedClassType = InterfaceC1061640dcl.class, required = true)
    InterfaceC1061640dcl getTrackParams();
}
