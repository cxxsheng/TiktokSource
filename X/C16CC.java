package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.16CC, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16CC extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "select_code", required = false)
    String getSelect_code();

    @XBridgeParamField(isGetter = true, keyPath = "select_l3_code", required = false)
    String getSelect_l3_code();

    @XBridgeParamField(isGetter = true, keyPath = "select_l3_name", required = false)
    String getSelect_l3_name();

    @XBridgeParamField(isGetter = true, keyPath = "select_l3_type", required = false)
    Number getSelect_l3_type();

    @XBridgeParamField(isGetter = true, keyPath = "select_name", required = false)
    String getSelect_name();

    @XBridgeParamField(isGetter = false, keyPath = "select_code", required = false)
    void setSelect_code(String str);

    @XBridgeParamField(isGetter = false, keyPath = "select_l3_code", required = false)
    void setSelect_l3_code(String str);

    @XBridgeParamField(isGetter = false, keyPath = "select_l3_name", required = false)
    void setSelect_l3_name(String str);

    @XBridgeParamField(isGetter = false, keyPath = "select_l3_type", required = false)
    void setSelect_l3_type(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "select_name", required = false)
    void setSelect_name(String str);
}
