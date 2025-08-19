package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0oti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1494990oti extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "data", nestedClassType = InterfaceC1844850y00.class, required = true)
    List<InterfaceC1844850y00> getData();

    @XBridgeParamField(isGetter = false, keyPath = "data", nestedClassType = InterfaceC1844850y00.class, required = true)
    void setData(List<? extends InterfaceC1844850y00> list);
}
