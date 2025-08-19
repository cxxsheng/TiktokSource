package X;

import X.InterfaceC2375221Hrh;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ChronoUnit;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;

/* renamed from: X.1Hrk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final /* synthetic */ class C2375251Hrk<D extends InterfaceC2375221Hrh> {
    public static long LJI(InterfaceC2375231Hri interfaceC2375231Hri) {
        return ((interfaceC2375231Hri.toLocalDate().toEpochDay() * 86400) + interfaceC2375231Hri.toLocalTime().toSecondOfDay()) - interfaceC2375231Hri.getOffset().getTotalSeconds();
    }

    public static int LIZIZ(InterfaceC2375231Hri interfaceC2375231Hri, InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            int i = C2375261Hrl.LIZ[((ChronoField) interfaceC2375211Hrg).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return interfaceC2375231Hri.toLocalDateTime().get(interfaceC2375211Hrg);
                }
                return interfaceC2375231Hri.getOffset().getTotalSeconds();
            }
            throw new UnsupportedTemporalTypeException("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
        }
        return C2375201Hrf.LIZ(interfaceC2375231Hri, interfaceC2375211Hrg);
    }

    public static boolean LIZJ(InterfaceC2375231Hri interfaceC2375231Hri, InterfaceC2375231Hri interfaceC2375231Hri2) {
        long epochSecond = interfaceC2375231Hri.toEpochSecond();
        long epochSecond2 = interfaceC2375231Hri2.toEpochSecond();
        if (epochSecond <= epochSecond2) {
            if (epochSecond == epochSecond2 && interfaceC2375231Hri.toLocalTime().getNano() > interfaceC2375231Hri2.toLocalTime().getNano()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(InterfaceC2375231Hri interfaceC2375231Hri, InterfaceC2375231Hri interfaceC2375231Hri2) {
        long epochSecond = interfaceC2375231Hri.toEpochSecond();
        long epochSecond2 = interfaceC2375231Hri2.toEpochSecond();
        if (epochSecond >= epochSecond2) {
            if (epochSecond == epochSecond2 && interfaceC2375231Hri.toLocalTime().getNano() < interfaceC2375231Hri2.toLocalTime().getNano()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean LJ(InterfaceC2375231Hri interfaceC2375231Hri, InterfaceC2375231Hri interfaceC2375231Hri2) {
        if (interfaceC2375231Hri.toEpochSecond() == interfaceC2375231Hri2.toEpochSecond() && interfaceC2375231Hri.toLocalTime().getNano() == interfaceC2375231Hri2.toLocalTime().getNano()) {
            return true;
        }
        return false;
    }

    public static Object LJFF(InterfaceC2375231Hri interfaceC2375231Hri, InterfaceC2374941HrF interfaceC2374941HrF) {
        if (interfaceC2374941HrF != C2375101HrV.LJ && interfaceC2374941HrF != C2375101HrV.LIZ) {
            if (interfaceC2374941HrF == C2375101HrV.LIZLLL) {
                return interfaceC2375231Hri.getOffset();
            }
            if (interfaceC2374941HrF == C2375101HrV.LJI) {
                return interfaceC2375231Hri.toLocalTime();
            }
            if (interfaceC2374941HrF == C2375101HrV.LIZIZ) {
                return interfaceC2375231Hri.getChronology();
            }
            if (interfaceC2374941HrF == C2375101HrV.LIZJ) {
                return ChronoUnit.NANOS;
            }
            return interfaceC2374941HrF.LIZ(interfaceC2375231Hri);
        }
        return interfaceC2375231Hri.getZone();
    }

    public static int LIZ(InterfaceC2375231Hri interfaceC2375231Hri, InterfaceC2375231Hri interfaceC2375231Hri2) {
        int iCompare = Long.compare(interfaceC2375231Hri.toEpochSecond(), interfaceC2375231Hri2.toEpochSecond());
        if (iCompare == 0) {
            int nano = interfaceC2375231Hri.toLocalTime().getNano() - interfaceC2375231Hri2.toLocalTime().getNano();
            if (nano == 0) {
                int iCompareTo = interfaceC2375231Hri.toLocalDateTime().compareTo(interfaceC2375231Hri2.toLocalDateTime());
                if (iCompareTo == 0) {
                    int iCompareTo2 = interfaceC2375231Hri.getZone().getId().compareTo(interfaceC2375231Hri2.getZone().getId());
                    if (iCompareTo2 == 0) {
                        return interfaceC2375231Hri.getChronology().compareTo(interfaceC2375231Hri2.getChronology());
                    }
                    return iCompareTo2;
                }
                return iCompareTo;
            }
            return nano;
        }
        return iCompare;
    }
}
