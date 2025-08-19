package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mQ0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1399690mQ0 extends C0O4A {
    public String LJ;
    public String LJFF;
    public String LJI;

    @Override // X.C0O4A
    public final void LJ() {
        String str = this.LJ;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("ec_jump_tag", str, c0dpf);
        LIZJ("duration", this.LJFF, c0dpf);
        LIZJ("aid", this.LJI, c0dpf);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1399690mQ0(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
