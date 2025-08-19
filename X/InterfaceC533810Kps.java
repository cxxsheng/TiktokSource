package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0Kps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC533810Kps extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "iconUrl", primitiveClassType = String.class, required = false)
    List<String> getIconUrl();

    @XBridgeParamField(isGetter = true, keyPath = "name", required = false)
    String getName();

    @XBridgeParamField(isGetter = false, keyPath = "iconUrl", primitiveClassType = String.class, required = false)
    void setIconUrl(List<String> list);

    @XBridgeParamField(isGetter = false, keyPath = "name", required = false)
    void setName(String str);
}
