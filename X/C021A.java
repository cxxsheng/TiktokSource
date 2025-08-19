package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.021A, reason: invalid class name */
/* loaded from: classes.dex */
public final class C021A {
    public static final String LIZ(String key, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (jSONObject.has(key)) {
            String string = JSONObjectProtectorUtils.getString(jSONObject, key);
            Intrinsics.checkNotNull(string);
            return string;
        }
        return "";
    }
}
