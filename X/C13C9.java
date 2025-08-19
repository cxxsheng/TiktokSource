package X;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import java.io.StringReader;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13C9, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13C9 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(Object obj) {
        String json;
        Intrinsics.checkNotNullParameter(obj, "obj");
        Gson gson = C19953412vR.LIZ;
        synchronized (gson) {
            json = gson.toJson(obj);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        }
        return json;
    }

    public static Object LIZ(String config, Type type) {
        Object objFromJson;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(type, "type");
        JsonReader jsonReader = new JsonReader(new StringReader(config));
        Gson gson = C19953412vR.LIZ;
        synchronized (gson) {
            objFromJson = gson.fromJson(jsonReader, type);
        }
        return objFromJson;
    }
}
