package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V57, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V57 implements C0VCI {
    public final String a;
    public final boolean b;

    @Override // X.C0VCI
    public final boolean LIZ() {
        return this.b;
    }

    @Override // X.C0VCI
    public final String LIZIZ() {
        return this.a;
    }

    public C0V57(String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.a = text;
        this.b = z;
    }
}
