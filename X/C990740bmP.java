package X;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bmP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990740bmP {
    public static final boolean LIZ(C990730bmO c990730bmO, C02H3 c02h3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<Long> list = c02h3.LIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            long jLongValue = ((Number) obj).longValue();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(jLongValue);
            Intrinsics.checkNotNull(calendar);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(jCurrentTimeMillis);
            Intrinsics.checkNotNull(calendar2);
            calendar2.set(11, 0);
            calendar2.set(12, 0);
            calendar2.set(13, 0);
            calendar2.set(14, 0);
            if (((int) ((calendar2.getTimeInMillis() - calendar.getTimeInMillis()) / 86400000)) < c990730bmO.LIZ()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() < c990730bmO.LIZIZ()) {
            return false;
        }
        return true;
    }
}
