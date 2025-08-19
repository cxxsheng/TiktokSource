package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0gwE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1189030gwE extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "has_more", required = true)
    Number getHasMore();

    @XBridgeParamField(isGetter = true, keyPath = "next_page", required = true)
    Map<String, Object> getNextPage();

    @XBridgeParamField(isGetter = true, keyPath = "struct_identifier", required = true)
    String getStructIdentifier();

    @XBridgeParamField(isGetter = true, keyPath = "tabType", required = true)
    String getTabType();
}
