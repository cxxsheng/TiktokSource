package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0opz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1492680opz extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "secUids", primitiveClassType = String.class, required = true)
    List<String> getSecUids();
}
