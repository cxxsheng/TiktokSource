package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13DR, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13DR {
    public static final ConcurrentHashMap<String, ConcurrentHashMap<String, JSONObject>> LIZ = new ConcurrentHashMap<>();
    public static final Object LIZIZ = new Object();

    public static JSONObject LIZ(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        ConcurrentHashMap<String, JSONObject> concurrentHashMap = LIZ.get(aid);
        if (concurrentHashMap != null) {
            return concurrentHashMap.get("aweme_android_commerce_ctr_model");
        }
        return null;
    }

    public static boolean LIZIZ(String aid) {
        ConcurrentHashMap<String, JSONObject> concurrentHashMap;
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (aid.length() != 0 && (concurrentHashMap = LIZ.get(aid)) != null && concurrentHashMap.containsKey("aweme_android_commerce_ctr_model")) {
            return true;
        }
        return false;
    }
}
