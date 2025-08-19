package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0hdn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1216040hdn extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "log_extra", required = false)
    Map<String, Object> getLog_extra();

    @XBridgeParamField(isGetter = true, keyPath = "music", required = false)
    Map<String, Object> getMusic();

    @XBridgeParamField(isGetter = true, keyPath = "music_extra", required = false)
    Map<String, Object> getMusic_extra();
}
