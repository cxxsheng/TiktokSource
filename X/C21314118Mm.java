package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.experiment.ViewPagerSyncFrameStateOptFlag;

@ABKey("feed_sync_frame_state_opt_exp")
/* renamed from: X.18Mm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21314118Mm {
    public static final int LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;
    public static final boolean LJI;

    static {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        new C21314118Mm();
        boolean z6 = false;
        int i = Keva.getRepo("ab_repo_cold_boot").getInt("feed_sync_frame_state_ab", 0);
        LIZ = i;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        int value = ViewPagerSyncFrameStateOptFlag.InflateReplace.getValue();
        if ((i & value) == value) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZJ = z2;
        ViewPagerSyncFrameStateOptFlag viewPagerSyncFrameStateOptFlag = ViewPagerSyncFrameStateOptFlag.VisibleFlag;
        int value2 = viewPagerSyncFrameStateOptFlag.getValue();
        if ((i & value2) == value2) {
            z3 = true;
        } else {
            z3 = false;
        }
        LIZLLL = z3;
        ViewPagerSyncFrameStateOptFlag viewPagerSyncFrameStateOptFlag2 = ViewPagerSyncFrameStateOptFlag.ReflectChangeVisible;
        int value3 = viewPagerSyncFrameStateOptFlag2.getValue();
        if ((i & value3) == value3) {
            z4 = true;
        } else {
            z4 = false;
        }
        LJ = z4;
        int value4 = ViewPagerSyncFrameStateOptFlag.DmtEnable.getValue();
        if ((i & value4) == value4) {
            z5 = true;
        } else {
            z5 = false;
        }
        LJFF = z5;
        int value5 = ViewPagerSyncFrameStateOptFlag.VerticalEnable.getValue();
        if ((i & value5) == value5) {
            z6 = true;
        }
        LJI = z6;
        if (!C08HD.LIZ) {
            ViewPagerSyncFrameStateOptFlag viewPagerSyncFrameStateOptFlag3 = ViewPagerSyncFrameStateOptFlag.Enable;
            viewPagerSyncFrameStateOptFlag3.getValue();
            viewPagerSyncFrameStateOptFlag.getValue();
            viewPagerSyncFrameStateOptFlag2.getValue();
            viewPagerSyncFrameStateOptFlag3.getValue();
        }
    }
}
