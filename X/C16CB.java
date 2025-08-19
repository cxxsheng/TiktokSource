package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.16CB, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16CB extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "code", required = true)
    Number getCode();

    @XBridgeParamField(isGetter = true, keyPath = "data", nestedClassType = C16CC.class, required = false)
    C16CC getData();

    @XBridgeParamField(isGetter = true, keyPath = "select_code", required = false)
    String getSelect_code();

    @XBridgeParamField(isGetter = true, keyPath = "select_name", required = false)
    String getSelect_name();

    @XBridgeParamField(isGetter = false, keyPath = "code", required = true)
    void setCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "data", nestedClassType = C16CC.class, required = false)
    void setData(C16CC c16cc);

    @XBridgeParamField(isGetter = false, keyPath = "select_code", required = false)
    void setSelect_code(String str);

    @XBridgeParamField(isGetter = false, keyPath = "select_name", required = false)
    void setSelect_name(String str);
}
