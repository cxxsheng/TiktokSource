package com.bytedance.android.ec.host.api.media;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public interface IUploadMultiFileWithProgressAbility {
    void invoke(JSONObject jSONObject, ECBaseBridgeMethod.IReturn iReturn);

    boolean onActivityResult(int i, int i2, Intent intent);

    void release();

    void setFragment(Fragment fragment);

    void updateSendJsEventEmitter(IECSendJsEventCallBack iECSendJsEventCallBack);
}
