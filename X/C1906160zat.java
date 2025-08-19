package X;

import com.bytedance.locallife.dito.Dito;
import com.google.gson.Gson;

/* renamed from: X.0zat, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906160zat {
    public static Gson LIZ;

    public static final Gson LIZ() {
        Gson gson = LIZ;
        if (gson == null) {
            Dito dito = Dito.LIZ;
            Gson gsonLIZJ = C1912680zlP.LIZJ();
            LIZ = gsonLIZJ;
            return gsonLIZJ;
        }
        return gson;
    }
}
