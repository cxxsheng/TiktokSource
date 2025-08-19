package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.12Ep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19764812Ep extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "infos", nestedClassType = InterfaceC19764612En.class, required = true)
    List<InterfaceC19764612En> getInfos();

    @XBridgeParamField(isGetter = false, keyPath = "infos", nestedClassType = InterfaceC19764612En.class, required = true)
    void setInfos(List<? extends InterfaceC19764612En> list);
}
