package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fyl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1152160fyl<T, A> {
    public Function1<? super A, ? extends T> LIZ;
    public volatile T LIZIZ;

    public C1152160fyl(Function1<? super A, ? extends T> creator) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        this.LIZ = creator;
    }
}
