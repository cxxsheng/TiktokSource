package X;

import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentTrailTimeThresholdType;

/* renamed from: X.0m9D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389280m9D {
    public static final long LIZ(C1389270m9C c1389270m9C, Long l) {
        long jLongValue;
        if (c1389270m9C != null && l != null) {
            l.longValue();
            int iLIZIZ = c1389270m9C.LIZIZ();
            if (iLIZIZ == PaymentTrailTimeThresholdType.ABSOULTE.getType()) {
                jLongValue = c1389270m9C.LIZJ() * 1000;
            } else if (iLIZIZ == PaymentTrailTimeThresholdType.PRECENT.getType()) {
                jLongValue = (l.longValue() * c1389270m9C.LIZJ()) / 100;
            }
            if (jLongValue > 0) {
                return jLongValue;
            }
        }
        return 0L;
    }
}
