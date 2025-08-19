package X;

import com.bytedance.ies.ugc.aweme.learning.model.ActivityTopic;
import com.bytedance.ies.ugc.aweme.learning.model.CommonResponse;
import com.bytedance.ies.ugc.aweme.learning.model.FeedLearningApi;
import com.bytedance.ies.ugc.aweme.learning.model.FeedLearningResponse;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AHs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181131AHs {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZJ(C2181141AHt requestParams) {
        String topic;
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        FeedLearningApi.LIZ.getClass();
        FeedLearningApi feedLearningApiLIZ = AnonymousClass1047.LIZ();
        String str = requestParams.LIZ;
        ActivityTopic activityTopic = requestParams.LIZIZ;
        if (activityTopic == null || (topic = activityTopic.getTopic()) == null) {
            topic = "";
        }
        Observable<CommonResponse> observableSubscribeOn = feedLearningApiLIZ.triggerActivity(str, topic, requestParams.LIZJ, requestParams.LIZLLL).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public static Observable LIZ(C1AHU requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        C2181151AHu.LIZ();
        FeedLearningApi.LIZ.getClass();
        Observable<FeedLearningResponse> observableSubscribeOn = AnonymousClass1047.LIZ().fetchLearningFeed(requestParams.LIZJ, requestParams.LIZIZ.getType(), requestParams.LIZLLL, requestParams.LJ, requestParams.LIZ.getType(), requestParams.LJFF.getType(), Integer.valueOf(requestParams.LJI), requestParams.LJII, Boolean.valueOf(requestParams.LJIIIIZZ), requestParams.LJIIIZ).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public static Object LIZIZ(C1AHU c1ahu, Continuation continuation) {
        FeedLearningApi.LIZ.getClass();
        return AnonymousClass1047.LIZ().fetchLearningFeedSuspend(c1ahu.LIZJ, c1ahu.LIZIZ.getType(), c1ahu.LIZLLL, c1ahu.LJ, c1ahu.LIZ.getType(), c1ahu.LJFF.getType(), Boxing.boxInt(c1ahu.LJI), c1ahu.LJII, Boxing.boxBoolean(c1ahu.LJIIIIZZ), c1ahu.LJIIIZ, continuation);
    }
}
