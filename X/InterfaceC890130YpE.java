package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0YpE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC890130YpE extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "aweme_id", required = false)
    String getAweme_id();

    @XBridgeParamField(isGetter = true, keyPath = "aweme_index", required = false)
    Number getAweme_index();

    @XBridgeParamField(isGetter = true, keyPath = "comment_id", required = false)
    String getComment_id();

    @XBridgeParamField(isGetter = true, keyPath = "log_extra", required = false)
    Map<String, Object> getLog_extra();

    @XBridgeParamField(isGetter = true, keyPath = "sessionid", required = false)
    String getSessionid();

    @XBridgeParamField(isGetter = true, keyPath = "show_input", required = false)
    Boolean getShow_input();
}
