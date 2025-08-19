package X;

import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.BaseRequestModel;
import com.ss.android.excitingvideo.network.BaseRequest;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18qR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21451218qR extends BaseRequest {
    @Override // com.ss.android.excitingvideo.network.BaseRequest
    public String subUrl() {
        return "inspire/";
    }

    @Override // com.ss.android.excitingvideo.network.BaseRequest
    public void handleParams() throws JSONException {
        Map<String, String> mRequestMap = this.mRequestMap;
        Intrinsics.checkNotNullExpressionValue(mRequestMap, "mRequestMap");
        BaseRequestModel mBaseRequestModel = this.mBaseRequestModel;
        Intrinsics.checkNotNullExpressionValue(mBaseRequestModel, "mBaseRequestModel");
        C21454418qx.LIZIZ(mRequestMap, mBaseRequestModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21451218qR(BaseRequestModel requestModel) {
        super(requestModel);
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
    }

    @Override // com.ss.android.excitingvideo.network.BaseRequest
    public final BaseAd convertJson2AdObject(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        return C21469018tJ.LIZ(jsonObject);
    }
}
