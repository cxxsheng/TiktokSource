package X;

import com.ss.android.ugc.aweme.feed.exp.FamiliarFirstRequestOnlyPushOpt;
import com.ss.android.ugc.aweme.feed.exp.FamiliarFirstRequestOpt;
import com.ss.android.ugc.aweme.feed.exp.FamiliarFirstRequestWithoutPushExp;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType;
import kotlin.Lazy;

/* renamed from: X.0cdR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023620cdR {
    public static final boolean LIZ(FamiliarFeedStashType familiarFeedStashType, boolean z) {
        int i;
        Lazy lazy = FamiliarFirstRequestOpt.LIZ;
        if (familiarFeedStashType == null) {
            i = -1;
        } else {
            i = C1023610cdQ.LIZ[familiarFeedStashType.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3 || ((Number) FamiliarFirstRequestOpt.LIZ.getValue()).intValue() != 2) {
                    return false;
                }
            } else if (((Number) FamiliarFirstRequestOpt.LIZ.getValue()).intValue() == 0) {
                return false;
            }
        } else if (((Number) FamiliarFirstRequestOpt.LIZ.getValue()).intValue() == 0) {
            return false;
        }
        if (((Boolean) FamiliarFirstRequestOnlyPushOpt.LIZ.getValue()).booleanValue() && !z) {
            return false;
        }
        if (((Boolean) FamiliarFirstRequestWithoutPushExp.LIZ.getValue()).booleanValue() && z) {
            return false;
        }
        return true;
    }
}
