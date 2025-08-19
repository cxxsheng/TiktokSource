package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.tt.miniapp.audio.background.BgAudioManagerClient;

@XBridgeParamModel
/* renamed from: X.0ool, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1491920ool extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "authId", required = true)
    String getAuthId();

    @XBridgeParamField(isGetter = true, keyPath = "clientKey", required = true)
    String getClientKey();

    @XBridgeParamField(isGetter = true, keyPath = "errCode", required = true)
    Number getErrCode();

    @XBridgeParamField(isGetter = true, keyPath = BgAudioManagerClient.API_CALLBACK_ERRMSG, required = true)
    String getErrMsg();
}
