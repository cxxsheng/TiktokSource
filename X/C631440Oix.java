package X;

import com.ss.avframework.utils.TEBundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Oix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C631440Oix implements C0P7J {
    public final TEBundle a;

    @Override // X.C0P7J, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public TEBundle LIZ() {
        return this.a;
    }

    @Override // X.C0P7J
    public void release() {
        LIZ().release();
    }

    public C631440Oix(TEBundle real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }

    @Override // X.C0P7J
    public void setInt(String s, int i) {
        Intrinsics.checkNotNullParameter(s, "s");
        LIZ().setInt(s, i);
    }
}
