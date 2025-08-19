package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0hiL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1218860hiL extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "extraParams", required = false)
    Map<String, Object> getExtraParams();

    @XBridgeParamField(isGetter = true, keyPath = "hotspotWord", required = false)
    String getHotspotWord();

    @XBridgeParamField(isGetter = true, keyPath = "key", required = true)
    String getKey();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = false)
    Map<String, Object> getParams();

    @XBridgeParamField(isGetter = true, keyPath = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, required = false)
    String getPath();

    @XBridgeParamField(isGetter = true, keyPath = "sessionid", required = true)
    String getSessionid();

    @XBridgeStringEnum(option = {MiPushMessage.KEY_TOPIC})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "type", required = false)
    String getType();
}
