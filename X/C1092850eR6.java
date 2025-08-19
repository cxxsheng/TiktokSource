package X;

import com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.dislike.RecommendStatusResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eR6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092850eR6 implements InterfaceC1092890eRA {
    public final /* synthetic */ ILiveRecommendToFriendsCallback LIZ;

    @Override // X.InterfaceC1092890eRA
    public final void onFailed() {
        this.LIZ.onFailed();
    }

    public C1092850eR6(ILiveRecommendToFriendsCallback iLiveRecommendToFriendsCallback) {
        this.LIZ = iLiveRecommendToFriendsCallback;
    }

    @Override // X.InterfaceC1092890eRA
    public final void LIZ(BaseResponse response) {
        long jLongValue;
        RecommendStatusResponse recommendStatusResponse;
        Long status;
        Intrinsics.checkNotNullParameter(response, "response");
        if ((response instanceof RecommendStatusResponse) && (recommendStatusResponse = (RecommendStatusResponse) response) != null && (status = recommendStatusResponse.getStatus()) != null) {
            jLongValue = status.longValue();
        } else {
            jLongValue = 0;
        }
        this.LIZ.onSuccess(jLongValue);
    }
}
