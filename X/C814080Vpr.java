package X;

import com.bytedance.scene.Scene;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Vpr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C814080Vpr {
    @JvmStatic
    public static JSONObject LIZ(Object obj, Object obj2, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, "ad");
        jSONObject.put("key", key);
        jSONObject.put("preValue", obj);
        jSONObject.put("curValue", obj2);
        return jSONObject;
    }
}
