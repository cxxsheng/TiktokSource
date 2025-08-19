package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0K8C, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K8C extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "aid", required = false)
    String getAid();

    @XBridgeParamField(isGetter = true, keyPath = "cid", required = false)
    String getCid();
}
