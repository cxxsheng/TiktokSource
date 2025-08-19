package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0xpj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1838480xpj extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "cursor", required = true)
    Number getCursor();

    @XBridgeParamField(isGetter = true, keyPath = "extraParameters", required = true)
    Object getExtraParameters();

    @XBridgeParamField(isGetter = true, keyPath = "keyword", required = true)
    String getKeyword();

    @XBridgeParamField(isGetter = true, keyPath = "pageCount", required = true)
    Number getPageCount();

    @XBridgeParamField(isGetter = true, keyPath = "searchID", required = true)
    String getSearchID();
}
