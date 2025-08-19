package X;

import com.google.gson.Gson;

/* renamed from: X.0GtM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C434050GtM {
    public static volatile Gson LIZ;

    public static Gson LIZ() {
        if (LIZ == null) {
            synchronized (C434050GtM.class) {
                if (LIZ == null) {
                    LIZ = new Gson();
                }
            }
        }
        return LIZ;
    }
}
