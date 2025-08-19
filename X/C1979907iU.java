package X;

import com.ss.android.ugc.aweme.main.guide.IFollowTabBubbleGuideHelper;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.07iU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1979907iU implements IFollowTabBubbleGuideHelper {
    public static final C1979907iU LIZ = new C1979907iU();
    public static boolean LIZIZ = true;
    public static User LIZJ;

    @Override // com.ss.android.ugc.aweme.main.guide.IFollowTabBubbleGuideHelper
    public final String LIZ() {
        if (!LIZIZ) {
            return "";
        }
        LIZIZ = false;
        if (System.currentTimeMillis() - 0 >= 60000) {
            return "";
        }
        User user = LIZJ;
        if (user != null) {
            return user.getUid();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.main.guide.IFollowTabBubbleGuideHelper
    public final void setUser(User user) {
        LIZJ = user;
    }
}
