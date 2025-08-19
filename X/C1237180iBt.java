package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iBt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1237180iBt extends AbstractC1237170iBs {
    public static final C1237180iBt LIZJ = new C1237180iBt("pass");
    public static final C1237180iBt LIZLLL = new C1237180iBt("block");
    public static final C1237180iBt LJ = new C1237180iBt("pending");
    public static final C1237180iBt LJFF = new C1237180iBt("empty");
    public final String LIZIZ;

    @Override // X.AbstractC1237170iBs
    public final String LIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1237180iBt(String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZIZ = name;
    }
}
