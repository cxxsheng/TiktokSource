package X;

import android.text.TextUtils;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.030i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8153030i {
    public static Pair<String, ? extends JSONObject> LIZ;

    public static JSONObject LIZ(String str) {
        String first;
        Pair<String, ? extends JSONObject> pair;
        if (LIZ == null || TextUtils.isEmpty(str)) {
            return null;
        }
        Pair<String, ? extends JSONObject> pair2 = LIZ;
        if (pair2 != null) {
            first = pair2.getFirst();
        } else {
            first = null;
        }
        if (!Intrinsics.areEqual(first, str) || (pair = LIZ) == null) {
            return null;
        }
        return pair.getSecond();
    }
}
