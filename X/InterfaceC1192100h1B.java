package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0h1B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1192100h1B extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "current_item_id", required = false)
    String getCurrent_item_id();

    @XBridgeParamField(isGetter = true, keyPath = "enter_from", required = false)
    String getEnter_from();

    @XBridgeParamField(isGetter = true, keyPath = "item_ids", required = false)
    List<Object> getItem_ids();

    @XBridgeParamField(isGetter = true, keyPath = "log", required = false)
    Map<String, Object> getLog();
}
