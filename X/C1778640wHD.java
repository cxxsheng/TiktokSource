package X;

import android.os.Build;
import java.util.Arrays;

/* renamed from: X.0wHD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1778640wHD {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        String lowerCase = Build.MANUFACTURER.toLowerCase();
        String lowerCase2 = Build.MODEL.toLowerCase();
        LIZ = "vivo".equalsIgnoreCase(lowerCase);
        LIZIZ = Arrays.asList("m6 note", "m721c").contains(lowerCase2);
    }
}
