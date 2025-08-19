package X;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03i8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C958503i8 {
    public static final CopyOnWriteArrayList<WeakReference<C03RJ>> LIZ = new CopyOnWriteArrayList<>();

    public static void LIZ(C03RJ observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZ.add(new WeakReference<>(observer));
    }

    public static void LIZIZ(String str) {
        Iterator<WeakReference<C03RJ>> it = LIZ.iterator();
        while (it.hasNext()) {
            C03RJ c03rj = it.next().get();
            if (c03rj != null) {
                c03rj.onEvent(str);
            }
        }
    }

    public static void LIZJ(C03RJ observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Iterator<WeakReference<C03RJ>> it = LIZ.iterator();
        while (it.hasNext()) {
            WeakReference<C03RJ> next = it.next();
            if (Intrinsics.areEqual(next.get(), observer)) {
                if (next != null) {
                    LIZ.remove(next);
                    return;
                }
                return;
            }
        }
    }
}
