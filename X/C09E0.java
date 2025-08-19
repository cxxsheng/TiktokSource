package X;

import com.google.gson.Gson;

/* renamed from: X.09E0, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09E0 {
    public static volatile Gson LIZ;

    public static Gson LIZ() {
        if (LIZ == null) {
            synchronized (C09E0.class) {
                if (LIZ == null) {
                    LIZ = new Gson();
                }
            }
        }
        return LIZ;
    }
}
