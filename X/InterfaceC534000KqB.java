package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KqB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC534000KqB extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_EXTRA, primitiveClassType = String.class, required = true)
    Map<String, String> getExtra();

    @XBridgeParamField(isGetter = true, keyPath = "minorBlockStatus", required = true)
    Number getMinorBlockStatus();

    @XBridgeParamField(isGetter = true, keyPath = "minorSubscribeStatus", required = true)
    Number getMinorSubscribeStatus();

    @XBridgeParamField(isGetter = true, keyPath = "secUid", required = true)
    String getSecUid();

    @XBridgeParamField(isGetter = true, keyPath = "uid", required = true)
    String getUid();
}
