package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AAB, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AAB {
    public static final Map<String, String> LIZ = new LinkedHashMap();

    public static void LIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZ.put(key, value);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key = ");
        sb.append(key);
        sb.append("    value = ");
        sb.append(value);
        ALogger.i("DJTEST", StringBuilderCache.release(sb));
    }
}
