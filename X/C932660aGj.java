package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveChannelFrequencyControlSetting;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aGj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932660aGj extends AbstractC932620aGf {
    public final long LIZLLL;
    public final int LJ;

    public C932660aGj() {
        super("repo_key_live_channel_slide_up_gesture");
        this.LIZLLL = LiveChannelFrequencyControlSetting.LIZ().LIZ() * 1000;
        this.LJ = LiveChannelFrequencyControlSetting.LIZ().LJFF();
    }

    public final boolean LIZJ(String uid) {
        int iLJFF;
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (!LJ(uid)) {
            return false;
        }
        C932640aGh c932640aGhLIZ = LIZ(uid);
        if (c932640aGhLIZ != null) {
            iLJFF = c932640aGhLIZ.LJFF();
        } else {
            iLJFF = 0;
        }
        if (iLJFF >= this.LJ) {
            return false;
        }
        return true;
    }

    public final boolean LJ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        C932640aGh c932640aGhLIZ = LIZ(uid);
        if (c932640aGhLIZ == null || System.currentTimeMillis() - c932640aGhLIZ.LIZJ() >= this.LIZLLL) {
            return true;
        }
        return false;
    }

    public final void LIZLLL(String uid) {
        int iLJFF;
        Intrinsics.checkNotNullParameter(uid, "uid");
        C932640aGh c932640aGhLIZ = LIZ(uid);
        if (c932640aGhLIZ != null) {
            iLJFF = c932640aGhLIZ.LJFF();
        } else {
            iLJFF = 0;
        }
        LIZIZ(uid, new C932640aGh(iLJFF + 1, SystemClock.elapsedRealtime(), -1L, 0));
    }
}
