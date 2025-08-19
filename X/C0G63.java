package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G63, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G63 implements InterfaceC1341160ktb<C0G0A> {
    public final Aweme LIZ;
    public final C0G0A LIZIZ;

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

    public C0G63(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
        this.LIZIZ = new C0G0A(aweme);
    }
}
