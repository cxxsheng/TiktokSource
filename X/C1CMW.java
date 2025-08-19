package X;

import android.graphics.Color;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CMW, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CMW extends ShapeDrawable {
    public final C1CMX LIZ;
    public float LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;
    public float LJI;
    public float LJII;

    public C1CMW(C1CMX params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
        LIZ(params);
    }

    public final void LIZ(C1CMX params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZ.length == 0) {
            return;
        }
        float f = params.LJ;
        this.LJII = f;
        float f2 = params.LIZJ;
        float f3 = params.LIZLLL;
        float fAlpha = Color.alpha(params.LJI) / 255;
        this.LIZIZ = f;
        this.LIZJ = f;
        this.LIZLLL = f;
        this.LJ = f;
        boolean z = params.LJFF;
        if (z) {
            this.LIZIZ = 0.0f;
            this.LIZJ = 0.0f;
        }
        if (params.LJII) {
            this.LIZIZ = 0.0f;
        }
        if (params.LJIIIZ) {
            this.LIZJ = 0.0f;
        }
        if (params.LJIIIIZZ) {
            this.LIZLLL = 0.0f;
        }
        if (params.LJIIJ) {
            this.LJ = 0.0f;
        }
        this.LJFF = f2;
        this.LJI = f3;
        if (params.LIZJ != 0 && !z) {
            this.LIZIZ -= f2;
            this.LIZJ += f2;
            float f4 = fAlpha * f2;
            float f5 = f4 / 2;
            this.LJII = f - f5;
            this.LJFF = (f2 - f4) + f5;
        }
        if (params.LIZLLL != 0) {
            this.LIZLLL -= f3;
            this.LJ += f3;
            float f6 = fAlpha * f3;
            float f7 = f6 / 2;
            this.LJII = f - f7;
            this.LJI = (f3 - f6) + f7;
        }
        getPaint().setAntiAlias(true);
        getPaint().setColor(params.LIZIZ);
        getPaint().setShadowLayer(this.LJII, this.LJFF, this.LJI, params.LJI);
        setShape(new RoundRectShape(params.LIZ, null, null));
    }
}
