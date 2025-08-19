package X;

import Y.AUListenerS233S0100000_51;
import android.content.Context;
import android.graphics.Matrix;
import com.bytedance.android.livesdk.interactivity.publicscreen.preview.ZoomableControllerImp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HHk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2359411HHk extends ZoomableControllerImp {
    public final LinkedHashSet<InterfaceC2359391HHi> LJIL;
    public int LJJ;
    public final Matrix LJJI;
    public boolean LJJIFFI;
    public final Matrix LJJII;
    public final float LJJIII;
    public final C1H1D LJJIIJ;
    public final AUListenerS233S0100000_51 LJJIIJZLJL;
    public long LJJIIZ;
    public boolean LJJIIZI;
    public boolean LJJIJ;

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.preview.ZoomableControllerImp, X.InterfaceC2359521HHv
    public final /* bridge */ /* synthetic */ void onGestureBegin(C2359451HHo c2359451HHo) {
        onGestureBegin(c2359451HHo);
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.preview.ZoomableControllerImp, X.AbstractC2359461HHp, X.InterfaceC2359521HHv
    public final /* bridge */ /* synthetic */ void onGestureEnd(C2359451HHo c2359451HHo) {
        onGestureEnd(c2359451HHo);
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.preview.ZoomableControllerImp, X.InterfaceC2359521HHv
    public final /* bridge */ /* synthetic */ void onGestureUpdate(C2359451HHo c2359451HHo) {
        onGestureUpdate(c2359451HHo);
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.preview.ZoomableControllerImp
    /* renamed from: LJI */
    public final void onGestureBegin(C2359451HHo detector) {
        boolean z;
        Intrinsics.checkNotNullParameter(detector, "detector");
        super.onGestureBegin(detector);
        if (this.LJIJJLI) {
            return;
        }
        this.LJJ = -1;
        if (this.LJ.top - this.LJI.top > 0.001f) {
            z = true;
        } else {
            z = false;
        }
        this.LJJIFFI = !z;
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.preview.ZoomableControllerImp, X.AbstractC2359461HHp
    /* renamed from: LIZ */
    public final void onGestureEnd(C2359451HHo detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        if (this.LJIJJLI) {
            return;
        }
        if (this.LJJ == 3) {
            Iterator<InterfaceC2359391HHi> it = this.LJIL.iterator();
            while (it.hasNext()) {
                it.next().onTransitionEnd(this.LJJ);
            }
            C1H1D c1h1d = this.LJJIIJ;
            if (c1h1d.LIZ.LJFF / c1h1d.LIZIZ > c1h1d.LIZJ) {
                LJIIJJI(false);
                return;
            }
            this.LJJ = 1;
            this.LJIJJLI = true;
            this.LJJI.set(this.LJJII);
            Iterator<InterfaceC2359391HHi> it2 = this.LJIL.iterator();
            while (it2.hasNext()) {
                it2.next().onTransitionBegin(this.LJJ);
            }
            LJIIIZ(this.LJJI, this.LJJIIZ, new Runnable() { // from class: X.1HHl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2359411HHk c2359411HHk = this.a;
                    c2359411HHk.LJIJJLI = false;
                    Iterator<InterfaceC2359391HHi> it3 = c2359411HHk.LJIL.iterator();
                    while (it3.hasNext()) {
                        it3.next().onTransitionEnd(c2359411HHk.LJJ);
                    }
                }
            }, this.LJJIIJZLJL);
            return;
        }
        super.onGestureEnd(detector);
    }

    public final void LJIIJJI(boolean z) {
        this.LJJ = 2;
        this.LJIJJLI = true;
        this.LJJI.set(this.LJII);
        if (z) {
            this.LJJI.postTranslate(this.LJFF.centerX() - this.LJI.centerX(), this.LJFF.centerY() - this.LJI.centerY());
            Matrix matrix = this.LJJI;
            float f = this.LJJIII;
            matrix.postScale(f, f, this.LJFF.centerX(), this.LJFF.centerY());
        } else {
            Matrix matrix2 = this.LJJI;
            float f2 = this.LJJIII;
            matrix2.postScale(f2, f2, this.LJI.centerX(), this.LJI.centerY());
        }
        Iterator<InterfaceC2359391HHi> it = this.LJIL.iterator();
        while (it.hasNext()) {
            it.next().onTransitionBegin(this.LJJ);
        }
        LJIIIZ(this.LJJI, this.LJJIIZ, new Runnable() { // from class: X.1HHj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2359411HHk c2359411HHk = this.a;
                Iterator<InterfaceC2359391HHi> it2 = c2359411HHk.LJIL.iterator();
                while (it2.hasNext()) {
                    it2.next().onTransitionEnd(c2359411HHk.LJJ);
                }
            }
        }, this.LJJIIJZLJL);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007d A[PHI: r1
      0x007d: PHI (r1v3 float) = (r1v2 float), (r1v7 float) binds: [B:23:0x0074, B:25:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.preview.ZoomableControllerImp
    /* renamed from: LJII */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onGestureUpdate(X.C2359451HHo r9) {
        /*
            r8 = this;
            java.lang.String r0 = "detector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = r8.LJIJJLI
            if (r0 != 0) goto Lb9
            android.animation.ValueAnimator r0 = r8.LJIILLIIL
            boolean r0 = r0.isRunning()
            r5 = 1
            if (r0 != 0) goto Lb9
            android.widget.Scroller r0 = r8.LJIJI
            boolean r0 = r0.computeScrollOffset()
            if (r0 != 0) goto Lb9
            boolean r0 = r8.LJJIIZI
            r3 = 3
            if (r0 == 0) goto L4e
            int r1 = r9.LJIIJJI
            r0 = 4
            if (r1 != r0) goto L4e
            boolean r0 = r8.LJJIFFI
            if (r0 == 0) goto L4e
            int r1 = r8.LJJ
            r0 = -1
            if (r1 != r0) goto L4e
            r8.LJJ = r3
            android.graphics.Matrix r1 = r8.LJJII
            android.graphics.Matrix r0 = r8.LJII
            r1.set(r0)
            java.util.LinkedHashSet<X.1HHi> r0 = r8.LJIL
            java.util.Iterator r2 = r0.iterator()
        L3c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L4e
            java.lang.Object r1 = r2.next()
            X.1HHi r1 = (X.InterfaceC2359391HHi) r1
            int r0 = r8.LJJ
            r1.onTransitionBegin(r0)
            goto L3c
        L4e:
            int r0 = r8.LJJ
            if (r0 != r3) goto Lb6
            android.graphics.Matrix r7 = r8.LJII
            java.lang.String r0 = "getActiveTransform(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            android.graphics.RectF r4 = r8.LJFF
            android.graphics.Matrix r0 = r8.LJJII
            r7.set(r0)
            X.1HHo r0 = r8.LIZ
            float r6 = r0.LJFF
            X.1H1D r3 = r8.LJJIIJ
            float r2 = (float) r5
            X.1HHo r0 = r3.LIZ
            float r1 = r0.LJFF
            int r0 = r3.LIZIZ
            float r0 = (float) r0
            float r1 = r1 / r0
            float r2 = r2 - r1
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 > 0) goto L7d
            r1 = 1050253722(0x3e99999a, float:0.3)
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 >= 0) goto L7e
        L7d:
            r2 = r1
        L7e:
            float r1 = r4.centerX()
            float r0 = r4.centerY()
            r7.postScale(r2, r2, r1, r0)
            java.util.LinkedHashSet<X.1HHi> r0 = r8.LJIL
            java.util.Iterator r5 = r0.iterator()
        L8f:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lab
            java.lang.Object r4 = r5.next()
            X.1HHi r4 = (X.InterfaceC2359391HHi) r4
            int r3 = r8.LJJ
            X.1H1D r2 = r8.LJJIIJ
            X.1HHo r0 = r2.LIZ
            float r1 = r0.LJFF
            int r0 = r2.LIZIZ
            float r0 = (float) r0
            float r1 = r1 / r0
            r4.onTransitionChanged(r3, r1)
            goto L8f
        Lab:
            X.1HHo r0 = r8.LIZ
            float r0 = r0.LJ
            r7.postTranslate(r0, r6)
            r8.LIZIZ()
            return
        Lb6:
            super.onGestureUpdate(r9)
        Lb9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2359411HHk.onGestureUpdate(X.1HHo):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2359411HHk(Context context, C2359451HHo transformGestureDetector) {
        super(context, transformGestureDetector);
        Intrinsics.checkNotNullParameter(transformGestureDetector, "transformGestureDetector");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJIL = new LinkedHashSet<>();
        this.LJJ = -1;
        this.LJJI = new Matrix();
        this.LJJIFFI = true;
        this.LJJII = new Matrix();
        this.LJJIII = 1.0f;
        this.LJJIIJ = new C1H1D(context, transformGestureDetector);
        this.LJJIIJZLJL = new AUListenerS233S0100000_51(this, 0);
        this.LJJIIZI = true;
        this.LJJIJ = true;
    }
}
