package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KaJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC524160KaJ extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "dataURL", required = true)
    String getDataURL();

    @XBridgeParamField(isGetter = true, keyPath = "extension", required = true)
    String getExtension();

    @XBridgeParamField(isGetter = true, keyPath = "filename", required = true)
    String getFilename();

    @XBridgeParamField(isGetter = true, keyPath = "saveToAlbum", required = false)
    String getSaveToAlbum();

    @XBridgeParamField(isGetter = true, keyPath = "isCached", required = false)
    Boolean isCached();
}
