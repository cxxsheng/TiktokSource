package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.18I2, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18I2 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "uriList", primitiveClassType = String.class, required = false)
    List<String> getUriList();

    @XBridgeParamField(isGetter = false, keyPath = "uriList", primitiveClassType = String.class, required = false)
    void setUriList(List<String> list);
}
