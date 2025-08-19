package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0KTX, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KTX extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "compressMaxSize", required = false)
    Number getCompressMaxSize();

    @XBridgeParamField(isGetter = true, keyPath = "cropHeight", required = false)
    String getCropHeight();

    @XBridgeParamField(isGetter = true, keyPath = "cropWidth", required = false)
    String getCropWidth();
}
