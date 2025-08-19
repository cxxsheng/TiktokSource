package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.123z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197372123z {
    public static C124Y LIZIZ(C129V c129v, Function0 function0) {
        Intrinsics.checkNotNullParameter(c129v, "<this>");
        return new C124Y(function0, null, true);
    }

    public static final <T> C124Y<T> LIZ(C129V c129v, Function0<? extends T> function0, Function0<? extends T> function02) {
        Intrinsics.checkNotNullParameter(c129v, "<this>");
        return new C124Y<>(function0, function02, false);
    }
}
