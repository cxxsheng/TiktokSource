package X;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/* renamed from: X.0jam, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1291050jam {
    public static final Gson LIZ;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.serializeNulls();
        gsonBuilder.serializeSpecialFloatingPointValues();
        LIZ = gsonBuilder.create();
    }
}
