package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0dco, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1061670dco extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "bizPublish", required = false)
    Boolean getBizPublish();

    @XBridgeParamField(isGetter = true, keyPath = "businessParams", required = false)
    Map<String, Object> getBusinessParams();

    @XBridgeParamField(isGetter = true, keyPath = "commentGroupData", nestedClassType = InterfaceC1061740dcv.class, required = true)
    InterfaceC1061740dcv getCommentGroupData();

    @XBridgeParamField(isGetter = true, keyPath = "defaultCommentModel", required = false)
    Map<String, Object> getDefaultCommentModel();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "generalCommentScene", required = true)
    @XBridgeIntEnum(option = {0, 1})
    Number getGeneralCommentScene();

    @XBridgeParamField(isGetter = true, keyPath = "inputConfig", nestedClassType = InterfaceC1061750dcw.class, required = false)
    InterfaceC1061750dcw getInputConfig();

    @XBridgeParamField(isGetter = true, keyPath = "replyComment", required = false)
    Map<String, Object> getReplyComment();

    @XBridgeParamField(isGetter = true, keyPath = "serviceID", required = true)
    Number getServiceID();

    @XBridgeParamField(isGetter = true, keyPath = "trackParams", nestedClassType = InterfaceC1061810dd2.class, required = true)
    InterfaceC1061810dd2 getTrackParams();
}
