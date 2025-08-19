package androidx.compose.material.ripple;

import X.AbstractC370900EZh;
import X.AnonymousClass0974;
import X.C0ESY;
import X.C0EV9;
import X.C0EX3;
import X.C0EYM;
import X.C0EYS;
import X.C0FBA;
import X.C1ILR;
import X.C1ILS;
import X.C1ILX;
import X.C370930EZk;
import X.C371010EZs;
import X.C387000Ezf;
import X.C388380F4n;
import X.C389950FAo;
import X.InterfaceC2386311IMw;
import X.InterfaceC370990EZq;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class CommonRippleIndicationInstance extends AbstractC370900EZh implements InterfaceC2386311IMw {
    public final boolean b;
    public final float c;
    public final C0EV9<C0FBA> d;
    public final C0EV9<C370930EZk> e;
    public final C1ILX<C371010EZs, RippleAnimation> f;

    public CommonRippleIndicationInstance() {
        throw null;
    }

    @Override // X.InterfaceC2386311IMw
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC2386311IMw
    public final void LIZIZ() {
        this.f.clear();
    }

    @Override // X.InterfaceC2386311IMw
    public final void LIZJ() {
        this.f.clear();
    }

    @Override // X.AbstractC370900EZh
    public final void LJI(C371010EZs c371010EZs) {
        RippleAnimation rippleAnimation = this.f.get(c371010EZs);
        if (rippleAnimation != null) {
            rippleAnimation.LJIIJJI.setValue(Boolean.TRUE);
            rippleAnimation.LJIIIZ.complete(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC386920EzX
    public final void LIZ(InterfaceC370990EZq interfaceC370990EZq) {
        float fFloatValue;
        Float fValueOf;
        long j = this.d.getValue().LIZ;
        interfaceC370990EZq.LJJJJIZL();
        LJFF(interfaceC370990EZq, this.c, j);
        Object it = this.f.b.iterator();
        while (((C1ILS) it).hasNext()) {
            RippleAnimation rippleAnimation = (RippleAnimation) ((Map.Entry) ((C1ILR) it).next()).getValue();
            float f = this.e.getValue().LIZLLL;
            if (f != 0.0f) {
                long jLIZIZ = C0FBA.LIZIZ(j, f);
                if (rippleAnimation.LIZLLL == null) {
                    long jLIZIZ2 = interfaceC370990EZq.LIZIZ();
                    rippleAnimation.LIZLLL = Float.valueOf(Math.max(C387000Ezf.LIZLLL(jLIZIZ2), C387000Ezf.LIZIZ(jLIZIZ2)) * 0.3f);
                }
                if (rippleAnimation.LJ == null) {
                    if (Float.isNaN(rippleAnimation.LIZIZ)) {
                        fValueOf = Float.valueOf(C0EYS.LIZ(interfaceC370990EZq, rippleAnimation.LIZJ, interfaceC370990EZq.LIZIZ()));
                    } else {
                        fValueOf = Float.valueOf(interfaceC370990EZq.LJJLIIIJJIZ(rippleAnimation.LIZIZ));
                    }
                    rippleAnimation.LJ = fValueOf;
                }
                if (rippleAnimation.LIZ == null) {
                    rippleAnimation.LIZ = new C0EYM(interfaceC370990EZq.LJJLJLI());
                }
                if (rippleAnimation.LJFF == null) {
                    rippleAnimation.LJFF = new C0EYM(C0EX3.LIZ(C387000Ezf.LIZLLL(interfaceC370990EZq.LIZIZ()) / 2.0f, C387000Ezf.LIZIZ(interfaceC370990EZq.LIZIZ()) / 2.0f));
                }
                if (((Boolean) rippleAnimation.LJIIJJI.getValue()).booleanValue() && !((Boolean) rippleAnimation.LJIIJ.getValue()).booleanValue()) {
                    fFloatValue = 1.0f;
                } else {
                    fFloatValue = rippleAnimation.LJI.LIZLLL().floatValue();
                }
                Float f2 = rippleAnimation.LIZLLL;
                Intrinsics.checkNotNull(f2);
                float fFloatValue2 = f2.floatValue();
                Float f3 = rippleAnimation.LJ;
                Intrinsics.checkNotNull(f3);
                float fLIZ = C0ESY.LIZ(fFloatValue2, f3.floatValue(), rippleAnimation.LJII.LIZLLL().floatValue());
                C0EYM c0eym = rippleAnimation.LIZ;
                Intrinsics.checkNotNull(c0eym);
                float fLIZLLL = C0EYM.LIZLLL(c0eym.LIZ);
                C0EYM c0eym2 = rippleAnimation.LJFF;
                Intrinsics.checkNotNull(c0eym2);
                float fLIZ2 = C0ESY.LIZ(fLIZLLL, C0EYM.LIZLLL(c0eym2.LIZ), rippleAnimation.LJIIIIZZ.LIZLLL().floatValue());
                C0EYM c0eym3 = rippleAnimation.LIZ;
                Intrinsics.checkNotNull(c0eym3);
                float fLJ = C0EYM.LJ(c0eym3.LIZ);
                C0EYM c0eym4 = rippleAnimation.LJFF;
                Intrinsics.checkNotNull(c0eym4);
                long jLIZ = C0EX3.LIZ(fLIZ2, C0ESY.LIZ(fLJ, C0EYM.LJ(c0eym4.LIZ), rippleAnimation.LJIIIIZZ.LIZLLL().floatValue()));
                long jLIZIZ3 = C0FBA.LIZIZ(jLIZIZ, C0FBA.LIZJ(jLIZIZ) * fFloatValue);
                if (rippleAnimation.LIZJ) {
                    float fLIZLLL2 = C387000Ezf.LIZLLL(interfaceC370990EZq.LIZIZ());
                    float fLIZIZ = C387000Ezf.LIZIZ(interfaceC370990EZq.LIZIZ());
                    C389950FAo c389950FAoLJJIJ = interfaceC370990EZq.LJJIJ();
                    long jLIZIZ4 = c389950FAoLJJIJ.LIZIZ();
                    c389950FAoLJJIJ.getCanvas().save();
                    c389950FAoLJJIJ.LIZ.LIZIZ(0.0f, 0.0f, fLIZLLL2, fLIZIZ, 1);
                    C388380F4n.LIZIZ(interfaceC370990EZq, jLIZIZ3, fLIZ, jLIZ, 0.0f, null, 120);
                    c389950FAoLJJIJ.getCanvas().restore();
                    c389950FAoLJJIJ.LIZ(jLIZIZ4);
                } else {
                    C388380F4n.LIZIZ(interfaceC370990EZq, jLIZIZ3, fLIZ, jLIZ, 0.0f, null, 120);
                }
            }
        }
    }

    @Override // X.AbstractC370900EZh
    public final void LJ(C371010EZs c371010EZs, CoroutineScope coroutineScope) {
        C0EYM c0eym;
        Iterator it = this.f.b.iterator();
        while (it.hasNext()) {
            RippleAnimation rippleAnimation = (RippleAnimation) ((Map.Entry) it.next()).getValue();
            rippleAnimation.LJIIJJI.setValue(Boolean.TRUE);
            rippleAnimation.LJIIIZ.complete(Unit.INSTANCE);
        }
        if (this.b) {
            c0eym = new C0EYM(c371010EZs.LIZ);
        } else {
            c0eym = null;
        }
        RippleAnimation rippleAnimation2 = new RippleAnimation(c0eym, this.c, this.b);
        this.f.put(c371010EZs, rippleAnimation2);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CommonRippleIndicationInstance$addRipple$2(rippleAnimation2, this, c371010EZs, null), 3, null);
    }

    public CommonRippleIndicationInstance(boolean z, float f, AnonymousClass0974 anonymousClass0974, AnonymousClass0974 anonymousClass09742) {
        super(z, anonymousClass09742);
        this.b = z;
        this.c = f;
        this.d = anonymousClass0974;
        this.e = anonymousClass09742;
        this.f = new C1ILX<>();
    }
}
