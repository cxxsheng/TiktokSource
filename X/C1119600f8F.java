package X;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/* renamed from: X.0f8F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1119600f8F {
    public static final Gson LIZ;
    public static final Gson LIZIZ;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES);
        LIZ = gsonBuilder.create();
        LIZIZ = new Gson();
    }
}
