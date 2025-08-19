package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0fGU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1124710fGU extends XBaseParamModel {
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "action", required = true)
    @XBridgeStringEnum(option = {"pause", "play"})
    String getAction();

    @XBridgeParamField(isGetter = true, keyPath = "current_time", required = false)
    Number getCurrent_time();

    @XBridgeParamField(isGetter = true, keyPath = "log_extra", required = false)
    Map<String, Object> getLog_extra();

    @XBridgeParamField(isGetter = true, keyPath = "music", required = false)
    Map<String, Object> getMusic();

    @XBridgeParamField(isGetter = true, keyPath = "music_extra", required = false)
    Map<String, Object> getMusic_extra();
}
