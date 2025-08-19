package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0he0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1216170he0 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "action", required = true)
    String getAction();

    @XBridgeParamField(isGetter = true, keyPath = "media", required = true)
    Map<String, Object> getMedia();

    @XBridgeParamField(isGetter = true, keyPath = "music_extra", required = false)
    Map<String, Object> getMusic_extra();

    @XBridgeParamField(isGetter = true, keyPath = "playback_time", required = false)
    Number getPlayback_time();
}
