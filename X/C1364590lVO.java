package X;

import android.view.MotionEvent;
import android.view.ViewGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lVO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1364590lVO implements InterfaceC1667240tNX {
    public final float LIZ;
    public float LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;
    public int LJI;
    public Function0<Unit> LJII;

    public C1364590lVO(float f) {
        this.LIZ = f;
    }

    @Override // X.InterfaceC1667240tNX
    public final boolean LIZIZ(MotionEvent motionEvent, ViewGroup view) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(view, "view");
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getActionMasked());
        } else {
            numValueOf = null;
        }
        boolean z = true;
        if (numValueOf != null && (numValueOf.intValue() == 1 || numValueOf.intValue() == 3)) {
            if (this.LJI == 0) {
                z = false;
            }
            this.LIZIZ = 0.0f;
            this.LIZJ = 0.0f;
            this.LIZLLL = 0.0f;
            this.LJ = 0.0f;
            this.LJI = 0;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    @Override // X.InterfaceC1667240tNX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(android.view.MotionEvent r6, android.view.ViewGroup r7) {
        /*
            r5 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r3 = 0
            if (r6 != 0) goto L9
            return r3
        L9:
            int r2 = r6.getActionMasked()
            r1 = 1
            if (r2 == 0) goto L72
            if (r2 == r1) goto L68
            r0 = 2
            if (r2 == r0) goto L19
            r0 = 3
            if (r2 == r0) goto L68
        L18:
            return r3
        L19:
            int r0 = r5.LJI
            if (r0 == 0) goto L1e
            return r1
        L1e:
            float r2 = r6.getX()
            float r0 = r5.LIZIZ
            float r2 = r2 - r0
            r5.LIZLLL = r2
            float r2 = r6.getY()
            float r0 = r5.LIZJ
            float r2 = r2 - r0
            r5.LJ = r2
            float r0 = r5.LIZLLL
            float r0 = java.lang.Math.abs(r0)
            r5.LJFF = r0
            float r0 = r5.LJ
            float r4 = java.lang.Math.abs(r0)
            float r2 = r5.LJ
            float r0 = r5.LIZ
            float r0 = -r0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L4f
            float r0 = r5.LJFF
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 <= 0) goto L4f
            r5.LJI = r1
        L4f:
            int r0 = r5.LJI
            if (r0 == 0) goto L18
            android.view.ViewParent r0 = r7.getParent()
            if (r0 == 0) goto L5c
            r0.requestDisallowInterceptTouchEvent(r1)
        L5c:
            int r0 = r5.LJI
            if (r0 != r1) goto L67
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r5.LJII
            if (r0 == 0) goto L67
            r0.invoke()
        L67:
            return r1
        L68:
            android.view.ViewParent r0 = r7.getParent()
            if (r0 == 0) goto L18
            r0.requestDisallowInterceptTouchEvent(r3)
            return r3
        L72:
            float r0 = r6.getX()
            r5.LIZIZ = r0
            float r0 = r6.getY()
            r5.LIZJ = r0
            android.view.ViewParent r0 = r7.getParent()
            if (r0 == 0) goto L18
            r0.requestDisallowInterceptTouchEvent(r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1364590lVO.LIZ(android.view.MotionEvent, android.view.ViewGroup):boolean");
    }
}
