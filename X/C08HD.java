package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.experiment.ViewPagerSyncFrameStateOptFlagV2;

@ABKey("feed_sync_frame_state_opt_exp_2")
/* renamed from: X.08HD, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08HD {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final int LIZLLL;

    static {
        boolean z;
        boolean z2;
        boolean z3 = false;
        int i = Keva.getRepo("ab_repo_cold_boot").getInt("feed_sync_frame_state_ab_2", 0);
        int value = ViewPagerSyncFrameStateOptFlagV2.DrawChildEnable.getValue();
        if ((i & value) == value) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        int value2 = ViewPagerSyncFrameStateOptFlagV2.AfterIndexEnable.getValue();
        if ((i & value2) == value2) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZIZ = z2;
        int value3 = ViewPagerSyncFrameStateOptFlagV2.SimpleVersionEnable.getValue();
        if ((i & value3) == value3) {
            z3 = true;
        }
        LIZJ = z3;
        LIZLLL = (i >> 4) & 65535;
    }
}
