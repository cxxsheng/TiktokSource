package X;

import Y.AUListenerS205S0100000_20;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.live.photoviewer.ZoomableControllerImp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Wgu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834010Wgu extends ZoomableControllerImp implements InterfaceC832300We9 {
    public final LinkedHashSet<InterfaceC832290We8> B;
    public boolean C;
    public int D;
    public final Matrix E;
    public boolean F;
    public final Matrix G;
    public final AUListenerS205S0100000_20 H;

    public final float LJIIZILJ() {
        if (this.C) {
            float f = this.a.f;
            if (f > 0) {
                return 1 - RangesKt___RangesKt.coerceAtMost(f / this.h.height(), 0.95f);
            }
            return 1.0f;
        }
        return 1.0f;
    }

    @Override // com.bytedance.live.photoviewer.ZoomableControllerImp
    public final void LJIIJJI() {
        if (!this.A && this.D == 3) {
            float fLJIIZILJ = LJIIZILJ();
            Iterator<InterfaceC832290We8> it = this.B.iterator();
            while (it.hasNext()) {
                it.next().onTransitionEnd(this.D);
            }
            if (fLJIIZILJ < 0.8f) {
                LJIILLIIL(false);
                return;
            }
            this.D = 1;
            this.A = true;
            this.E.set(this.G);
            Iterator<InterfaceC832290We8> it2 = this.B.iterator();
            while (it2.hasNext()) {
                it2.next().onTransitionBegin(this.D);
            }
            LJIILJJIL(this.E, this.w, new Runnable() { // from class: X.0Wgt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C834010Wgu c834010Wgu = this.a;
                    c834010Wgu.A = false;
                    Iterator<InterfaceC832290We8> it3 = c834010Wgu.B.iterator();
                    while (it3.hasNext()) {
                        it3.next().onTransitionEnd(this.a.D);
                    }
                }
            }, this.H);
        }
    }

    @Override // com.bytedance.live.photoviewer.ZoomableControllerImp, X.InterfaceC846790X3q
    public final /* bridge */ /* synthetic */ void onGestureEnd(C846740X3l c846740X3l) {
        LJIIJJI();
    }

    @Override // X.InterfaceC832300We9
    public final void LIZ(InterfaceC832290We8 interfaceC832290We8) {
        this.B.add(interfaceC832290We8);
    }

    @Override // X.InterfaceC832300We9
    public final void LIZJ(InterfaceC832290We8 interfaceC832290We8) {
        this.B.remove(interfaceC832290We8);
    }

    @Override // com.bytedance.live.photoviewer.ZoomableControllerImp, X.InterfaceC846790X3q
    public final /* bridge */ /* synthetic */ void onGestureBegin(C846740X3l c846740X3l) {
        onGestureBegin(c846740X3l);
    }

    @Override // com.bytedance.live.photoviewer.ZoomableControllerImp, X.InterfaceC846790X3q
    public final /* bridge */ /* synthetic */ void onGestureUpdate(C846740X3l c846740X3l) {
        onGestureUpdate(c846740X3l);
    }

    @Override // com.bytedance.live.photoviewer.ZoomableControllerImp
    /* renamed from: LJIIJ */
    public final void onGestureBegin(C846740X3l c846740X3l) {
        boolean z;
        super.onGestureBegin(c846740X3l);
        if (this.A) {
            return;
        }
        this.D = -1;
        if (this.h.top - this.j.top > 0.001f) {
            z = true;
        } else {
            z = false;
        }
        this.F = !z;
    }

    public final void LJIILLIIL(boolean z) {
        this.D = 2;
        this.A = true;
        this.E.set(this.k);
        if (z) {
            this.E.postTranslate(this.i.centerX() - this.j.centerX(), this.i.centerY() - this.j.centerY());
            this.E.postScale(0.1f, 0.1f, this.i.centerX(), this.i.centerY());
        } else {
            this.E.postScale(0.1f, 0.1f, this.j.centerX(), this.j.centerY());
        }
        Iterator<InterfaceC832290We8> it = this.B.iterator();
        while (it.hasNext()) {
            it.next().onTransitionBegin(this.D);
        }
        LJIILJJIL(this.E, this.w, new Runnable() { // from class: X.0Wgs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<InterfaceC832290We8> it2 = this.a.B.iterator();
                while (it2.hasNext()) {
                    it2.next().onTransitionEnd(this.a.D);
                }
            }
        }, this.H);
    }

    @Override // com.bytedance.live.photoviewer.ZoomableControllerImp
    /* renamed from: LJIIL */
    public final void onGestureUpdate(C846740X3l c846740X3l) {
        if (this.A || LJI()) {
            return;
        }
        if (this.C && c846740X3l.l == 4 && this.F && this.D == -1) {
            this.D = 3;
            this.G.set(this.k);
            Iterator<InterfaceC832290We8> it = this.B.iterator();
            while (it.hasNext()) {
                it.next().onTransitionBegin(this.D);
            }
        }
        if (this.D == 3) {
            Matrix activeTransform = this.k;
            Intrinsics.checkExpressionValueIsNotNull(activeTransform, "activeTransform");
            C846740X3l c846740X3l2 = this.a;
            RectF rectF = this.i;
            activeTransform.set(this.G);
            float f = c846740X3l2.f;
            float fLJIIZILJ = LJIIZILJ();
            activeTransform.postScale(fLJIIZILJ, fLJIIZILJ, rectF.centerX(), rectF.centerY());
            Iterator<InterfaceC832290We8> it2 = this.B.iterator();
            while (it2.hasNext()) {
                it2.next().onTransitionChanged(this.D, fLJIIZILJ);
            }
            if (this.e) {
                activeTransform.postTranslate(c846740X3l2.e, f);
            }
            LIZIZ();
            return;
        }
        super.onGestureUpdate(c846740X3l);
    }

    public C834010Wgu(C846740X3l c846740X3l, Context context) {
        super(c846740X3l, context);
        this.B = new LinkedHashSet<>();
        this.C = true;
        this.D = -1;
        this.E = new Matrix();
        this.G = new Matrix();
        this.H = new AUListenerS205S0100000_20(this, 118);
    }
}
