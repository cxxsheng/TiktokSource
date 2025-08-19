package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0otm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1495030otm extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "data", nestedClassType = InterfaceC1844880y03.class, required = true)
    List<InterfaceC1844880y03> getData();

    @XBridgeParamField(isGetter = false, keyPath = "data", nestedClassType = InterfaceC1844880y03.class, required = true)
    void setData(List<? extends InterfaceC1844880y03> list);
}
