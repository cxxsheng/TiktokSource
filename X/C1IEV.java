package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.EpisodeHighlight;
import com.ss.ugc.aweme.LVideoAdChargeInfo;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.1IEV, reason: invalid class name */
/* loaded from: classes49.dex */
public abstract class C1IEV implements InterfaceC1366030lXi {
    public Aweme aweme;

    @Override // X.InterfaceC1366030lXi
    public final Aweme LJII() {
        return this.aweme;
    }

    public final Aweme LJIIIZ() {
        return this.aweme;
    }

    @Override // X.InterfaceC1366030lXi, com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
    public final Pair<Integer, Integer> LIZ() {
        return C1IEU.LJII(this);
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

    @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
    public final boolean LJI() {
        Integer num;
        Pair<Integer, Integer> pairLJII;
        LVideoAdChargeInfo lVideoAdChargeInfo;
        Aweme aweme = this.aweme;
        if (aweme == null || (num = aweme.duration) == null || num.intValue() <= 60000) {
            return false;
        }
        if ((C1693080u3D.LJIIJ(aweme) && ((lVideoAdChargeInfo = aweme.lvideoAdChargeConfig) == null || lVideoAdChargeInfo.unlockType != 1)) || MusicCardExtKt.LIZIZ(aweme) || (pairLJII = C1IEU.LJII(this)) == null || pairLJII.getFirst().intValue() <= 0 || pairLJII.getSecond().intValue() <= 0) {
            return false;
        }
        return true;
    }

    public C1IEV(Aweme aweme) {
        this.aweme = aweme;
    }
}
