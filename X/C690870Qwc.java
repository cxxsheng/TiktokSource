package X;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qwc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C690870Qwc implements InterfaceC690900Qwf {
    public final InterfaceC690860Qwb LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC690900Qwf
    public final void LJLLL() {
        this.LIZ.LJLLL();
    }

    @Override // X.InterfaceC690900Qwf
    public final boolean LJZI() {
        return this.LIZ.LJZI();
    }

    @Override // X.InterfaceC690900Qwf
    public final void P() {
        this.LIZ.P();
    }

    @Override // X.InterfaceC690900Qwf
    public final void applyBeauty() {
        this.LIZ.applyBeauty();
    }

    @Override // X.InterfaceC690900Qwf
    public final void r9() {
        this.LIZ.r9();
    }

    @Override // X.InterfaceC690900Qwf
    public final C0TM6 ri() {
        return this.LIZ.ri();
    }

    @Override // X.InterfaceC690900Qwf
    public final InterfaceC691050Qwu si() {
        return (InterfaceC691050Qwu) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC690900Qwf
    public final void J8(List<C1391680mD5> list) {
        this.LIZ.J8(list);
    }

    public C690870Qwc(InterfaceC690840QwZ cKBeautyApiComponent) {
        Intrinsics.checkNotNullParameter(cKBeautyApiComponent, "cKBeautyApiComponent");
        this.LIZ = cKBeautyApiComponent;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 253));
    }
}
