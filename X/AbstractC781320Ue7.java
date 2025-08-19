package X;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ue7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC781320Ue7 {
    public static void LIZ(Object obj, String key, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!(obj instanceof String)) {
            return;
        }
        if (TextUtils.isEmpty((CharSequence) obj)) {
            obj = "";
        }
        ((HashMap) map).put(key, obj);
    }
}
