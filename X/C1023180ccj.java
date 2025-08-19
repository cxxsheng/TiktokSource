package X;

import com.ss.android.ugc.aweme.aggregation.story.detailfeed.model.StoryFeedApi;
import com.ss.android.ugc.aweme.aggregation.story.detailfeed.model.StoryFeedResponse;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.closefriends.service.MomentVersionScene;
import com.ss.android.ugc.aweme.services.RetrofitService;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ccj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023180ccj {
    public static final StoryFeedApi LIZ = (StoryFeedApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(StoryFeedApi.class);

    public static StoryFeedResponse LIZ(C1023190cck request) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(request, "request");
        StoryFeedApi storyFeedApi = LIZ;
        String str = request.LIZ;
        Long l = request.LIZIZ;
        Long l2 = request.LIZJ;
        String str2 = request.LJFF;
        String str3 = request.LJI;
        Integer num = request.LIZLLL;
        Integer num2 = request.LJ;
        int i = request.LJIIIIZZ;
        Integer num3 = request.LJII;
        Long l3 = request.LJIIIZ;
        int iLIZ = C1ISK.LIZIZ.LJIIJ().LIZ(MomentVersionScene.PATH_CF_FEED);
        StoryFeedResponse storyFeedResponse = storyFeedApi.getStoryFeedList(str, l, l2, num, num2, str2, str3, num3, Integer.valueOf(i), Integer.valueOf(iLIZ), l3, request.LJIIJ).get();
        Intrinsics.checkNotNullExpressionValue(storyFeedResponse, "get(...)");
        return storyFeedResponse;
    }
}
