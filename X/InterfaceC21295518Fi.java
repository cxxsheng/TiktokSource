package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.18Fi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21295518Fi extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "userInfos", nestedClassType = C18GC.class, required = true)
    List<C18GC> getUserInfos();

    @XBridgeParamField(isGetter = false, keyPath = "userInfos", nestedClassType = C18GC.class, required = true)
    void setUserInfos(List<? extends C18GC> list);
}
