package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveChannelFrequencyControlSetting;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aGl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932680aGl extends AbstractC932620aGf {
    public final long LIZLLL;

    public C932680aGl() {
        super("repo_key_live_channel_revisit_area_unfold");
        this.LIZLLL = LiveChannelFrequencyControlSetting.LIZ().LJI() * 1000;
    }

    public final boolean LIZJ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        C932640aGh c932640aGhLIZ = LIZ(uid);
        if (c932640aGhLIZ == null || SystemClock.elapsedRealtime() - c932640aGhLIZ.LIZJ() >= this.LIZLLL) {
            return true;
        }
        return false;
    }
}
