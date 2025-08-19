package X;

import com.ss.android.excitingvideo.model.BaseRequestModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.18qQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21451118qQ extends C21451218qR {
    public final C18O4 LIZ;

    @Override // X.C21451218qR, com.ss.android.excitingvideo.network.BaseRequest
    public final String subUrl() {
        return "inspire_preload/";
    }

    @Override // X.C21451218qR, com.ss.android.excitingvideo.network.BaseRequest
    public final void handleParams() throws JSONException {
        super.handleParams();
        Map<String, String> mRequestMap = this.mRequestMap;
        Intrinsics.checkNotNullExpressionValue(mRequestMap, "mRequestMap");
        C18O4 requestPreloadParams = this.LIZ;
        Intrinsics.checkNotNullParameter(requestPreloadParams, "requestPreloadParams");
        mRequestMap.put("ug_reward_info", requestPreloadParams.LIZ);
        mRequestMap.put("next_reward_task_key", requestPreloadParams.LIZIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21451118qQ(BaseRequestModel requestModel, C18O4 requestPreloadParams) {
        super(requestModel);
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(requestPreloadParams, "requestPreloadParams");
        this.LIZ = requestPreloadParams;
    }
}
