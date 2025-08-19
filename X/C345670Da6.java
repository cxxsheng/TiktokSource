package X;

import com.bytedance.android.shopping.anchorv3.utils.BooleanTypeAdapter;
import com.bytedance.android.shopping.anchorv3.utils.JSONArrayAdapter;
import com.bytedance.android.shopping.anchorv3.utils.JSONObjectAdapter;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Da6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345670Da6 {
    public static final C345670Da6 LIZ = new C345670Da6();
    public static final Gson LIZIZ;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES);
        gsonBuilder.registerTypeAdapter(Boolean.TYPE, new BooleanTypeAdapter());
        gsonBuilder.registerTypeAdapter(JSONObject.class, new JSONObjectAdapter());
        gsonBuilder.registerTypeAdapter(JSONArray.class, new JSONArrayAdapter());
        Gson gsonCreate = gsonBuilder.create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        LIZIZ = gsonCreate;
    }
}
