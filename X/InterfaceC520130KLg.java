package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0KLg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC520130KLg extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "keys", primitiveClassType = String.class, required = true)
    List<String> getKeys();

    @XBridgeParamField(isGetter = false, keyPath = "keys", primitiveClassType = String.class, required = true)
    void setKeys(List<String> list);
}
