package X;

import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveChannelFrequencyControlSetting;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabV2RevisitOperateFrequencySetting;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aGe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932610aGe extends AbstractC932620aGf {
    public final long LIZLLL;

    public C932610aGe() {
        long jLIZ;
        long j;
        super("repo_key_live_channel_feed_up");
        if (LiveTabV2RevisitOperateFrequencySetting.LIZ().LIZ()) {
            jLIZ = LiveTabV2RevisitOperateFrequencySetting.LIZ().LIZJ() * 60;
            j = 1000;
        } else {
            jLIZ = LiveChannelFrequencyControlSetting.LIZ().LIZ();
            j = 1000;
        }
        this.LIZLLL = jLIZ * j;
    }

    public final boolean LIZJ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return LJ(uid);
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
        LIZIZ(uid, new C932640aGh(iLJFF + 1, System.currentTimeMillis(), -1L, 0));
    }
}
