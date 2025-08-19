package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0or1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1493320or1 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "bcm", required = false)
    Map<String, Object> getBcm();

    @XBridgeParamField(isGetter = true, keyPath = "btmAB", required = true)
    String getBtmAB();

    @XBridgeParamField(isGetter = true, keyPath = "sourceBtmToken", required = false)
    String getSourceBtmToken();
}
