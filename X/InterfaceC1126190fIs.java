package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

@XBridgeParamModel
/* renamed from: X.0fIs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1126190fIs extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_CONTENT, required = false)
    String getContent();

    @XBridgeParamField(isGetter = true, keyPath = "exp_num", required = false)
    Number getExpNum();

    @XBridgeParamField(isGetter = true, keyPath = "gold_num", required = false)
    Number getGoldNum();
}
