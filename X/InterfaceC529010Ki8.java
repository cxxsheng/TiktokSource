package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0Ki8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC529010Ki8 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "apiParams", required = true)
    Map<String, Object> getApiParams();

    @XBridgeParamField(isGetter = false, keyPath = "apiParams", required = true)
    void setApiParams(Map<String, ? extends Object> map);
}
