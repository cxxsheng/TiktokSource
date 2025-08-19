package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0Y5I, reason: invalid class name */
/* loaded from: classes15.dex */
public interface C0Y5I extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "aweme_id", required = true)
    String getAwemeId();

    @XBridgeParamField(isGetter = true, keyPath = "log_extra", required = false)
    Map<String, Object> getLogExtra();

    @XBridgeParamField(isGetter = true, keyPath = "session_id", required = true)
    String getSessionId();

    @XBridgeParamField(isGetter = true, keyPath = "text", required = false)
    List<Object> getText();
}
