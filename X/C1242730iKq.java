package X;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0iKq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242730iKq {
    public static final CopyOnWriteArrayList<InterfaceC1242740iKr> LIZ = new CopyOnWriteArrayList<>();
    public static boolean LIZIZ;

    public static void LIZ(String str, Throwable th) {
        Iterator<InterfaceC1242740iKr> it = LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(str, th);
        }
    }
}
