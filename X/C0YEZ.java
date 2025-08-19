package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0YEZ, reason: invalid class name */
/* loaded from: classes15.dex */
public interface C0YEZ extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "ala_src", required = false)
    String getAla_src();

    @XBridgeParamField(isGetter = true, keyPath = "city_info", required = false)
    Map<String, Object> getCity_info();

    @XBridgeParamField(isGetter = true, keyPath = "keyword", required = false)
    String getKeyword();

    @XBridgeParamField(isGetter = true, keyPath = "log", nestedClassType = InterfaceC874970YEa.class, required = false)
    InterfaceC874970YEa getLog();
}
