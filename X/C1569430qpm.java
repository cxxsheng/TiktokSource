package X;

import com.ss.android.ugc.aweme.playable.feed.FeedPlayablePreloadPhase;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qpm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569430qpm {
    public final String LIZ;
    public final Long LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public long LJ;
    public FeedPlayablePreloadPhase LJFF = FeedPlayablePreloadPhase.EMPTY;
    public String LJI = "";

    public final void LIZ(FeedPlayablePreloadPhase feedPlayablePreloadPhase) {
        Intrinsics.checkNotNullParameter(feedPlayablePreloadPhase, "<set-?>");
        this.LJFF = feedPlayablePreloadPhase;
    }

    public C1569430qpm(Long l, boolean z, String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = str2;
        this.LIZLLL = z;
    }
}
