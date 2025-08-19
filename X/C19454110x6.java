package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10x6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19454110x6 {
    public final HashMap<String, C19454510xA> LIZ = new HashMap<>();
    public final String LIZIZ = "following_tab";
    public final String LIZJ = "follower_tab";

    public final C19454510xA LIZIZ(String str) {
        C19454510xA c19454510xA = this.LIZ.get(str);
        if (c19454510xA == null) {
            C19454510xA c19454510xA2 = new C19454510xA();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c19454510xA2.LIZIZ = str;
            this.LIZ.put(str, c19454510xA2);
            return c19454510xA2;
        }
        return c19454510xA;
    }

    public final void LIZ(Integer num, boolean z, String str, boolean z2) {
        String str2;
        if (str == null) {
            return;
        }
        if (z) {
            str2 = this.LIZIZ;
        } else {
            str2 = this.LIZJ;
        }
        C19454510xA c19454510xALIZIZ = LIZIZ(str2);
        c19454510xALIZIZ.LIZ = true;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c19454510xALIZIZ.LIZIZ = str2;
        c19454510xALIZIZ.LIZJ = z2;
        c19454510xALIZIZ.LJIIIZ = str;
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        c19454510xALIZIZ.LJIIIIZZ = curUserId;
        c19454510xALIZIZ.LJIIJ = System.currentTimeMillis();
        int iIntValue = 0;
        if (z) {
            if (num != null) {
                iIntValue = num.intValue();
            }
            c19454510xALIZIZ.LJ = iIntValue;
        } else {
            if (num != null) {
                iIntValue = num.intValue();
            }
            c19454510xALIZIZ.LJFF = iIntValue;
        }
    }
}
