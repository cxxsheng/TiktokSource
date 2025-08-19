package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0y69, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1848660y69 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "contactList", nestedClassType = InterfaceC1848670y6A.class, required = true)
    List<InterfaceC1848670y6A> getContactList();

    @XBridgeParamField(isGetter = false, keyPath = "contactList", nestedClassType = InterfaceC1848670y6A.class, required = true)
    void setContactList(List<? extends InterfaceC1848670y6A> list);
}
