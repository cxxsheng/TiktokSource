package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.specact.xtab.downgrade.XTabPageDowngradeDetector;

/* renamed from: X.0UMW, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UMW {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[XTabPageDowngradeDetector.State.values().length];
        try {
            iArr[XTabPageDowngradeDetector.State.DOWNGRADE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.xt.con.FlowerBulletCampaignView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
