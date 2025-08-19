package X;

import com.ss.ugc.aweme.LabelCandidate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Fk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20276514Fk {
    public static final boolean LIZ(LabelCandidate labelCandidate) {
        if (labelCandidate != null && Intrinsics.areEqual("daily_recommend", labelCandidate.businessId)) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(LabelCandidate labelCandidate) {
        if (labelCandidate != null && Intrinsics.areEqual("weekly_recommend", labelCandidate.businessId)) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(LabelCandidate labelCandidate) {
        if (labelCandidate != null) {
            if (Intrinsics.areEqual("daily_recommend", labelCandidate.businessId) || Intrinsics.areEqual("weekly_recommend", labelCandidate.businessId)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
