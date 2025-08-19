package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0KSx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC522120KSx extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "compressMaxSize", required = false)
    Number getCompressMaxSize();

    @XBridgeParamField(isGetter = true, keyPath = "cropHeight", required = false)
    String getCropHeight();

    @XBridgeParamField(isGetter = true, keyPath = "cropWidth", required = false)
    String getCropWidth();
}
