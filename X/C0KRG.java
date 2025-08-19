package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KRG, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KRG extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "filePath", required = true)
    String getFilePath();

    @XBridgeParamField(isGetter = true, keyPath = "formDataBody", nestedClassType = C0KRK.class, required = false)
    List<C0KRK> getFormDataBody();

    @XBridgeParamField(isGetter = true, keyPath = "header", required = false)
    Map<String, Object> getHeader();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = false)
    Map<String, Object> getParams();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();
}
