package X;

import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.aggregation.story.detailfeed.service.StoryFeedServiceImpl;
import com.ss.android.ugc.aweme.familiar.aggregation.story.service.IStoryFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.story.StoryFeedPageParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0maT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406180maT implements IStoryFeedService {
    public static final C1406180maT LIZIZ = new C1406180maT();
    public final /* synthetic */ IStoryFeedService LIZ;

    @Override // com.ss.android.ugc.aweme.familiar.aggregation.story.service.IStoryFeedService
    public final void LIZ(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LIZ(callback);
    }

    @Override // com.ss.android.ugc.aweme.familiar.aggregation.story.service.IStoryFeedService
    public final void LIZIZ() {
        this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.aggregation.story.service.IStoryFeedService
    public final boolean LIZJ(Aweme aweme, FeedParam feedParam) {
        return this.LIZ.LIZJ(aweme, feedParam);
    }

    @Override // com.ss.android.ugc.aweme.familiar.aggregation.story.service.IStoryFeedService
    public final Class<?> LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.familiar.aggregation.story.service.IStoryFeedService
    public final void LJ(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LJ(callback);
    }

    @Override // com.ss.android.ugc.aweme.familiar.aggregation.story.service.IStoryFeedService
    public final void LJFF(Context context, StoryFeedPageParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ.LJFF(context, param);
    }

    public C1406180maT() {
        IStoryFeedService iStoryFeedServiceLJI;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IStoryFeedService.class, false);
        if (serviceFromMap != null) {
            iStoryFeedServiceLJI = (IStoryFeedService) serviceFromMap;
        } else {
            iStoryFeedServiceLJI = StoryFeedServiceImpl.LJI();
        }
        this.LIZ = iStoryFeedServiceLJI;
    }
}
