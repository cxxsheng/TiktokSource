package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KO6, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KO6 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "customAttr", required = false)
    String getCustomAttr();

    @XBridgeParamField(isGetter = true, keyPath = "dataURL", required = true)
    String getDataURL();

    @XBridgeParamField(isGetter = true, keyPath = "extension", required = true)
    String getExtension();

    @XBridgeParamField(isGetter = true, keyPath = "filename", required = true)
    String getFilename();

    @XBridgeParamField(isGetter = true, keyPath = "saveToAlbum", required = false)
    String getSaveToAlbum();
}
