package X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.1GVM, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GVM {
    public static final Map<Character, InterfaceC586902Am> LIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        linkedHashMap.put('+', new InterfaceC586902Am() { // from class: X.1GVO
            @Override // X.InterfaceC586902Am
            public final int LIZ() {
                return 1;
            }

            @Override // X.InterfaceC586902Am
            public final double LIZIZ(double d, double d2) {
                return d + d2;
            }
        });
        linkedHashMap.put('-', new InterfaceC586902Am() { // from class: X.1GVQ
            @Override // X.InterfaceC586902Am
            public final int LIZ() {
                return 1;
            }

            @Override // X.InterfaceC586902Am
            public final double LIZIZ(double d, double d2) {
                return d - d2;
            }
        });
        linkedHashMap.put('*', new InterfaceC586902Am() { // from class: X.1GVP
            @Override // X.InterfaceC586902Am
            public final int LIZ() {
                return 2;
            }

            @Override // X.InterfaceC586902Am
            public final double LIZIZ(double d, double d2) {
                return d * d2;
            }
        });
        linkedHashMap.put('/', new InterfaceC586902Am() { // from class: X.1GVL
            @Override // X.InterfaceC586902Am
            public final int LIZ() {
                return 2;
            }

            @Override // X.InterfaceC586902Am
            public final double LIZIZ(double d, double d2) {
                if (Math.abs(d2 - 0.0f) < 1.0E-20d) {
                    throw new UnsupportedOperationException("Cannot divide by zero");
                }
                return d / d2;
            }
        });
        linkedHashMap.put('^', new InterfaceC586902Am() { // from class: X.1GVN
            @Override // X.InterfaceC586902Am
            public final int LIZ() {
                return 3;
            }

            @Override // X.InterfaceC586902Am
            public final double LIZIZ(double d, double d2) {
                return Math.pow(d, d2);
            }
        });
        linkedHashMap.put('%', new InterfaceC586902Am() { // from class: X.1GVK
            @Override // X.InterfaceC586902Am
            public final int LIZ() {
                return 2;
            }

            @Override // X.InterfaceC586902Am
            public final double LIZIZ(double d, double d2) {
                if (Math.abs(d2 - 0.0f) < 1.0E-20d) {
                    throw new UnsupportedOperationException("Cannot modulo by zero");
                }
                return d % d2;
            }
        });
    }

    public static InterfaceC586902Am LIZ(char c) {
        return (InterfaceC586902Am) ((LinkedHashMap) LIZ).get(Character.valueOf(c));
    }
}
