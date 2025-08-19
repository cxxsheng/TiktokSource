package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KLx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC520300KLx extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "fromIndex", required = true)
    Number getFromIndex();

    @XBridgeParamField(isGetter = true, keyPath = "toCommentId", required = false)
    String getToCommentId();

    @XBridgeParamField(isGetter = true, keyPath = "toIndex", required = true)
    Number getToIndex();

    @XBridgeParamField(isGetter = true, keyPath = "useOpenCreation", required = false)
    Boolean getUseOpenCreation();
}
