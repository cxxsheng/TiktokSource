package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KLd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC520100KLd extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "action", required = true)
    String getAction();

    @XBridgeParamField(isGetter = true, keyPath = "toCommentId", required = true)
    String getToCommentId();

    @XBridgeParamField(isGetter = true, keyPath = "useOpenCreation", required = false)
    Boolean getUseOpenCreation();

    @XBridgeParamField(isGetter = true, keyPath = "isSubmit", required = true)
    boolean isSubmit();
}
