package X;

import android.graphics.Typeface;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pmD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528780pmD {
    public static final ConcurrentHashMap<String, Typeface> LIZ = new ConcurrentHashMap<>();

    public static boolean LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return LIZ.containsKey(url);
    }

    public static Typeface LIZIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return LIZ.get(url);
    }

    public static void LIZJ(Typeface cache, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cache, "cache");
        LIZ.put(url, cache);
    }
}
