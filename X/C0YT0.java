package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0YT0, reason: invalid class name */
/* loaded from: classes15.dex */
public interface C0YT0 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "aweme_list", required = false)
    List<Object> getAweme_list();

    @XBridgeParamField(isGetter = true, keyPath = "current_item_id", required = false)
    String getCurrent_item_id();

    @XBridgeParamField(isGetter = true, keyPath = "enter_from", required = false)
    String getEnter_from();

    @XBridgeParamField(isGetter = true, keyPath = "log", required = false)
    Map<String, Object> getLog();

    @XBridgeParamField(isGetter = true, keyPath = "react_id", required = false)
    String getReact_id();

    @XBridgeParamField(isGetter = true, keyPath = "sentence", required = false)
    String getSentence();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = false)
    Number getType();

    @XBridgeParamField(isGetter = true, keyPath = "is_commerce", required = false)
    Boolean is_commerce();
}
