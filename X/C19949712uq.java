package X;

import java.util.Calendar;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.JvmStatic;

/* renamed from: X.12uq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19949712uq {
    @JvmStatic
    public static C19949912us LIZ() {
        ConcurrentLinkedDeque<C19949912us> concurrentLinkedDeque = C19949912us.LIZJ;
        if (!concurrentLinkedDeque.isEmpty()) {
            return concurrentLinkedDeque.getFirst();
        }
        return null;
    }

    @JvmStatic
    public static void LIZIZ() {
        long jLongValue;
        Long l;
        if (!C19949912us.LJ) {
            C19949912us c19949912us = new C19949912us();
            long jCurrentTimeMillis = System.currentTimeMillis();
            C19949912us.LIZLLL = jCurrentTimeMillis;
            c19949912us.LJI("square_enter_time", Long.valueOf(jCurrentTimeMillis), false);
            c19949912us.LJI("square_enter_hour", Integer.valueOf(Calendar.getInstance().get(11)), false);
            C19949912us c19949912usLIZ = LIZ();
            if (c19949912usLIZ == null) {
                c19949912us.LJI("square_enter_gap", -1, false);
            } else {
                Object objLIZLLL = c19949912usLIZ.LIZLLL("square_exit_time");
                if ((objLIZLLL instanceof Long) && (l = (Long) objLIZLLL) != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = C19949912us.LIZLLL + 1;
                }
                c19949912us.LJI("square_enter_gap", Long.valueOf(C19949912us.LIZLLL - jLongValue), false);
            }
            C19949912us.LIZJ.addFirst(c19949912us);
            C19949912us.LJ = true;
        }
    }
}
