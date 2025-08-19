package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0LFd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC544020LFd extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "anchorBusinessType", required = false)
    Number getAnchorBusinessType();

    @XBridgeParamField(isGetter = true, keyPath = "anchorContent", required = false)
    String getAnchorContent();

    @XBridgeParamField(isGetter = true, keyPath = "anchorIcon", nestedClassType = C0LFY.class, required = false)
    C0LFY getAnchorIcon();

    @XBridgeParamField(isGetter = true, keyPath = "anchorTitle", required = false)
    String getAnchorTitle();
}
