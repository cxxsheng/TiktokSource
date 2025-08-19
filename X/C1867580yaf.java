package X;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yaf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1867580yaf {
    public static final HashMap<String, String> LIZ = new HashMap<>();
    public static final C1867490yaW LIZIZ = new C1867490yaW();
    public static final SimpleDateFormat LIZJ = new SimpleDateFormat("MM-dd HH:mm:ss.SSS");

    public static String LIZIZ(long j) {
        if (j > 1000000000000000000L) {
            j /= 1000;
        }
        if (j > 1000000000000000L) {
            j /= 1000;
        }
        if (j < 9999999999L) {
            j *= 1000;
        }
        return LIZJ.format(new Date(j));
    }

    public static void LIZ(long j, String lifeCycleName) {
        Intrinsics.checkNotNullParameter(lifeCycleName, "lifeCycleName");
        LIZ.put(lifeCycleName, String.valueOf(j));
    }
}
