package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0Y5J, reason: invalid class name */
/* loaded from: classes15.dex */
public interface C0Y5J extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "aweme_index", required = false)
    Number getAweme_index();

    @XBridgeParamField(isGetter = true, keyPath = "log_extra", required = false)
    Map<String, Object> getLog_extra();

    @XBridgeParamField(isGetter = true, keyPath = "sessionid", required = false)
    String getSessionid();

    @XBridgeParamField(isGetter = true, keyPath = "is_auto_play_music", required = false)
    Boolean is_auto_play_music();
}
