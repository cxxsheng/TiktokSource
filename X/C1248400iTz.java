package X;

import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0iTz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248400iTz {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final Vector<Throwable> LIZIZ = new Vector<>();

    public static void LIZ(Throwable th) throws Throwable {
        if (!LIZ.get()) {
            Vector<Throwable> vector = LIZIZ;
            if (vector.size() < 10) {
                vector.add(th);
                return;
            }
            return;
        }
        throw th;
    }
}
