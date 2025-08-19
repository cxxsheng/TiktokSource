package X;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12iA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19871112iA {
    public static final Gson LIZ;
    public static final Gson LIZIZ;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES);
        Gson gsonCreate = gsonBuilder.create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        LIZ = gsonCreate;
        LIZIZ = new Gson();
        new JsonParser();
    }
}
