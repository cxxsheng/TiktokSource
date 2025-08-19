package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0YjB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC886380YjB extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "awemeList", required = false)
    List<Object> getAwemeList();

    @XBridgeParamField(isGetter = true, keyPath = "sessionId", required = false)
    String getSessionId();
}
