package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0cOy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1014650cOy extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "keys", nestedClassType = InterfaceC1013070cMQ.class, required = true)
    List<InterfaceC1013070cMQ> getKeys();
}
