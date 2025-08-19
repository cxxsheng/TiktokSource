package X;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/* renamed from: X.02Lo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C615702Lo {
    public static Gson LIZ;

    public static synchronized Gson LIZ() {
        if (LIZ == null) {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.disableHtmlEscaping();
            LIZ = gsonBuilder.create();
        }
        return LIZ;
    }
}
