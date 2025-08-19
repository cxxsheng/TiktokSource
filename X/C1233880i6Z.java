package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i6Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233880i6Z {
    public static final ConcurrentHashMap<String, Long> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Object> LIZIZ = new ConcurrentHashMap<>();

    public static void LIZIZ(String str) {
        if (!C1233890i6a.LIZ) {
            return;
        }
        LIZ.putIfAbsent(str, Long.valueOf(System.currentTimeMillis()));
    }

    public static void LIZ(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZIZ.putIfAbsent(key, value);
    }
}
