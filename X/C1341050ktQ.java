package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ktQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1341050ktQ implements InterfaceC1340790kt0 {
    public final Aweme LIZ;

    @Override // X.InterfaceC1340790kt0
    public final boolean LIZ() {
        return this.LIZ.isCollected();
    }

    @Override // X.InterfaceC1340790kt0
    public final long LIZIZ() {
        AwemeStatistics statistics = this.LIZ.getStatistics();
        if (statistics != null) {
            return statistics.getCollectCount();
        }
        return 0L;
    }

    @Override // X.InterfaceC1340790kt0
    public final String id() {
        String aid = this.LIZ.getAid();
        if (aid == null) {
            return "";
        }
        return aid;
    }

    public C1341050ktQ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
    }
}
