package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0K5W, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K5W extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "imageSkey", required = true)
    String getImageSkey();

    @XBridgeParamField(isGetter = true, keyPath = "imageUrl", required = true)
    String getImageUrl();

    @XBridgeParamField(isGetter = true, keyPath = "md5", required = true)
    String getMd5();
}
