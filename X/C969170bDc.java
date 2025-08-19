package X;

import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0bDc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969170bDc<T> {
    public WeakReference<T> LIZ;

    public C969170bDc(Function0<? extends T> function0) {
        this.LIZ = new WeakReference<>(function0.invoke());
    }
}
