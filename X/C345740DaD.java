package X;

import com.bytedance.android.ec.core.utils.BooleanTypeAdapter;
import com.bytedance.android.ec.core.utils.JSONArrayAdapter;
import com.bytedance.android.ec.core.utils.JSONObjectAdapter;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParser;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0DaD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345740DaD {
    public static final C345740DaD LIZ = new C345740DaD();
    public static final GsonBuilder LIZIZ;
    public static final Gson LIZJ;
    public static final Gson LIZLLL;
    public static final JsonParser LJ;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES);
        gsonBuilder.registerTypeAdapter(Boolean.TYPE, new BooleanTypeAdapter());
        gsonBuilder.registerTypeAdapter(JSONObject.class, new JSONObjectAdapter());
        gsonBuilder.registerTypeAdapter(JSONArray.class, new JSONArrayAdapter());
        LIZIZ = gsonBuilder;
        Gson gsonCreate = gsonBuilder.create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        LIZJ = gsonCreate;
        LIZLLL = new Gson();
        LJ = new JsonParser();
    }
}
