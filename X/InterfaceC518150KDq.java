package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KDq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC518150KDq extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "cycle", required = false)
    String getCycle();

    @XBridgeParamField(isGetter = true, keyPath = "pendant_conf", required = false)
    String getPendantConf();

    @XBridgeParamField(isGetter = true, keyPath = "task_start", required = true)
    boolean getTaskStart();
}
