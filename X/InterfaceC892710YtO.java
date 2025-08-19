package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0YtO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC892710YtO extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "offset", required = true)
    Number getOffset();

    @XBridgeParamField(isGetter = false, keyPath = "offset", required = true)
    void setOffset(Number number);
}
