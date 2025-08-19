package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0h48, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1193930h48 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "current_period", required = false)
    String getCurrent_period();

    @XBridgeParamField(isGetter = true, keyPath = "episode_id", required = false)
    String getEpisode_id();

    @XBridgeParamField(isGetter = true, keyPath = "watch_duration", required = false)
    String getWatch_duration();

    @XBridgeParamField(isGetter = true, keyPath = "watch_ratio", required = false)
    String getWatch_ratio();

    @XBridgeParamField(isGetter = false, keyPath = "current_period", required = false)
    void setCurrent_period(String str);

    @XBridgeParamField(isGetter = false, keyPath = "episode_id", required = false)
    void setEpisode_id(String str);

    @XBridgeParamField(isGetter = false, keyPath = "watch_duration", required = false)
    void setWatch_duration(String str);

    @XBridgeParamField(isGetter = false, keyPath = "watch_ratio", required = false)
    void setWatch_ratio(String str);
}
