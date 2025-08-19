package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0dd7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1061860dd7 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "channelID", required = false)
    Number getChannelID();

    @XBridgeParamField(isGetter = true, keyPath = "channelObjID", required = false)
    String getChannelObjID();

    @XBridgeParamField(isGetter = true, keyPath = "needForcedShowKeyboardToReply", required = false)
    Boolean getNeedForcedShowKeyboardToReply();
}
