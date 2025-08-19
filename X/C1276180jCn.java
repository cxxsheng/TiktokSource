package X;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0jCn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276180jCn {
    public static final ArrayList<InterfaceC1276200jCp> LIZ = new ArrayList<>();

    public static int LIZ(Object obj) {
        Iterator<InterfaceC1276200jCp> it = LIZ.iterator();
        while (it.hasNext()) {
            InterfaceC1276200jCp next = it.next();
            if (next.LIZ(obj)) {
                return next.LIZIZ();
            }
        }
        return 0;
    }

    public static boolean LIZIZ(Class cls, Object obj) {
        Iterator<InterfaceC1276200jCp> it = LIZ.iterator();
        while (it.hasNext()) {
            InterfaceC1276200jCp next = it.next();
            if (next.LIZ(obj)) {
                return next.LIZJ().equals(cls);
            }
        }
        return false;
    }
}
