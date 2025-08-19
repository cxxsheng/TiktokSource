package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.tt.miniapphost.AppbrandHostConstants;

/* renamed from: X.14WQ, reason: invalid class name */
/* loaded from: classes37.dex */
public interface C14WQ extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "height", required = true)
    Number getHeight();

    @XBridgeParamField(isGetter = true, keyPath = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, required = true)
    String getPath();

    @XBridgeParamField(isGetter = true, keyPath = "width", required = true)
    Number getWidth();

    @XBridgeParamField(isGetter = false, keyPath = "height", required = true)
    void setHeight(Number number);

    @XBridgeParamField(isGetter = false, keyPath = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, required = true)
    void setPath(String str);

    @XBridgeParamField(isGetter = false, keyPath = "width", required = true)
    void setWidth(Number number);
}
