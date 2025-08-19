package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12ti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19942712ti {
    public static final C19942412tf LIZ(String roomId, boolean z) {
        Intrinsics.checkNotNullParameter(C19942412tf.LJII, "<this>");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        ConcurrentHashMap<String, C19942412tf> concurrentHashMap = C19942412tf.LJIIIIZZ;
        C19942412tf c19942412tf = concurrentHashMap.get(roomId);
        if (c19942412tf != null) {
            if (z) {
                c19942412tf.LIZLLL++;
                c19942412tf.LIZJ = System.currentTimeMillis();
                c19942412tf.LIZ("ec_cert_last", Integer.valueOf(C19948712ug.LJ(c19942412tf, "ec_cert_click", 0)), false);
                c19942412tf.LJI("ec_cert_click", 0, false);
            }
            return c19942412tf;
        }
        C19942412tf c19942412tf2 = new C19942412tf(roomId);
        c19942412tf2.LIZJ = System.currentTimeMillis();
        if (z) {
            c19942412tf2.LIZLLL = 1;
        }
        concurrentHashMap.put(roomId, c19942412tf2);
        return c19942412tf2;
    }
}
