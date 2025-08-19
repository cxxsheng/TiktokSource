package X;

import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IGm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467930IGm<T> {
    public final WeakReference<T> LIZ;

    public C467930IGm(Function0<? extends T> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.LIZ = new WeakReference<>(initializer.invoke());
    }
}
