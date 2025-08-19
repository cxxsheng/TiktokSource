package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0fmW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1144570fmW extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "isFromMultipleContent", required = true)
    Boolean isFromMultipleContent();

    @XBridgeParamField(isGetter = false, keyPath = "isFromMultipleContent", required = true)
    void setFromMultipleContent(Boolean bool);
}
