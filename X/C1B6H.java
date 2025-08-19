package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.FirstScreenCoverDisplayManager;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1B6H, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B6H {
    public final int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final Set<Aweme> LIZLLL;
    public final Map<Aweme, C1B6I> LJ;
    public final Set<String> LJFF;
    public int LJI;
    public int LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public boolean LJIIL;
    public FirstScreenCoverDisplayManager.StopRecordType LJIILIIL;
    public boolean LJIILJJIL;

    public final void LIZ() {
        if (this.LJIILJJIL) {
            return;
        }
        this.LJIILJJIL = true;
        this.LIZLLL.clear();
        ((LinkedHashMap) this.LJ).clear();
        this.LJFF.clear();
    }

    public /* synthetic */ C1B6H(boolean z) {
        this(0, z, true);
    }

    public C1B6H(int i, boolean z, boolean z2) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = new LinkedHashSet();
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashSet();
        this.LJIIIIZZ = -1L;
        this.LJIIIZ = -1L;
        this.LJIIJ = -1L;
        this.LJIIJJI = -1L;
        this.LJIILIIL = FirstScreenCoverDisplayManager.StopRecordType.Unknown;
    }
}
