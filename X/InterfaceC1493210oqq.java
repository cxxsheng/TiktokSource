package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0oqq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1493210oqq extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "bcm", required = false)
    Map<String, Object> getBcm();

    @XBridgeParamField(isGetter = true, keyPath = "btm", required = true)
    String getBtm();

    @XBridgeParamField(isGetter = true, keyPath = "enableOptPrefetch", required = false)
    Boolean getEnableOptPrefetch();

    @XBridgeParamField(isGetter = true, keyPath = "useVirtualToken", required = false)
    Boolean getUseVirtualToken();
}
