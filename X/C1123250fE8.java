package X;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/* renamed from: X.0fE8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1123250fE8 {
    public static final Gson LIZ;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES);
        gsonBuilder.create();
        LIZ = new Gson();
    }
}
