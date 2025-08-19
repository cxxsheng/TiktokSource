package X;

import android.graphics.Rect;
import com.bytedance.retrofit2.client.Header;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0frh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147780frh {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(Map map) {
        if (map == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new Header((String) entry.getKey(), (String) entry.getValue()));
        }
        return arrayList;
    }

    public static Rect LIZJ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new Rect();
        }
        Rect rect = new Rect();
        rect.left = jSONObject.optInt("left");
        rect.top = jSONObject.optInt("top");
        rect.bottom = jSONObject.optInt("bottom");
        rect.right = jSONObject.optInt("right");
        return rect;
    }

    public static List LIZLLL(String key, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(key, "key");
        JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray(key);
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static List LIZIZ(JSONObject jsonObject, String key, Function1 transform) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(transform, "transform");
        JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray(key);
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                Object objInvoke = transform.invoke(jSONArrayOptJSONArray.optJSONObject(i));
                if (objInvoke != null) {
                    arrayList.add(objInvoke);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
