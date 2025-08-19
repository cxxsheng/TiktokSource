package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.storytab.listdata.StoryFeedPageLoader;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c66, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002950c66 {
    public final List<Aweme> LIZ;
    public final StoryFeedPageLoader LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1002950c66(List<? extends Aweme> initFeedList, StoryFeedPageLoader pageLoader) {
        Intrinsics.checkNotNullParameter(initFeedList, "initFeedList");
        Intrinsics.checkNotNullParameter(pageLoader, "pageLoader");
        this.LIZ = initFeedList;
        this.LIZIZ = pageLoader;
    }
}
