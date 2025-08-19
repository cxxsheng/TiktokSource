package X;

import android.view.MotionEvent;

/* renamed from: X.1H0u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2355091H0u implements InterfaceC1665970tLU {
    public final /* synthetic */ ViewOnTouchListenerC2355081H0t a;

    @Override // X.InterfaceC1665970tLU
    public final void LJII(float f, MotionEvent motionEvent) {
    }

    @Override // X.InterfaceC1665970tLU
    public final void LJIIL(float f, float f2, float f3, float f4) {
    }

    @Override // X.InterfaceC1665970tLU
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC1665970tLU
    public final void onTap() {
    }

    @Override // X.InterfaceC1665970tLU
    public final void LJIIJ() {
        InterfaceC1665970tLU interfaceC1665970tLU = this.a.r;
        if (interfaceC1665970tLU != null) {
            interfaceC1665970tLU.LJIIJ();
        }
    }

    public C2355091H0u(ViewOnTouchListenerC2355081H0t viewOnTouchListenerC2355081H0t) {
        this.a = viewOnTouchListenerC2355081H0t;
    }

    @Override // X.InterfaceC1665970tLU
    public final void LJFF(C2355051H0q c2355051H0q) {
        InterfaceC1665970tLU interfaceC1665970tLU = this.a.r;
        if (interfaceC1665970tLU != null) {
            interfaceC1665970tLU.LJFF(c2355051H0q);
        }
    }

    @Override // X.InterfaceC1665970tLU
    public final void LJI(C2355051H0q c2355051H0q) {
        InterfaceC1665970tLU interfaceC1665970tLU = this.a.r;
        if (interfaceC1665970tLU != null) {
            interfaceC1665970tLU.LJI(c2355051H0q);
        }
    }

    @Override // X.InterfaceC1665970tLU
    public final void LIZLLL(float f, float f2, float f3) {
        LJIIIIZZ(f, f2, f3, 0.0f, 0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    @Override // X.InterfaceC1665970tLU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(android.view.MotionEvent r11, float r12, float r13) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2355091H0u.LJIILJJIL(android.view.MotionEvent, float, float):void");
    }

    @Override // X.InterfaceC1665970tLU
    public final void LJIIIIZZ(float f, float f2, float f3, float f4, float f5) {
        float fLIZLLL = this.a.LIZLLL();
        ViewOnTouchListenerC2355081H0t viewOnTouchListenerC2355081H0t = this.a;
        if (fLIZLLL < viewOnTouchListenerC2355081H0t.d || f < 1.0f) {
            InterfaceC1665970tLU interfaceC1665970tLU = viewOnTouchListenerC2355081H0t.r;
            if (interfaceC1665970tLU != null) {
                interfaceC1665970tLU.LIZLLL(f, f2, f3);
            }
            this.a.f4954m.postScale(f, f, f2, f3);
            this.a.f4954m.postTranslate(f4, f5);
            ViewOnTouchListenerC2355081H0t viewOnTouchListenerC2355081H0t2 = this.a;
            if (viewOnTouchListenerC2355081H0t2.LIZ()) {
                viewOnTouchListenerC2355081H0t2.g.setImageMatrix(viewOnTouchListenerC2355081H0t2.LIZJ());
            }
            InterfaceC1665970tLU interfaceC1665970tLU2 = this.a.r;
            if (interfaceC1665970tLU2 != null) {
                interfaceC1665970tLU2.LJIIIIZZ(f, f2, f3, f4, f5);
            }
        }
    }
}
