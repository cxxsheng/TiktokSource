package X;

import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.anchorv4.floatwidget.replay.api.PlaybackEntryApi;
import com.bytedance.android.shopping.anchorv4.floatwidget.replay.api.PlaybackVideoDataResponse;
import com.bytedance.android.shopping.anchorv4.floatwidget.replay.api.PlaybackVideoRequestParams;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D1g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336570D1g {
    public static final /* synthetic */ C336570D1g LIZ = new C336570D1g();
    public static final PlaybackEntryApi LIZIZ = (PlaybackEntryApi) ECNetworkService.INSTANCE.create("https://lianmengapi.snssdk.com", PlaybackEntryApi.class);

    public static Observable LIZ(PlaybackVideoRequestParams requestParams) {
        Observable<PlaybackVideoDataResponse> promotionCommentaryResponseNewV2;
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        PlaybackEntryApi playbackEntryApi = LIZIZ;
        if (playbackEntryApi == null || (promotionCommentaryResponseNewV2 = playbackEntryApi.getPromotionCommentaryResponseNewV2(requestParams.getPromotionId(), requestParams.getRoomId(), requestParams.getAuthorId(), requestParams.getSourcePage(), requestParams.getEntranceInfo(), requestParams.getEnterScene(), requestParams.getFragmentId(), Integer.valueOf(requestParams.isHighlight()))) == null) {
            Observable observableError = Observable.error(new Exception("PlaybackEntryApi INSTANCE NULL"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        return promotionCommentaryResponseNewV2;
    }
}
