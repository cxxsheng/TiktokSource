package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.12Pg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19792512Pg extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "infos", nestedClassType = InterfaceC19792412Pf.class, required = true)
    List<InterfaceC19792412Pf> getInfos();

    @XBridgeParamField(isGetter = false, keyPath = "infos", nestedClassType = InterfaceC19792412Pf.class, required = true)
    void setInfos(List<? extends InterfaceC19792412Pf> list);
}
