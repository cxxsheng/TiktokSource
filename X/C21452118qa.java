package X;

import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.BaseRequestModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.18qa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21452118qa extends C21451218qR {
    public final C412480Fzf LIZ;
    public int LIZIZ;

    @Override // X.C21451218qR, com.ss.android.excitingvideo.network.BaseRequest
    public final void handleParams() throws JSONException {
        super.handleParams();
        Map<String, String> mRequestMap = this.mRequestMap;
        Intrinsics.checkNotNullExpressionValue(mRequestMap, "mRequestMap");
        C412480Fzf requestDrawParams = this.LIZ;
        Intrinsics.checkNotNullParameter(requestDrawParams, "requestDrawParams");
        mRequestMap.put("pre_send_count", String.valueOf(requestDrawParams.LIZ));
        String str = requestDrawParams.LIZIZ;
        if (str != null) {
            mRequestMap.put("context_trace", str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21452118qa(BaseRequestModel baseRequestModel, C412480Fzf requestDrawParams) {
        super(baseRequestModel);
        Intrinsics.checkNotNullParameter(baseRequestModel, "baseRequestModel");
        Intrinsics.checkNotNullParameter(requestDrawParams, "requestDrawParams");
        this.LIZ = requestDrawParams;
    }

    @Override // com.ss.android.excitingvideo.network.BaseRequest
    public final void markAdOrderBeforeFilter(BaseAd baseAd, int i, int i2) {
        this.LIZIZ = i2;
        if (baseAd != null) {
            baseAd.setAdIndex(this.LIZ.LIZ + i);
            baseAd.setAdCount(this.LIZ.LIZ + i2);
        }
    }
}
