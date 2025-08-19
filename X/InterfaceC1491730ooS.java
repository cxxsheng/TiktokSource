package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0ooS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1491730ooS extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "aweme", required = true)
    Map<String, Object> getAweme();

    @XBridgeParamField(isGetter = true, keyPath = "referString", required = true)
    String getReferString();
}
