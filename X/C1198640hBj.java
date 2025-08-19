package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hBj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1198640hBj {
    public static String LIZ;
    public static List<String> LIZIZ;

    public static boolean LIZ() {
        List<String> list = LIZIZ;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() > 1) {
                return true;
            }
            return false;
        }
        return false;
    }
}
