package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.16Bg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20775316Bg extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "localLifeKeys", primitiveClassType = String.class, required = false)
    List<String> getLocalLifeKeys();

    @XBridgeParamField(isGetter = true, keyPath = "solariaKeys", primitiveClassType = String.class, required = false)
    List<String> getSolariaKeys();

    @XBridgeParamField(isGetter = true, keyPath = "staticKeys", primitiveClassType = String.class, required = false)
    List<String> getStaticKeys();
}
