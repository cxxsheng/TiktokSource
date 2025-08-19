package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G0A, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G0A implements InterfaceC1340790kt0 {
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

    public C0G0A(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
    }
}
