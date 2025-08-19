package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.socialnotice.expriment.HighFansMultiTabsNoticePageExp;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.1CiR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242081CiR {
    public final Set<String> LIZ = SetsKt__SetsKt.mutableSetOf("personal_homepage_notification_page", "message");

    public static boolean LIZ(Bundle bundle) {
        if (!bundle.getBoolean("push", false) || C018M.LIZ != 1) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(Bundle bundle) {
        C1CYX.LIZ.getClass();
        if (C1CYX.LIZIZ) {
            if (!HighFansMultiTabsNoticePageExp.LIZ() || C20280414Gx.LIZIZ(-1, "is_force_single_mode", bundle) == 1) {
                return false;
            }
            return true;
        }
        return HighFansMultiTabsNoticePageExp.LIZ();
    }
}
