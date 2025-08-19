package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0oxP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1497280oxP extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "hasFaceToFaceEntry", required = false)
    Number getHasFaceToFaceEntry();

    @XBridgeParamField(isGetter = true, keyPath = "showGroupChat", required = false)
    Number getShowGroupChat();

    @XBridgeParamField(isGetter = false, keyPath = "hasFaceToFaceEntry", required = false)
    void setHasFaceToFaceEntry(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "showGroupChat", required = false)
    void setShowGroupChat(Number number);
}
