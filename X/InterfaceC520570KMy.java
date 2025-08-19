package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0KMy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC520570KMy extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "materials", nestedClassType = InterfaceC520540KMv.class, required = true)
    List<InterfaceC520540KMv> getMaterials();

    @XBridgeParamField(isGetter = true, keyPath = "music", nestedClassType = C0KNF.class, required = false)
    C0KNF getMusic();
}
