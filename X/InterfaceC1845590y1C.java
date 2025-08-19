package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0y1C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1845590y1C extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "extrainfo", required = false)
    Map<String, Object> getExtrainfo();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = true)
    String getType();
}
