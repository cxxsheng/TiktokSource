package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.Map;

/* renamed from: X.0dd5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1061840dd5 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "imageData", required = false)
    Map<String, Object> getImageData();

    @XBridgeParamField(isGetter = true, keyPath = "videoData", required = false)
    Map<String, Object> getVideoData();
}
