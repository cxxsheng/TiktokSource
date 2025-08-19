package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0y1D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1845600y1D extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "groupList", nestedClassType = InterfaceC1845580y1B.class, required = false)
    List<InterfaceC1845580y1B> getGroupList();

    @XBridgeParamField(isGetter = false, keyPath = "groupList", nestedClassType = InterfaceC1845580y1B.class, required = false)
    void setGroupList(List<? extends InterfaceC1845580y1B> list);
}
