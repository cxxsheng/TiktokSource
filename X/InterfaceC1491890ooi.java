package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.tt.miniapp.audio.background.BgAudioManagerClient;

@XBridgeParamModel
/* renamed from: X.0ooi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1491890ooi extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "authId", required = true)
    String getAuthId();

    @XBridgeParamField(isGetter = true, keyPath = "code", required = false)
    String getCode();

    @XBridgeParamField(isGetter = true, keyPath = "errCode", required = false)
    Number getErrCode();

    @XBridgeParamField(isGetter = true, keyPath = BgAudioManagerClient.API_CALLBACK_ERRMSG, required = false)
    String getErrMsg();

    @XBridgeParamField(isGetter = true, keyPath = "grantedPermissions", required = false)
    String getGrantedPermissions();
}
