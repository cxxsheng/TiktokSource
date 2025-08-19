package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;

/* renamed from: X.0bpG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C992510bpG {
    public static final NearbyFeedStyle LIZ(int i) {
        try {
            return NearbyFeedStyle.values()[i];
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con.com.fee41.nea97", "gneafesty", "java/lang/Exception", ProfileManager.VERSION);
            return NearbyFeedStyle.FULL;
        }
    }
}
