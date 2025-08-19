package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

@XBridgeParamModel
/* renamed from: X.0Yo4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC889410Yo4 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "action", required = true)
    String getAction();

    @XBridgeParamField(isGetter = true, keyPath = "aweme_id", required = false)
    String getAweme_id();

    @XBridgeParamField(isGetter = true, keyPath = "aweme_index", required = true)
    Number getAweme_index();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_EXTRA, required = true)
    Object getExtra();

    @XBridgeParamField(isGetter = true, keyPath = "sessionid", required = true)
    String getSessionid();

    @XBridgeParamField(isGetter = true, keyPath = "source", required = true)
    String getSource();
}
