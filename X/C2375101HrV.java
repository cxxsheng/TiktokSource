package X;

import bytedance.jvm.time.LocalDate;
import bytedance.jvm.time.LocalTime;
import bytedance.jvm.time.ZoneId;
import bytedance.jvm.time.ZoneOffset;
import bytedance.jvm.time.temporal.ChronoField;

/* renamed from: X.1HrV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2375101HrV {
    public static final C2375141HrZ LIZ = new InterfaceC2374941HrF<ZoneId>() { // from class: X.1HrZ
        public final String toString() {
            return "ZoneId";
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [bytedance.jvm.time.ZoneId, java.lang.Object] */
        @Override // X.InterfaceC2374941HrF
        public final ZoneId LIZ(InterfaceC2375081HrT interfaceC2375081HrT) {
            return interfaceC2375081HrT.query(C2375101HrV.LIZ);
        }
    };
    public static final C2375051HrQ LIZIZ = new InterfaceC2374941HrF<InterfaceC2375281Hrn>() { // from class: X.1HrQ
        public final String toString() {
            return "Chronology";
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [X.1Hrn, java.lang.Object] */
        @Override // X.InterfaceC2374941HrF
        public final InterfaceC2375281Hrn LIZ(InterfaceC2375081HrT interfaceC2375081HrT) {
            return interfaceC2375081HrT.query(C2375101HrV.LIZIZ);
        }
    };
    public static final C2375151Hra LIZJ = new InterfaceC2374941HrF<InterfaceC2375501Hs9>() { // from class: X.1Hra
        public final String toString() {
            return "Precision";
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [X.1Hs9, java.lang.Object] */
        @Override // X.InterfaceC2374941HrF
        public final InterfaceC2375501Hs9 LIZ(InterfaceC2375081HrT interfaceC2375081HrT) {
            return interfaceC2375081HrT.query(C2375101HrV.LIZJ);
        }
    };
    public static final C2375111HrW LIZLLL = new InterfaceC2374941HrF<ZoneOffset>() { // from class: X.1HrW
        public final String toString() {
            return "ZoneOffset";
        }

        @Override // X.InterfaceC2374941HrF
        public final ZoneOffset LIZ(InterfaceC2375081HrT interfaceC2375081HrT) {
            ChronoField chronoField = ChronoField.OFFSET_SECONDS;
            if (interfaceC2375081HrT.isSupported(chronoField)) {
                return ZoneOffset.ofTotalSeconds(interfaceC2375081HrT.get(chronoField));
            }
            return null;
        }
    };
    public static final C2375091HrU LJ = new InterfaceC2374941HrF<ZoneId>() { // from class: X.1HrU
        public final String toString() {
            return "Zone";
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [bytedance.jvm.time.ZoneId, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v3, types: [bytedance.jvm.time.ZoneId, java.lang.Object] */
        @Override // X.InterfaceC2374941HrF
        public final ZoneId LIZ(InterfaceC2375081HrT interfaceC2375081HrT) {
            ?? Query = interfaceC2375081HrT.query(C2375101HrV.LIZ);
            if (Query == 0) {
                return interfaceC2375081HrT.query(C2375101HrV.LIZLLL);
            }
            return Query;
        }
    };
    public static final C2375121HrX LJFF = new InterfaceC2374941HrF<LocalDate>() { // from class: X.1HrX
        public final String toString() {
            return "LocalDate";
        }

        @Override // X.InterfaceC2374941HrF
        public final LocalDate LIZ(InterfaceC2375081HrT interfaceC2375081HrT) {
            ChronoField chronoField = ChronoField.EPOCH_DAY;
            if (interfaceC2375081HrT.isSupported(chronoField)) {
                return LocalDate.ofEpochDay(interfaceC2375081HrT.getLong(chronoField));
            }
            return null;
        }
    };
    public static final C2375131HrY LJI = new InterfaceC2374941HrF<LocalTime>() { // from class: X.1HrY
        public final String toString() {
            return "LocalTime";
        }

        @Override // X.InterfaceC2374941HrF
        public final LocalTime LIZ(InterfaceC2375081HrT interfaceC2375081HrT) {
            ChronoField chronoField = ChronoField.NANO_OF_DAY;
            if (interfaceC2375081HrT.isSupported(chronoField)) {
                return LocalTime.ofNanoOfDay(interfaceC2375081HrT.getLong(chronoField));
            }
            return null;
        }
    };
}
