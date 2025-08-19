package X;

import com.bytedance.android.live.gson.BooleanTypeAdapter;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E5W, reason: invalid class name */
/* loaded from: classes53.dex */
public class C0E5W {
    public static final GsonBuilder LIZ;
    public static final Gson LIZIZ;
    public static final Gson LIZJ;
    public static final JsonParser LIZLLL;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        FieldNamingPolicy fieldNamingPolicy = FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES;
        gsonBuilder.setFieldNamingPolicy(fieldNamingPolicy);
        gsonBuilder.registerTypeAdapter(Boolean.class, new BooleanTypeAdapter());
        Class cls = Boolean.TYPE;
        gsonBuilder.registerTypeAdapter(cls, new BooleanTypeAdapter());
        LIZ = gsonBuilder;
        GsonBuilder gsonBuilder2 = new GsonBuilder();
        gsonBuilder2.setFieldNamingPolicy(fieldNamingPolicy);
        gsonBuilder2.registerTypeAdapter(Boolean.class, new BooleanTypeAdapter());
        gsonBuilder2.registerTypeAdapter(cls, new BooleanTypeAdapter());
        Intrinsics.checkNotNullExpressionValue(gsonBuilder2.create(), "create(...)");
        LIZIZ = gsonBuilder.create();
        LIZJ = new Gson();
        LIZLLL = new JsonParser();
    }
}
