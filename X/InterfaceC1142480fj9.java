package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

@XBridgeParamModel
/* renamed from: X.0fj9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1142480fj9 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_EXTRA, required = false)
    String getExtra();

    @XBridgeParamField(isGetter = true, keyPath = "fe_data", required = false)
    String getFeData();

    @XBridgeParamField(isGetter = true, keyPath = "schema", required = false)
    String getSchema();
}
