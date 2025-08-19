package X;

import O.O;
import java.io.IOException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ak7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950880ak7 {
    public static void LIZ(Object... messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        System.err.println(O.C("RTSError:", ArraysKt___ArraysKt.joinToString$default(messages, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)));
    }

    public static void LIZIZ(Object... messages) throws IOException {
        Intrinsics.checkNotNullParameter(messages, "messages");
        System.out.println((Object) ArraysKt___ArraysKt.joinToString$default(messages, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
    }
}
