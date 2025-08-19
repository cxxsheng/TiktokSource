package X;

import com.ss.android.ugc.aweme.tools.infini.exit.v2.EditPageBackBubbleLogicUnified;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.EditPageBackBubbleLogicUnifiedQuickShootStayTimeSecond;

/* renamed from: X.12nd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19905012nd {
    public static final boolean LIZ(long j, boolean z) {
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (z) {
            if (EditPageBackBubbleLogicUnified.LIZ()) {
                jLongValue = ((Number) EditPageBackBubbleLogicUnifiedQuickShootStayTimeSecond.LIZ.getValue()).longValue() * 1000;
            } else {
                jLongValue = 1000;
            }
            if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > jLongValue) {
                return true;
            }
        }
        boolean z2 = false;
        if (C207400kH.LIZ() == 0) {
            return false;
        }
        if (jCurrentTimeMillis < 0 || (C207400kH.LIZ() != 0 && (C207400kH.LIZ() == -1 || jCurrentTimeMillis < C207400kH.LIZ() * 1000))) {
            z2 = true;
        }
        return !z2;
    }
}
