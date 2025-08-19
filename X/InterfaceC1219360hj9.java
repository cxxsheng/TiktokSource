package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0hj9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1219360hj9 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "cacheKey", required = true)
    String getCacheKey();

    @XBridgeParamField(isGetter = true, keyPath = "ids", primitiveClassType = Number.class, required = true)
    List<Number> getIds();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = true)
    Map<String, Object> getParams();
}
