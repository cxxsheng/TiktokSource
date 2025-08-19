package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KOC, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KOC extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "customAttr", required = false)
    String getCustomAttr();

    @XBridgeParamField(isGetter = true, keyPath = "extension", required = false)
    String getExtension();

    @XBridgeParamField(isGetter = true, keyPath = "header", required = false)
    Map<String, Object> getHeader();

    @XBridgeParamField(isGetter = true, keyPath = "needCommonParams", required = false)
    Boolean getNeedCommonParams();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = false)
    Map<String, Object> getParams();

    @XBridgeParamField(isGetter = true, keyPath = "saveToAlbum", required = false)
    String getSaveToAlbum();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();
}
