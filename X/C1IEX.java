package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.EpisodeHighlight;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.1IEX, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IEX implements InterfaceC1366030lXi {
    public final /* synthetic */ InterfaceC1686320tsJ LIZ;

    @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
    public final C2327008xN LIZJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
    public final boolean LJI() {
        return true;
    }

    @Override // X.InterfaceC1366030lXi, com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
    public final Pair<Integer, Integer> LIZ() {
        return C1IEU.LJII(this);
    }

    @Override // X.InterfaceC1366030lXi
    public final long LIZIZ() {
        return C1IEU.LJFF(this);
    }

    @Override // X.InterfaceC1366030lXi
    public final long LIZLLL() {
        return C1IEU.LJ(this);
    }

    @Override // X.InterfaceC1366030lXi
    public final List<EpisodeHighlight> LJ() {
        return C1IEU.LIZLLL(this);
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
    public final boolean LJFF() {
        return C1IEU.LJI(this);
    }

    @Override // X.InterfaceC1366030lXi
    public final List<ChapterInfo> LJIIIIZZ() {
        return C1IEU.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
    public final long duration() {
        return C1IEU.LIZIZ(this);
    }

    @Override // X.InterfaceC1366030lXi, com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
    public final String getSourceId() {
        return C1IEU.LIZJ(this);
    }

    @Override // X.InterfaceC1366030lXi
    public final Aweme LJII() {
        return this.LIZ.getAwemeInfo().LIZ;
    }

    public C1IEX(InterfaceC1686320tsJ interfaceC1686320tsJ) {
        this.LIZ = interfaceC1686320tsJ;
    }
}
