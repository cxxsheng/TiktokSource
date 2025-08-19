package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.10YG, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10YG {
    public static final String LIZ(User user) {
        if (C19315810an.LJFF(user)) {
            return "0";
        }
        if (C19315810an.LIZLLL(user)) {
            return ProfileManager.VERSION;
        }
        if (C19315810an.LIZJ(user)) {
            return "2";
        }
        if (!C19315810an.LJIIIIZZ(user)) {
            return "0";
        }
        return "4";
    }
}
