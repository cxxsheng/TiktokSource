package com.bytedance.android.ec.host.api.media;

import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public interface IUploadMediaFileAbility {
    void updateSendJsEventEmitter(IECSendJsEventCallBack iECSendJsEventCallBack);

    void upload(JSONObject jSONObject, ECBaseBridgeMethod.IReturn iReturn);
}
