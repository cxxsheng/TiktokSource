package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0cOd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1014440cOd extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "fmp", required = false)
    Number getFmp();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = false)
    Number getType();

    @XBridgeParamField(isGetter = false, keyPath = "fmp", required = false)
    void setFmp(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "type", required = false)
    void setType(Number number);
}
