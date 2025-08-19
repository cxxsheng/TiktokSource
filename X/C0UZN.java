package X;

import android.text.TextUtils;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UZN, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UZN {
    public static final HashMap<String, Boolean> LIZ = new HashMap<>();

    public static void LIZ(String cacheKey, boolean z) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        if (!TextUtils.isEmpty(cacheKey)) {
            LIZ.put(cacheKey, Boolean.valueOf(z));
        }
    }
}
