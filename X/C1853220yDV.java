package X;

import android.os.SystemClock;
import java.util.LinkedHashSet;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yDV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853220yDV {
    public static final <T extends AbstractC1852350yC6<?>> Iterable<Class<?>> LIZ(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (!Intrinsics.areEqual(cls, AbstractC1852350yC6.class)) {
            Class<?>[] interfaces = cls.getInterfaces();
            Intrinsics.checkNotNullExpressionValue(interfaces, "getInterfaces(...)");
            linkedHashSet.addAll(ArraysKt___ArraysKt.toList(interfaces));
            cls = cls.getSuperclass();
            Intrinsics.checkNotNullExpressionValue(cls, "getSuperclass(...)");
        }
        return linkedHashSet;
    }

    public static final <T> T LIZIZ(String tag, String info, Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(block, "block");
        SystemClock.elapsedRealtimeNanos();
        T tInvoke = block.invoke();
        SystemClock.elapsedRealtimeNanos();
        return tInvoke;
    }
}
