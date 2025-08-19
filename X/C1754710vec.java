package X;

import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.message2.settings.IMMessageTabFansCountSettings;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0vec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754710vec {
    public static final /* synthetic */ C1754710vec LIZ = new C1754710vec();
    public static final int LIZIZ = ((Number) IMMessageTabFansCountSettings.LIZ.getValue()).intValue();

    @JvmStatic
    public static boolean LIZ(int i) {
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        int i2 = c1754050vdYLJ.LIZ.getInt("key_max_follower_count", 0);
        User userLIZIZ = C0FQE.LIZIZ();
        AhaUtil.Companion.getClass();
        if (C536350Kty.LIZ(Long.toString(C1754050vdY.LJFF), userLIZIZ.getUid())) {
            int iMax = Math.max(Math.max(i2, userLIZIZ.getFollowerCount()), userLIZIZ.getMaxFansCount());
            if (iMax > i2) {
                c1754050vdYLJ.LIZ.storeInt("key_max_follower_count", iMax);
            }
            i2 = iMax;
        }
        if (i2 < i) {
            return false;
        }
        return true;
    }
}
