package X;

import android.os.Build;

/* renamed from: X.0HaX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C447860HaX {
    public static final C447820HaT LIZ;

    static {
        if (Build.VERSION.SDK_INT >= 26) {
            LIZ = new C449380Hcz();
        } else {
            LIZ = new C447820HaT();
        }
    }
}
