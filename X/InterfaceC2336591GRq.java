package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.1GRq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2336591GRq extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "page_source", required = true)
    String getPageSource();

    @XBridgeParamField(isGetter = true, keyPath = "page_type", required = true)
    Number getPageType();

    @XBridgeParamField(isGetter = true, keyPath = "params", nestedClassType = InterfaceC2336631GRu.class, required = false)
    InterfaceC2336631GRu getParams();
}
