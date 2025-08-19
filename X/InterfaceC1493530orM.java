package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.tt.miniapp.audio.background.BgAudioManagerClient;

@XBridgeResultModel
/* renamed from: X.0orM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1493530orM extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "errCode", required = true)
    Number getErrCode();

    @XBridgeParamField(isGetter = true, keyPath = BgAudioManagerClient.API_CALLBACK_ERRMSG, required = true)
    String getErrMsg();

    @XBridgeParamField(isGetter = false, keyPath = "errCode", required = true)
    void setErrCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = BgAudioManagerClient.API_CALLBACK_ERRMSG, required = true)
    void setErrMsg(String str);
}
