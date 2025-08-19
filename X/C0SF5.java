package X;

import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SF5, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SF5 {
    public static final Map<String, String> LIZ = new LinkedHashMap();

    public static void LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZ.put(key, "");
    }

    public static boolean LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return FileUtils.LIZJ((String) ((LinkedHashMap) LIZ).get(key));
    }

    public static String LIZJ(String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        String str = (String) ((LinkedHashMap) LIZ).get(cacheKey);
        if (str == null) {
            return "";
        }
        return str;
    }

    public static void LIZLLL(String key, String data) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        LIZ.put(key, data);
    }
}
