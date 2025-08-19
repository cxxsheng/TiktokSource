package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KMw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC520550KMw extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "hasDraft", required = true)
    boolean getHasDraft();

    @XBridgeParamField(isGetter = true, keyPath = "needEXIF", required = false)
    Boolean getNeedEXIF();

    @XBridgeParamField(isGetter = true, keyPath = "supportRecoverDraft", required = true)
    boolean getSupportRecoverDraft();

    @XBridgeParamField(isGetter = true, keyPath = "toCommentId", required = true)
    String getToCommentId();

    @XBridgeParamField(isGetter = true, keyPath = "useOpenCreation", required = false)
    Boolean getUseOpenCreation();
}
