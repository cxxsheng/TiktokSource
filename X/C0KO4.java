package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KO4, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KO4 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "filePath", required = false)
    String getFilePath();

    @XBridgeParamField(isGetter = false, keyPath = "filePath", required = false)
    void setFilePath(String str);
}
