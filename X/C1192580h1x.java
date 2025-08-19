package X;

import com.google.gson.Gson;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.op.api.ISearchJson;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

@Deprecated(message = "")
/* renamed from: X.0h1x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1192580h1x implements ISearchJson {
    public static final C1192580h1x LIZIZ = new C1192580h1x();
    public final /* synthetic */ ISearchJson LIZ = ISearchService.Companion.LIZ(ISearchService.LIZ).h();

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchJson
    public final JSONObject anyToJsonObject(Object obj, Gson gson) {
        return this.LIZ.anyToJsonObject(obj, gson);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchJson
    public final Type buildGenericArrayType(Type componentType) {
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        return this.LIZ.buildGenericArrayType(componentType);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchJson
    public final Type buildParameterizedType(Type rawType, Type... actualTypes) {
        Intrinsics.checkNotNullParameter(rawType, "rawType");
        Intrinsics.checkNotNullParameter(actualTypes, "actualTypes");
        return this.LIZ.buildParameterizedType(rawType, actualTypes);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchJson
    public final <T> T fromJson(Object obj, Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (T) this.LIZ.fromJson(obj, type);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchJson
    public final <T> ArrayList<T> fromJsonAsArrayList(Object obj, Type actualType) {
        Intrinsics.checkNotNullParameter(actualType, "actualType");
        return this.LIZ.fromJsonAsArrayList(obj, actualType);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchJson
    public final JSONArray jsonArray(String str) {
        return this.LIZ.jsonArray(str);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchJson
    public final JSONObject jsonObject(String str) {
        return this.LIZ.jsonObject(str);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchJson
    public final JSONObject put(JSONObject jSONObject, String str, Object obj) {
        return this.LIZ.put(jSONObject, str, obj);
    }

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchJson
    public final String toJson(Object obj) {
        return this.LIZ.toJson(obj);
    }
}
