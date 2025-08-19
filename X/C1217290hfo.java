package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.chapter.IDetailFeedChapterService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.videoanalyzeentrance.eventmanager.chapter.DetailFeedChapterServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217290hfo implements IDetailFeedChapterService {
    public static final C1217290hfo LIZIZ = new C1217290hfo();
    public final /* synthetic */ IDetailFeedChapterService LIZ;

    @Override // com.ss.android.ugc.aweme.chapter.IDetailFeedChapterService
    public final Aweme LIZ(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        return this.LIZ.LIZ(aid);
    }

    public C1217290hfo() {
        IDetailFeedChapterService iDetailFeedChapterServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDetailFeedChapterService.class, false);
        if (serviceFromMap != null) {
            iDetailFeedChapterServiceLIZIZ = (IDetailFeedChapterService) serviceFromMap;
        } else {
            iDetailFeedChapterServiceLIZIZ = DetailFeedChapterServiceImpl.LIZIZ();
        }
        this.LIZ = iDetailFeedChapterServiceLIZIZ;
    }
}
