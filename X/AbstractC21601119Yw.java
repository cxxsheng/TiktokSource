package X;

import Y.ARunnableS380S0100000_44;
import android.view.View;

/* renamed from: X.19Yw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21601119Yw extends C1330400kcF {
    public AbstractC21601019Yv h;

    public abstract AbstractC21601019Yv LJIJJLI(View view);

    @Override // X.AbstractC1330370kcC
    public final void onPause() {
        AbstractC21601019Yv abstractC21601019Yv = this.h;
        if (abstractC21601019Yv != null) {
            boolean z = abstractC21601019Yv.a;
            if (z) {
                C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new ARunnableS380S0100000_44(abstractC21601019Yv, 105), z));
            } else {
                abstractC21601019Yv.LJIILJJIL();
            }
        }
    }

    @Override // X.AbstractC1330370kcC
    public final void onResume() {
        boolean z;
        AbstractC21601019Yv abstractC21601019Yv = this.h;
        if (abstractC21601019Yv != null && (z = abstractC21601019Yv.a)) {
            C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new ARunnableS380S0100000_44(abstractC21601019Yv, 110), z));
        }
    }

    @Override // X.AbstractC1330370kcC
    public final void onStart() {
        boolean z;
        AbstractC21601019Yv abstractC21601019Yv = this.h;
        if (abstractC21601019Yv != null && (z = abstractC21601019Yv.a)) {
            C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new ARunnableS380S0100000_44(abstractC21601019Yv, 104), z));
        }
    }

    @Override // X.AbstractC1330370kcC
    public final void onStop() {
        AbstractC21601019Yv abstractC21601019Yv = this.h;
        if (abstractC21601019Yv != null) {
            boolean z = abstractC21601019Yv.a;
            if (z) {
                C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new ARunnableS380S0100000_44(abstractC21601019Yv, 107), z));
            } else {
                abstractC21601019Yv.LJIILL();
            }
        }
    }

    @Override // X.AbstractC1330370kcC
    public final void onDestroy() {
        AbstractC21601019Yv abstractC21601019Yv = this.h;
        if (abstractC21601019Yv != null) {
            boolean z = abstractC21601019Yv.a;
            if (z) {
                C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new ARunnableS380S0100000_44(abstractC21601019Yv, 106), z));
                AbstractC21601019Yv abstractC21601019Yv2 = this.h;
                if (abstractC21601019Yv2.a) {
                    C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new ARunnableS380S0100000_44(abstractC21601019Yv2, 108), false));
                    return;
                } else {
                    abstractC21601019Yv2.LJIIJJI();
                    return;
                }
            }
            return;
        }
        super.onDestroy();
    }

    @Override // X.AbstractC1330370kcC
    public void onCreate() {
        super.onCreate();
        AbstractC21601019Yv abstractC21601019Yv = this.h;
        if (abstractC21601019Yv != null) {
            C1318760kJT c1318760kJT = abstractC21601019Yv.h;
            c1318760kJT.al1("video_params", abstractC21601019Yv.b, false);
            c1318760kJT.al1("on_viewpager_page_selected", abstractC21601019Yv.b, false);
            c1318760kJT.al1("async_widget_unsafe_data", abstractC21601019Yv.b, false);
            boolean z = abstractC21601019Yv.a;
            if (z) {
                C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new ARunnableS380S0100000_44(abstractC21601019Yv, 109), z));
                return;
            }
            Object obj = abstractC21601019Yv.h.get("video_params");
            if (obj == null) {
                return;
            }
            abstractC21601019Yv.onChanged(new C09BC("video_params", obj));
        }
    }

    @Override // X.C1330400kcF
    /* renamed from: LJIJI */
    public void onChanged(C09BC c09bc) {
        AbstractC21601019Yv abstractC21601019Yv = this.h;
        if (abstractC21601019Yv != null) {
            abstractC21601019Yv.onChanged(c09bc);
        }
    }

    @Override // X.C1330400kcF, androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((C09BC) obj);
    }

    @Override // X.AbstractC1330370kcC
    public final void LJIJ(View view) {
        C1653010t0a.LIZ.LIZJ();
        AbstractC21601019Yv abstractC21601019YvLJIJJLI = LJIJJLI(view);
        this.h = abstractC21601019YvLJIJJLI;
        abstractC21601019YvLJIJJLI.b = this;
        C1318760kJT c1318760kJT = this.d;
        if (c1318760kJT == null) {
            abstractC21601019YvLJIJJLI.getClass();
        } else {
            abstractC21601019YvLJIJJLI.h = c1318760kJT;
            abstractC21601019YvLJIJJLI.LJIIIZ(c1318760kJT);
        }
    }
}
