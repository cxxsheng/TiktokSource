package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.12Ed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19763612Ed extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "id", required = true)
    String getId();

    @XBridgeParamField(isGetter = false, keyPath = "id", required = true)
    void setId(String str);
}
