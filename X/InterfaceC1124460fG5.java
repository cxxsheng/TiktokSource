package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0fG5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1124460fG5 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "log_extra", required = false)
    Map<String, Object> getLog_extra();

    @XBridgeParamField(isGetter = true, keyPath = "music", required = false)
    Map<String, Object> getMusic();

    @XBridgeParamField(isGetter = true, keyPath = "rank", required = false)
    Number getRank();
}
