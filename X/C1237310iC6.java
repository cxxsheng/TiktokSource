package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iC6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1237310iC6 extends AbstractC1237170iBs {
    public static final C1237310iC6 LIZJ = new C1237310iC6("verify");
    public static final C1237310iC6 LIZLLL = new C1237310iC6("reject");
    public final String LIZIZ;

    @Override // X.AbstractC1237170iBs
    public final String LIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1237310iC6(String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZIZ = name;
    }
}
