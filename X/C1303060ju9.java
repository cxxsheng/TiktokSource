package X;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0ju9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1303060ju9 {
    public static boolean LIZ;
    public static final List<InterfaceC1303040ju7> LIZIZ = new CopyOnWriteArrayList();

    public static void LIZ(InterfaceC1303040ju7 interfaceC1303040ju7) {
        List<InterfaceC1303040ju7> list = LIZIZ;
        if (!((CopyOnWriteArrayList) list).contains(interfaceC1303040ju7)) {
            ((CopyOnWriteArrayList) list).add(interfaceC1303040ju7);
        }
    }
}
