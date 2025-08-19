package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.18HQ, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18HQ extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "entry_create_uid", required = true)
    String getEntryCreateUid();

    @XBridgeParamField(isGetter = true, keyPath = "entry_id", required = true)
    String getEntryId();

    @XBridgeParamField(isGetter = true, keyPath = "entry_text", required = true)
    String getEntryText();

    @XBridgeParamField(isGetter = false, keyPath = "entry_create_uid", required = true)
    void setEntryCreateUid(String str);

    @XBridgeParamField(isGetter = false, keyPath = "entry_id", required = true)
    void setEntryId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "entry_text", required = true)
    void setEntryText(String str);
}
