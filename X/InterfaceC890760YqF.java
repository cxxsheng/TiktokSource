package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0YqF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC890760YqF extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "delete_item_log_data", required = false)
    Map<String, Object> getDeleteItemLogData();

    @XBridgeParamField(isGetter = true, keyPath = "search_result_id", required = false)
    String getSearchResultId();

    @XBridgeParamField(isGetter = true, keyPath = "search_type", required = true)
    String getSearchType();
}
