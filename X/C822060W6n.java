package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W6n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C822060W6n {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static final ConcurrentHashMap<String, Boolean> LIZJ = new ConcurrentHashMap<>();

    @JvmStatic
    public static final void LIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        LIZJ.put(name, Boolean.FALSE);
    }

    @JvmStatic
    public static final void LIZIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        LIZJ.put(name, Boolean.TRUE);
    }
}
