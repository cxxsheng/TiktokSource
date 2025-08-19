package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0xdb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1830960xdb extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "bizLine", required = true)
    Number getBizLine();

    @XBridgeParamField(isGetter = true, keyPath = "bizScene", required = true)
    String getBizScene();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "enterMethod", required = true)
    String getEnterMethod();

    @XBridgeParamField(isGetter = true, keyPath = "mobExt", required = false)
    Map<String, Object> getMobExt();

    @XBridgeParamField(isGetter = true, keyPath = "target", required = true)
    String getTarget();
}
