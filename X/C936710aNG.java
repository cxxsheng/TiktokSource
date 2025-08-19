package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aNG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936710aNG {
    public static final long LIZLLL;
    public static final long LJ;
    public final InterfaceC936780aNN LIZ;
    public long LIZIZ;
    public long LIZJ;

    static {
        C0CJQ c0cjq = C0CJQ.LIZ;
        LIZLLL = c0cjq.getValue().LIZIZ();
        LJ = c0cjq.getValue().LJ();
    }

    public C936710aNG(InterfaceC936780aNN callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
    }
}
