package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0xpg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1838450xpg extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "error", nestedClassType = InterfaceC1838490xpk.class, required = false)
    InterfaceC1838490xpk getError();

    @XBridgeParamField(isGetter = true, keyPath = "searchEffectsModel", nestedClassType = InterfaceC1838440xpf.class, required = false)
    InterfaceC1838440xpf getSearchEffectsModel();

    @XBridgeParamField(isGetter = false, keyPath = "error", nestedClassType = InterfaceC1838490xpk.class, required = false)
    void setError(InterfaceC1838490xpk interfaceC1838490xpk);

    @XBridgeParamField(isGetter = false, keyPath = "searchEffectsModel", nestedClassType = InterfaceC1838440xpf.class, required = false)
    void setSearchEffectsModel(InterfaceC1838440xpf interfaceC1838440xpf);
}
