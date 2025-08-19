package X;

import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ChronoUnit;

/* renamed from: X.1HsD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final /* synthetic */ class C2375541HsD {
    public static boolean LJFF(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        return interfaceC2375221Hrh.getChronology().isLeapYear(interfaceC2375221Hrh.getLong(ChronoField.YEAR));
    }

    public static InterfaceC2375371Hrw LIZ(InterfaceC2375221Hrh interfaceC2375221Hrh, InterfaceC2375371Hrw interfaceC2375371Hrw) {
        return interfaceC2375371Hrw.with(ChronoField.EPOCH_DAY, interfaceC2375221Hrh.toEpochDay());
    }

    public static boolean LIZJ(InterfaceC2375221Hrh interfaceC2375221Hrh, InterfaceC2375221Hrh interfaceC2375221Hrh2) {
        if (interfaceC2375221Hrh.toEpochDay() > interfaceC2375221Hrh2.toEpochDay()) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(InterfaceC2375221Hrh interfaceC2375221Hrh, InterfaceC2375221Hrh interfaceC2375221Hrh2) {
        if (interfaceC2375221Hrh.toEpochDay() < interfaceC2375221Hrh2.toEpochDay()) {
            return true;
        }
        return false;
    }

    public static boolean LJ(InterfaceC2375221Hrh interfaceC2375221Hrh, InterfaceC2375221Hrh interfaceC2375221Hrh2) {
        if (interfaceC2375221Hrh.toEpochDay() == interfaceC2375221Hrh2.toEpochDay()) {
            return true;
        }
        return false;
    }

    public static int LIZIZ(InterfaceC2375221Hrh interfaceC2375221Hrh, InterfaceC2375221Hrh interfaceC2375221Hrh2) {
        int iCompare = Long.compare(interfaceC2375221Hrh.toEpochDay(), interfaceC2375221Hrh2.toEpochDay());
        if (iCompare == 0) {
            return interfaceC2375221Hrh.getChronology().compareTo(interfaceC2375221Hrh2.getChronology());
        }
        return iCompare;
    }

    public static boolean LJI(InterfaceC2375221Hrh interfaceC2375221Hrh, InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            return interfaceC2375211Hrg.isDateBased();
        }
        if (interfaceC2375211Hrg != null && interfaceC2375211Hrg.isSupportedBy(interfaceC2375221Hrh)) {
            return true;
        }
        return false;
    }

    public static boolean LJII(InterfaceC2375221Hrh interfaceC2375221Hrh, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            return interfaceC2375501Hs9.isDateBased();
        }
        if (interfaceC2375501Hs9 != null && interfaceC2375501Hs9.isSupportedBy(interfaceC2375221Hrh)) {
            return true;
        }
        return false;
    }

    public static Object LJIIIIZZ(InterfaceC2375221Hrh interfaceC2375221Hrh, InterfaceC2374941HrF interfaceC2374941HrF) {
        if (interfaceC2374941HrF == C2375101HrV.LIZ || interfaceC2374941HrF == C2375101HrV.LJ || interfaceC2374941HrF == C2375101HrV.LIZLLL || interfaceC2374941HrF == C2375101HrV.LJI) {
            return null;
        }
        if (interfaceC2374941HrF == C2375101HrV.LIZIZ) {
            return interfaceC2375221Hrh.getChronology();
        }
        if (interfaceC2374941HrF == C2375101HrV.LIZJ) {
            return ChronoUnit.DAYS;
        }
        return interfaceC2374941HrF.LIZ(interfaceC2375221Hrh);
    }
}
