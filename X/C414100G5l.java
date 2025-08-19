package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414100G5l implements InterfaceC1341160ktb<C414090G5k> {
    public final Aweme LIZ;
    public final C414090G5k LIZIZ;

    @Override // X.InterfaceC1341160ktb
    public final InterfaceC1340790kt0 LIZIZ() {
        return this.LIZIZ;
    }

    public C414100G5l(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
        this.LIZIZ = new C414090G5k(aweme);
    }

    @Override // X.InterfaceC1341160ktb
    public final void LIZ(long j) {
        AlbumInfoStruct albumInfoStruct;
        AwemeStatistics statistics = this.LIZ.getStatistics();
        if (statistics != null) {
            statistics.setCollectCount(j);
        }
        LVideoBriefStruct lVideoBriefStruct = this.LIZ.lvideoBrief;
        if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
            albumInfoStruct.collectCount = j;
        }
    }

    @Override // X.InterfaceC1341160ktb
    public final void LIZJ(boolean z) {
        AlbumInfoStruct albumInfoStruct;
        this.LIZ.setCollectStatus(z ? 1 : 0);
        Aweme aweme = this.LIZ;
        LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
        if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
            albumInfoStruct.isCollect = aweme.getCollectStatus();
        }
    }
}
