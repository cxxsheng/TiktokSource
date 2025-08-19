package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabV2RevisitOperateFrequencySetting;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aGg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932630aGg extends AbstractC932620aGf {
    public final long LIZLLL;
    public final long LJ;

    public C932630aGg() {
        super("repo_key_live_channel_revisit_area_unfold_v2");
        C932240aG3 c932240aG3LIZ = LiveTabV2RevisitOperateFrequencySetting.LIZ();
        long j = 1000;
        this.LIZLLL = c932240aG3LIZ.LJFF() * 24 * 3600 * j;
        this.LJ = c932240aG3LIZ.LJ() * 24 * 3600 * j;
    }

    public final void LIZLLL(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        C932640aGh c932640aGhLIZ = LIZ(uid);
        if (c932640aGhLIZ == null) {
            c932640aGhLIZ = new C932640aGh(-1, SystemClock.elapsedRealtime(), -1L, 0);
        }
        if (c932640aGhLIZ.LJ() != 1) {
            LIZIZ(uid, C932640aGh.LIZ(c932640aGhLIZ, 0L, 1, 7));
        }
    }

    public final boolean LIZJ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        C932640aGh c932640aGhLIZ = LIZ(uid);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c932640aGhLIZ == null) {
            LIZIZ(uid, new C932640aGh(-1, jCurrentTimeMillis, jCurrentTimeMillis, 0));
            return true;
        }
        if (jCurrentTimeMillis - c932640aGhLIZ.LIZIZ() >= this.LJ) {
            LIZIZ(uid, new C932640aGh(-1, jCurrentTimeMillis, jCurrentTimeMillis, 0));
            return true;
        }
        if (jCurrentTimeMillis - c932640aGhLIZ.LIZJ() < this.LIZLLL) {
            LIZIZ(uid, C932640aGh.LIZ(c932640aGhLIZ, jCurrentTimeMillis, 0, 13));
            if (c932640aGhLIZ.LJ() > 0) {
                return true;
            }
            return false;
        }
        LIZIZ(uid, C932640aGh.LIZ(c932640aGhLIZ, jCurrentTimeMillis, 0, 5));
        return true;
    }
}
