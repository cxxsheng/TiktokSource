package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.1BfG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214631BfG {
    public static final ConcurrentHashMap<KClass<?>, Lazy<?>> LIZ = new ConcurrentHashMap<>();

    static {
        new ConcurrentHashMap();
    }

    public static void LIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C0H58.LIZJ(Intrinsics.stringPlus("onError, ", message));
    }
}
