package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0ore, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1493710ore extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "schemaList", primitiveClassType = String.class, required = false)
    List<String> getSchemaList();

    @XBridgeParamField(isGetter = true, keyPath = "isTopPopup", required = true)
    Boolean isTopPopup();

    @XBridgeParamField(isGetter = false, keyPath = "schemaList", primitiveClassType = String.class, required = false)
    void setSchemaList(List<String> list);

    @XBridgeParamField(isGetter = false, keyPath = "isTopPopup", required = true)
    void setTopPopup(Boolean bool);
}
