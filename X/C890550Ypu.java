package X;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ypu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C890550Ypu {
    public final C890590Ypy LIZ;
    public final SearchMixFeed LIZIZ;
    public final boolean LIZJ;

    public /* synthetic */ C890550Ypu(C890590Ypy c890590Ypy) {
        this(c890590Ypy, null, false);
    }

    public C890550Ypu(C890590Ypy searchRankModel, SearchMixFeed searchMixFeed, boolean z) {
        Intrinsics.checkNotNullParameter(searchRankModel, "searchRankModel");
        this.LIZ = searchRankModel;
        this.LIZIZ = searchMixFeed;
        this.LIZJ = z;
    }
}
