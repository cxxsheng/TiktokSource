package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UeV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781560UeV {
    public static Pair<String, ? extends Map<String, Object>> LIZ = TuplesKt.to("", new LinkedHashMap());

    public static Aweme LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(LIZ.getFirst(), key)) {
            Object obj = LIZ.getSecond().get("aweme");
            if (obj instanceof Aweme) {
                return (Aweme) obj;
            }
            return null;
        }
        return null;
    }

    public static String LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(LIZ.getFirst(), key)) {
            Object obj = LIZ.getSecond().get("enter_from");
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        }
        return null;
    }

    public static String LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(LIZ.getFirst(), key)) {
            Object obj = LIZ.getSecond().get("ss_path");
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        }
        return null;
    }
}
