package X;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.bytedance.android.shopping.anchorv4.dto.base.Radius;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D4r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337460D4r {
    public final View LIZ;
    public Radius LIZIZ;
    public final Path LIZJ;
    public final RectF LIZLLL;
    public final float[] LJ;
    public boolean LJFF;

    public final void LIZLLL(Canvas canvas) {
        if (this.LJFF) {
            if (canvas != null) {
                canvas.restore();
            }
            this.LJFF = false;
        }
    }

    public C337460D4r(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZJ = new Path();
        this.LIZLLL = new RectF();
        this.LJ = new float[8];
    }

    public static boolean LIZIZ(Radius radius) {
        if (radius.getTopLeft() <= 0 && radius.getTopRight() <= 0 && radius.getBottomLeft() <= 0 && radius.getBottomRight() <= 0) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(Radius radius) {
        if (radius.getTopLeft() == radius.getTopRight() && radius.getTopLeft() == radius.getBottomLeft() && radius.getTopLeft() == radius.getBottomRight()) {
            return true;
        }
        return false;
    }

    public final void LJ(Canvas canvas) {
        Radius radius = this.LIZIZ;
        if (radius != null && (!LIZ(radius)) && LIZIZ(radius)) {
            if (canvas != null) {
                canvas.save();
            }
            this.LJFF = true;
            if (canvas != null) {
                canvas.clipPath(this.LIZJ);
            }
        }
    }

    public final void LJFF(final Radius radius) {
        this.LIZIZ = radius;
        if (radius != null && LIZIZ(radius) && LIZ(radius)) {
            this.LIZ.setClipToOutline(true);
            this.LIZ.setOutlineProvider(new ViewOutlineProvider(radius) { // from class: X.0D4q
                public final Radius LIZ;

                {
                    Intrinsics.checkNotNullParameter(radius, "radius");
                    this.LIZ = radius;
                }

                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRoundRect(new Rect(0, 0, view.getWidth(), view.getHeight()), C357840Dtj.LIZIZ(Integer.valueOf(this.LIZ.getTopLeft())));
                }
            });
        } else {
            this.LIZ.setClipToOutline(false);
        }
        this.LIZ.invalidate();
    }

    public final void LIZJ(int i, int i2) {
        Radius radius = this.LIZIZ;
        if (radius != null) {
            this.LIZJ.reset();
            if (LIZIZ(radius)) {
                this.LIZLLL.set(0.0f, 0.0f, i, i2);
                this.LJ[0] = C357840Dtj.LIZIZ(Integer.valueOf(radius.getTopLeft()));
                this.LJ[1] = C357840Dtj.LIZIZ(Integer.valueOf(radius.getTopLeft()));
                this.LJ[2] = C357840Dtj.LIZIZ(Integer.valueOf(radius.getTopRight()));
                this.LJ[3] = C357840Dtj.LIZIZ(Integer.valueOf(radius.getTopRight()));
                this.LJ[4] = C357840Dtj.LIZIZ(Integer.valueOf(radius.getBottomRight()));
                this.LJ[5] = C357840Dtj.LIZIZ(Integer.valueOf(radius.getBottomRight()));
                this.LJ[6] = C357840Dtj.LIZIZ(Integer.valueOf(radius.getBottomLeft()));
                this.LJ[7] = C357840Dtj.LIZIZ(Integer.valueOf(radius.getBottomLeft()));
                this.LIZJ.addRoundRect(this.LIZLLL, this.LJ, Path.Direction.CW);
            }
        }
    }
}
