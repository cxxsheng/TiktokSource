package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0YEK, reason: invalid class name */
/* loaded from: classes15.dex */
public interface C0YEK extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "aweme_index", required = true)
    Number getAwemeIndex();

    @XBridgeParamField(isGetter = true, keyPath = "params", nestedClassType = C0YEJ.class, required = true)
    C0YEJ getParams();

    @XBridgeParamField(isGetter = true, keyPath = "sessionid", required = true)
    String getSessionid();
}
