package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0cUq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1018290cUq extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "multiSelectIndex", primitiveClassType = Number.class, required = false)
    List<Number> getMultiSelectIndex();

    @XBridgeParamField(isGetter = true, keyPath = "selectIndex", required = false)
    Number getSelectIndex();

    @XBridgeParamField(isGetter = true, keyPath = "sheetType", required = false)
    Number getSheetType();

    @XBridgeParamField(isGetter = false, keyPath = "multiSelectIndex", primitiveClassType = Number.class, required = false)
    void setMultiSelectIndex(List<? extends Number> list);

    @XBridgeParamField(isGetter = false, keyPath = "selectIndex", required = false)
    void setSelectIndex(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "sheetType", required = false)
    void setSheetType(Number number);
}
