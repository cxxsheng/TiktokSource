package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.0YEa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC874970YEa extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "enter_from", required = false)
    String getEnter_from();

    @XBridgeParamField(isGetter = true, keyPath = "rank", required = false)
    Number getRank();

    @XBridgeParamField(isGetter = true, keyPath = "search_id", required = false)
    String getSearch_id();

    @XBridgeParamField(isGetter = true, keyPath = "search_result_id", required = false)
    String getSearch_result_id();

    @XBridgeParamField(isGetter = true, keyPath = "search_result_page", required = false)
    String getSearch_result_page();
}
