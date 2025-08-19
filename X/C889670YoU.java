package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YoU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C889670YoU {
    public static final <T> T LIZ(C893960YvP c893960YvP) {
        Intrinsics.checkNotNullParameter(c893960YvP, "<this>");
        T t2 = (T) c893960YvP.LIZIZ.getBusinessData();
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    public static final <T> T LIZIZ(C893960YvP c893960YvP, String key) {
        T t2;
        Intrinsics.checkNotNullParameter(c893960YvP, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, ? extends Object> map = c893960YvP.LJ;
        if (map == null || (t2 = (T) map.get(key)) == null) {
            return null;
        }
        return t2;
    }
}
