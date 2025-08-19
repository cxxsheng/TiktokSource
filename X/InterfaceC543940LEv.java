package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0LEv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC543940LEv extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "data", required = true)
    Map<String, Object> getData();

    @XBridgeParamField(isGetter = true, keyPath = "openShareId", required = true)
    String getOpenShareId();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = true)
    String getType();
}
