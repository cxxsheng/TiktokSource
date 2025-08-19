package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ktY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1341130ktY implements InterfaceC1341160ktb<C1341050ktQ> {
    public final Aweme LIZ;
    public final C1341050ktQ LIZIZ;

    @Override // X.InterfaceC1341160ktb
    public final InterfaceC1340790kt0 LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1341160ktb
    public final void LIZJ(boolean z) {
        this.LIZ.setCollectStatus(z ? 1 : 0);
    }

    @Override // X.InterfaceC1341160ktb
    public final void LIZ(long j) {
        AwemeStatistics statistics = this.LIZ.getStatistics();
        if (statistics != null) {
            statistics.setCollectCount(j);
        }
    }

    public C1341130ktY(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
        this.LIZIZ = new C1341050ktQ(aweme);
    }
}
