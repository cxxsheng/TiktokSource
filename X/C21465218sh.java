package X;

import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.BaseRequestModel;
import com.ss.android.excitingvideo.network.BaseRequest;
import org.json.JSONObject;

/* renamed from: X.18sh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21465218sh extends BaseRequest {
    @Override // com.ss.android.excitingvideo.network.BaseRequest
    public final void handleParams() {
    }

    @Override // com.ss.android.excitingvideo.network.BaseRequest
    public final String subUrl() {
        return "banner/";
    }

    public C21465218sh(BaseRequestModel baseRequestModel) {
        super(baseRequestModel);
    }

    @Override // com.ss.android.excitingvideo.network.BaseRequest
    public final BaseAd convertJson2AdObject(JSONObject jSONObject) {
        return C21469018tJ.LIZ(jSONObject);
    }
}
