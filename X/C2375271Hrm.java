package X;

import X.InterfaceC2375221Hrh;
import bytedance.jvm.time.ZoneOffset;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ChronoUnit;
import java.util.Objects;

/* renamed from: X.1Hrm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final /* synthetic */ class C2375271Hrm<D extends InterfaceC2375221Hrh> {
    public static InterfaceC2375371Hrw LIZ(InterfaceC2375241Hrj interfaceC2375241Hrj, InterfaceC2375371Hrw interfaceC2375371Hrw) {
        return interfaceC2375371Hrw.with(ChronoField.EPOCH_DAY, interfaceC2375241Hrj.toLocalDate().toEpochDay()).with(ChronoField.NANO_OF_DAY, interfaceC2375241Hrj.toLocalTime().toNanoOfDay());
    }

    public static int LIZIZ(InterfaceC2375241Hrj interfaceC2375241Hrj, InterfaceC2375241Hrj interfaceC2375241Hrj2) {
        int iCompareTo = interfaceC2375241Hrj.toLocalDate().compareTo(interfaceC2375241Hrj2.toLocalDate());
        if (iCompareTo == 0) {
            int iCompareTo2 = interfaceC2375241Hrj.toLocalTime().compareTo(interfaceC2375241Hrj2.toLocalTime());
            if (iCompareTo2 == 0) {
                return interfaceC2375241Hrj.getChronology().compareTo(interfaceC2375241Hrj2.getChronology());
            }
            return iCompareTo2;
        }
        return iCompareTo;
    }

    public static boolean LIZJ(InterfaceC2375241Hrj interfaceC2375241Hrj, InterfaceC2375241Hrj interfaceC2375241Hrj2) {
        long epochDay = interfaceC2375241Hrj.toLocalDate().toEpochDay();
        long epochDay2 = interfaceC2375241Hrj2.toLocalDate().toEpochDay();
        if (epochDay <= epochDay2) {
            if (epochDay == epochDay2 && interfaceC2375241Hrj.toLocalTime().toNanoOfDay() > interfaceC2375241Hrj2.toLocalTime().toNanoOfDay()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(InterfaceC2375241Hrj interfaceC2375241Hrj, InterfaceC2375241Hrj interfaceC2375241Hrj2) {
        long epochDay = interfaceC2375241Hrj.toLocalDate().toEpochDay();
        long epochDay2 = interfaceC2375241Hrj2.toLocalDate().toEpochDay();
        if (epochDay >= epochDay2) {
            if (epochDay == epochDay2 && interfaceC2375241Hrj.toLocalTime().toNanoOfDay() < interfaceC2375241Hrj2.toLocalTime().toNanoOfDay()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean LJ(InterfaceC2375241Hrj interfaceC2375241Hrj, InterfaceC2375241Hrj interfaceC2375241Hrj2) {
        if (interfaceC2375241Hrj.toLocalTime().toNanoOfDay() == interfaceC2375241Hrj2.toLocalTime().toNanoOfDay() && interfaceC2375241Hrj.toLocalDate().toEpochDay() == interfaceC2375241Hrj2.toLocalDate().toEpochDay()) {
            return true;
        }
        return false;
    }

    public static Object LJFF(InterfaceC2375241Hrj interfaceC2375241Hrj, InterfaceC2374941HrF interfaceC2374941HrF) {
        if (interfaceC2374941HrF != C2375101HrV.LIZ && interfaceC2374941HrF != C2375101HrV.LJ && interfaceC2374941HrF != C2375101HrV.LIZLLL) {
            if (interfaceC2374941HrF == C2375101HrV.LJI) {
                return interfaceC2375241Hrj.toLocalTime();
            }
            if (interfaceC2374941HrF == C2375101HrV.LIZIZ) {
                return interfaceC2375241Hrj.getChronology();
            }
            if (interfaceC2374941HrF == C2375101HrV.LIZJ) {
                return ChronoUnit.NANOS;
            }
            return interfaceC2374941HrF.LIZ(interfaceC2375241Hrj);
        }
        return null;
    }

    public static long LJI(InterfaceC2375241Hrj interfaceC2375241Hrj, ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        return ((interfaceC2375241Hrj.toLocalDate().toEpochDay() * 86400) + interfaceC2375241Hrj.toLocalTime().toSecondOfDay()) - zoneOffset.getTotalSeconds();
    }
}
