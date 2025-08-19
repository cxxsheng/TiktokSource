package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kxc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1343650kxc implements InterfaceC1343690kxg {
    public InterfaceC1343690kxg LIZ;
    public Effect LIZIZ;
    public boolean LIZJ;
    public C1343680kxf LIZLLL;
    public boolean LJ;
    public C1343680kxf LJFF;
    public boolean LJI;
    public int LJII;
    public Effect LJIIIIZZ;
    public Long LJIIIZ = 0L;
    public boolean LJIIJ;

    public C1343650kxc(InterfaceC1343690kxg interfaceC1343690kxg) {
        this.LIZ = interfaceC1343690kxg;
    }

    @Override // X.InterfaceC1343690kxg
    public final void onStart(Effect effect) {
        this.LIZIZ = effect;
        this.LIZJ = true;
        InterfaceC1343690kxg interfaceC1343690kxg = this.LIZ;
        if (interfaceC1343690kxg != null) {
            interfaceC1343690kxg.onStart(effect);
        }
    }

    @Override // X.InterfaceC1343690kxg
    public final void LIZIZ(C1343680kxf result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LJFF = result;
        this.LJI = true;
        InterfaceC1343690kxg interfaceC1343690kxg = this.LIZ;
        if (interfaceC1343690kxg != null) {
            interfaceC1343690kxg.LIZIZ(result);
        }
    }

    @Override // X.InterfaceC1343690kxg
    public final void LIZJ(C1343680kxf result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZLLL = result;
        this.LJ = true;
        InterfaceC1343690kxg interfaceC1343690kxg = this.LIZ;
        if (interfaceC1343690kxg != null) {
            interfaceC1343690kxg.LIZJ(result);
        }
    }

    public final void LIZLLL(InterfaceC1343690kxg interfaceC1343690kxg) {
        if (this.LIZJ && interfaceC1343690kxg != null) {
            interfaceC1343690kxg.onStart(this.LIZIZ);
        }
        if (this.LJIIJ && interfaceC1343690kxg != null) {
            interfaceC1343690kxg.LIZ(this.LJII, this.LJIIIIZZ, this.LJIIIZ);
        }
        if (this.LJI && interfaceC1343690kxg != null) {
            C1343680kxf c1343680kxf = this.LJFF;
            Intrinsics.checkNotNull(c1343680kxf);
            interfaceC1343690kxg.LIZIZ(c1343680kxf);
        }
        if (this.LJ && interfaceC1343690kxg != null) {
            C1343680kxf c1343680kxf2 = this.LIZLLL;
            Intrinsics.checkNotNull(c1343680kxf2);
            interfaceC1343690kxg.LIZJ(c1343680kxf2);
        }
        this.LIZ = interfaceC1343690kxg;
    }

    @Override // X.InterfaceC1343690kxg
    public final void LIZ(int i, Effect effect, Long l) {
        this.LJII = i;
        this.LJIIIIZZ = effect;
        this.LJIIIZ = l;
        this.LJIIJ = true;
        InterfaceC1343690kxg interfaceC1343690kxg = this.LIZ;
        if (interfaceC1343690kxg != null) {
            interfaceC1343690kxg.LIZ(i, effect, l);
        }
    }
}
