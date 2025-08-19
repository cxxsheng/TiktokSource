package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0K9L, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K9L extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "appId", required = true)
    String getAppId();

    @XBridgeParamField(isGetter = true, keyPath = "appTitle", required = false)
    String getAppTitle();

    @XBridgeParamField(isGetter = true, keyPath = "appUrl", required = true)
    String getAppUrl();

    @XBridgeParamField(isGetter = true, keyPath = "desc", required = false)
    String getDesc();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_EXTRA, required = false)
    Map<String, Object> getExtra();

    @XBridgeParamField(isGetter = true, keyPath = "schema", required = true)
    String getSchema();
}
