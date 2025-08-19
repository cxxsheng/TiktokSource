package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0cXe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1020030cXe extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "propIds", primitiveClassType = String.class, required = true)
    List<String> getPropIds();
}
