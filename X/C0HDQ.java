package X;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HDQ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HDQ {
    public final WeakReference<C0HDU> LIZ;
    public final long LIZIZ;

    public C0HDQ(C0HDU observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ = new WeakReference<>(observer);
        this.LIZIZ = System.currentTimeMillis();
    }
}
