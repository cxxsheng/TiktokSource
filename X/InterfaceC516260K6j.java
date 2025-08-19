package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0K6j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC516260K6j extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "enableProgress", required = false)
    Boolean getEnableProgress();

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
