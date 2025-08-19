package X;

import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;

/* renamed from: X.1IHO, reason: invalid class name */
/* loaded from: classes49.dex */
public abstract class C1IHO implements InterfaceC940520aTP, View.OnTouchListener {
    public final C1IHS b;
    public final C1IHP c;
    public final C1IHN d;
    public C1IHR f;
    public float i;
    public final C1IHQ a = new C1IHQ();
    public C1IHV g = new C940530aTQ();
    public C1IHU h = new C1IHT();
    public final C1IHM e = new C1IHM(this);

    public abstract C1IHL LIZIZ();

    public abstract C1IHG LIZJ();

    public abstract void LIZLLL(float f, View view);

    public abstract void LJ(View view, float f, MotionEvent motionEvent);

    @Override // X.InterfaceC940520aTP
    public final void detach() {
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.b.getView(), null);
        this.b.getView().setOverScrollMode(0);
        this.b.getView().setTranslationY(0.0f);
    }

    @Override // X.InterfaceC940520aTP
    public final void LIZ(C1IHU c1ihu) {
        if (c1ihu == null) {
            c1ihu = new C1IHT();
        }
        this.h = c1ihu;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    return false;
                }
            } else {
                return this.f.LIZ(motionEvent);
            }
        }
        return this.f.LIZLLL();
    }

    public C1IHO(C1IHS c1ihs, float f, float f2) {
        this.b = c1ihs;
        this.d = new C1IHN(this, f, f2);
        C1IHP c1ihp = new C1IHP(this);
        this.c = c1ihp;
        this.f = c1ihp;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c1ihs.getView(), this);
        c1ihs.getView().setOverScrollMode(2);
    }
}
