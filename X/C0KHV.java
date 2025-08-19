package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KHV, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KHV extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "awemeId", required = true)
    String getAwemeId();

    @XBridgeParamField(isGetter = true, keyPath = "chartId", required = true)
    String getChartId();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_EXTRA, required = false)
    Map<String, Object> getExtra();

    @XBridgeParamField(isGetter = true, keyPath = "musicId", required = true)
    String getMusicId();

    @XBridgeParamField(isGetter = true, keyPath = "sessionId", required = true)
    String getSessionId();

    @XBridgeParamField(isGetter = true, keyPath = "version", required = false)
    String getVersion();
}
