package X;

import android.graphics.Path;
import android.os.Build;

/* renamed from: X.0Wh7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834140Wh7 {
    public static final boolean LIZ;
    public static final Path.Direction LIZIZ;

    static {
        boolean z;
        if (Build.VERSION.SDK_INT > 27) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        LIZIZ = Path.Direction.CCW;
    }
}
