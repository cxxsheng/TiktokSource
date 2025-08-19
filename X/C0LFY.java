package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.List;

/* renamed from: X.0LFY, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0LFY extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "height", required = false)
    Number getHeight();

    @XBridgeParamField(isGetter = true, keyPath = "uri", required = false)
    String getUri();

    @XBridgeParamField(isGetter = true, keyPath = "url_key", required = false)
    String getUrlKey();

    @XBridgeParamField(isGetter = true, keyPath = "url_list", primitiveClassType = String.class, required = false)
    List<String> getUrlList();

    @XBridgeParamField(isGetter = true, keyPath = "width", required = false)
    Number getWidth();
}
