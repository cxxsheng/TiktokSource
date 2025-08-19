package X;

import com.bytedance.android.annie.util.BooleanTypeAdapter;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParser;

/* renamed from: X.0naX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444660naX {
    public static final GsonBuilder LIZ;
    public static final Gson LIZIZ;
    public static final Gson LIZJ;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES);
        gsonBuilder.registerTypeAdapter(Boolean.class, new BooleanTypeAdapter());
        gsonBuilder.registerTypeAdapter(Boolean.TYPE, new BooleanTypeAdapter());
        LIZ = gsonBuilder;
        LIZIZ = gsonBuilder.create();
        LIZJ = new Gson();
        new JsonParser();
    }
}
