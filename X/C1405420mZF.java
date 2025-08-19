package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.closefriends.CloseUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.0mZF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405420mZF {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(C1405370mZA c1405370mZA) {
        if (!C1405010mYa.LIZ(c1405370mZA.LIZ) && !TextUtils.equals(c1405370mZA.LIZ, "personal_homepage_tab") && !CloseUtils.LJ(c1405370mZA.LIZ)) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return 0;
    }
}
