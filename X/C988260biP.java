package X;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0biP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988260biP {
    @JvmStatic
    public static String LIZ(C1690660tzJ c1690660tzJ) {
        Integer numValueOf;
        if (c1690660tzJ != null && (numValueOf = Integer.valueOf(c1690660tzJ.LIZ)) != null) {
            if (numValueOf.intValue() == 1) {
                return LiveAudienceAvatarConfig.DEFAULT;
            }
            if (numValueOf.intValue() == 3) {
                return "top_tab";
            }
            if (numValueOf.intValue() == 4) {
                return "bottom_tab";
            }
            if (numValueOf.intValue() == 2) {
                return "profile";
            }
            if (numValueOf.intValue() == 6) {
                return "side_bar";
            }
            if (numValueOf.intValue() == 5) {
                return "xtab_inner";
            }
            return "other";
        }
        return "other";
    }
}
