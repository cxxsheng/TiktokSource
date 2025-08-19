package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0dcn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1061660dcn extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "businessParams", required = false)
    Map<String, Object> getBusinessParams();

    @XBridgeParamField(isGetter = true, keyPath = "commentGroupData", nestedClassType = InterfaceC1061770dcy.class, required = true)
    InterfaceC1061770dcy getCommentGroupData();

    @XBridgeParamField(isGetter = true, keyPath = "commentModel", required = true)
    Map<String, Object> getCommentModel();

    @XBridgeParamField(isGetter = true, keyPath = "configItem", primitiveClassType = String.class, required = false)
    List<String> getConfigItem();

    @XBridgeParamField(isGetter = true, keyPath = "customItem", required = false)
    String getCustomItem();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "generalCommentScene", required = true)
    @XBridgeIntEnum(option = {0, 1})
    Number getGeneralCommentScene();

    @XBridgeParamField(isGetter = true, keyPath = "serviceID", required = true)
    Number getServiceID();

    @XBridgeParamField(isGetter = true, keyPath = "trackParams", nestedClassType = InterfaceC1061820dd3.class, required = true)
    InterfaceC1061820dd3 getTrackParams();
}
