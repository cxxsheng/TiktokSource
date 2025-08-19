package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import java.util.LinkedList;

/* renamed from: X.1APb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2183041APb extends AppCompatImageView {
    public View.OnClickListener a;
    public View.OnLongClickListener b;
    public final Matrix c;
    public int d;
    public int e;
    public boolean f;
    public final PointF g;
    public final PointF h;
    public float i;
    public C2183071APe j;
    public C183V k;
    public final GestureDetector l;

    public final void LJ() {
    }

    public RectF getMask() {
        return null;
    }

    public float getMaxScale() {
        return 4.0f;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
    }

    public int getPinchMode() {
        return this.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void LIZJ() {
        C2183071APe c2183071APe = this.j;
        if (c2183071APe != null) {
            c2183071APe.cancel();
            this.j = null;
        }
        C183V c183v = this.k;
        if (c183v != null) {
            c183v.cancel();
            this.k = null;
        }
    }

    public final boolean LJIIJJI() {
        if (getDrawable() != null && getDrawable().getIntrinsicWidth() > 0 && getDrawable().getIntrinsicHeight() > 0 && getWidth() > 0 && getHeight() > 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.a = onClickListener;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.b = onLongClickListener;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (LJIIJJI()) {
            Matrix matrixLIZJ = C2183061APd.LIZJ();
            Matrix matrixLJIIJ = LJIIJ(matrixLIZJ);
            matrixLJIIJ.postConcat(this.c);
            setImageMatrix(matrixLJIIJ);
            C2183061APd.LIZIZ(matrixLIZJ);
        }
        super.onDraw(canvas);
    }

    public C2183041APb(Context context) {
        super(context);
        this.c = new Matrix();
        this.d = 0;
        this.f = false;
        this.g = new PointF();
        this.h = new PointF();
        this.i = 0.0f;
        this.l = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.1APc
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                C2183041APb c2183041APb = this.a;
                View.OnLongClickListener onLongClickListener = c2183041APb.b;
                if (onLongClickListener != null) {
                    onLongClickListener.onLongClick(c2183041APb);
                }
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                C2183041APb c2183041APb = this.a;
                View.OnClickListener onClickListener = c2183041APb.a;
                if (onClickListener != null) {
                    onClickListener.onClick(c2183041APb);
                    return true;
                }
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a6  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x00b3  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x00d5  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x00e6  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00f3  */
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onDoubleTap(android.view.MotionEvent r17) {
                /*
                    Method dump skipped, instructions count: 279
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2183051APc.onDoubleTap(android.view.MotionEvent):boolean");
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                C2183041APb c2183041APb = this.a;
                if (c2183041APb.d == 0) {
                    C2183071APe c2183071APe = c2183041APb.j;
                    if (c2183071APe == null || !c2183071APe.isRunning()) {
                        C2183041APb c2183041APb2 = this.a;
                        if (c2183041APb2.LJIIJJI()) {
                            c2183041APb2.LIZJ();
                            C183V c183v = new C183V(c2183041APb2, f / 60.0f, f2 / 60.0f);
                            c2183041APb2.k = c183v;
                            c183v.start();
                            return true;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
        });
        super.setScaleType(ImageView.ScaleType.MATRIX);
    }

    public final RectF LJIIIIZZ(RectF rectF) {
        if (rectF == null) {
            rectF = new RectF();
        } else {
            rectF.setEmpty();
        }
        if (!LJIIJJI()) {
            return rectF;
        }
        Matrix matrixLIZJ = C2183061APd.LIZJ();
        LJIIJ(matrixLIZJ).postConcat(this.c);
        rectF.set(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
        matrixLIZJ.mapRect(rectF);
        C2183061APd.LIZIZ(matrixLIZJ);
        return rectF;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (this.d == 2) {
            return true;
        }
        RectF rectFLJIIIIZZ = LJIIIIZZ(null);
        if (rectFLJIIIIZZ.isEmpty()) {
            return false;
        }
        if (i > 0) {
            if (rectFLJIIIIZZ.right > getWidth()) {
                return true;
            }
            return false;
        }
        if (rectFLJIIIIZZ.left < 0.0f) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        if (this.d == 2) {
            return true;
        }
        RectF rectFLJIIIIZZ = LJIIIIZZ(null);
        if (rectFLJIIIIZZ.isEmpty()) {
            return false;
        }
        if (i > 0) {
            if (rectFLJIIIIZZ.bottom > getHeight()) {
                return true;
            }
            return false;
        }
        if (rectFLJIIIIZZ.top < 0.0f) {
            return true;
        }
        return false;
    }

    public final Matrix LJIIJ(Matrix matrix) {
        float f;
        if (matrix == null) {
            matrix = new Matrix();
        } else {
            matrix.reset();
        }
        if (LJIIJJI()) {
            float intrinsicWidth = getDrawable().getIntrinsicWidth();
            float intrinsicHeight = getDrawable().getIntrinsicHeight();
            C2183101APh c2183101APh = C2183061APd.LIZIZ;
            RectF rectFLIZJ = c2183101APh.LIZJ();
            float f2 = 0.0f;
            rectFLIZJ.set(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
            float width = getWidth();
            float height = getHeight();
            RectF rectFLIZJ2 = c2183101APh.LIZJ();
            rectFLIZJ2.set(0.0f, 0.0f, width, height);
            if (rectFLIZJ.height() <= rectFLIZJ2.width() && rectFLIZJ.width() <= rectFLIZJ2.width()) {
                int intrinsicWidth2 = getDrawable().getIntrinsicWidth();
                int intrinsicHeight2 = getDrawable().getIntrinsicHeight();
                int width2 = getWidth();
                int height2 = getHeight();
                if (intrinsicWidth2 < width2) {
                    f = (width2 / 2.0f) - (intrinsicWidth2 / 2.0f);
                } else {
                    f = 0.0f;
                }
                if (intrinsicHeight2 < height2) {
                    f2 = (height2 / 2.0f) - (intrinsicHeight2 / 2.0f);
                }
                matrix.setRectToRect(rectFLIZJ, rectFLIZJ, Matrix.ScaleToFit.CENTER);
                matrix.postTranslate(f, f2);
            } else {
                matrix.setRectToRect(rectFLIZJ, rectFLIZJ2, Matrix.ScaleToFit.CENTER);
            }
            if (((LinkedList) c2183101APh.LIZIZ).size() < c2183101APh.LIZ) {
                ((LinkedList) c2183101APh.LIZIZ).offer(rectFLIZJ2);
            }
            if (((LinkedList) c2183101APh.LIZIZ).size() < c2183101APh.LIZ) {
                ((LinkedList) c2183101APh.LIZIZ).offer(rectFLIZJ);
            }
        }
        return matrix;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0228  */
    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2183041APb.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILIIL(float r10, float r11) {
        /*
            r9 = this;
            boolean r0 = r9.LJIIJJI()
            r8 = 0
            if (r0 != 0) goto L8
            return r8
        L8:
            X.1APh r2 = X.C2183061APd.LIZIZ
            java.lang.Object r1 = r2.LIZJ()
            android.graphics.RectF r1 = (android.graphics.RectF) r1
            r9.LJIIIIZZ(r1)
            int r0 = r9.getWidth()
            float r5 = (float) r0
            int r0 = r9.getHeight()
            float r3 = (float) r0
            float r4 = r1.right
            float r7 = r1.left
            float r0 = r4 - r7
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            r6 = 0
            if (r0 < 0) goto L8b
            float r0 = r7 + r10
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 <= 0) goto L7e
            int r0 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r0 >= 0) goto L8b
            float r10 = -r7
        L33:
            float r5 = r1.bottom
            float r4 = r1.top
            float r0 = r5 - r4
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 < 0) goto L7c
            float r0 = r4 + r11
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 <= 0) goto L6f
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 >= 0) goto L7c
            float r11 = -r4
        L48:
            java.util.Queue<T> r0 = r2.LIZIZ
            java.util.LinkedList r0 = (java.util.LinkedList) r0
            int r3 = r0.size()
            int r0 = r2.LIZ
            if (r3 >= r0) goto L5b
            java.util.Queue<T> r0 = r2.LIZIZ
            java.util.LinkedList r0 = (java.util.LinkedList) r0
            r0.offer(r1)
        L5b:
            android.graphics.Matrix r0 = r9.c
            r0.postTranslate(r10, r11)
            r9.LJ()
            r9.invalidate()
            int r0 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r0 != 0) goto L8d
            int r0 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r0 != 0) goto L8d
            return r8
        L6f:
            float r0 = r5 + r11
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L48
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 <= 0) goto L7c
            float r11 = r3 - r5
            goto L48
        L7c:
            r11 = 0
            goto L48
        L7e:
            float r0 = r4 + r10
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L33
            int r0 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r0 <= 0) goto L8b
            float r10 = r5 - r4
            goto L33
        L8b:
            r10 = 0
            goto L33
        L8d:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2183041APb.LJIILIIL(float, float):boolean");
    }

    public final void LJIIL(float f, float f2, float f3, float f4) {
        float[] fArr;
        float f5 = f - f3;
        float f6 = f2 - f4;
        this.i = C2183061APd.LIZ(this.c)[0] / ((float) Math.sqrt((f5 * f5) + (f6 * f6)));
        float[] fArr2 = {(f + f3) / 2.0f, (f2 + f4) / 2.0f};
        Matrix matrix = this.c;
        if (matrix != null) {
            fArr = new float[2];
            Matrix matrixLIZJ = C2183061APd.LIZJ();
            matrix.invert(matrixLIZJ);
            matrixLIZJ.mapPoints(fArr, fArr2);
            C2183061APd.LIZIZ(matrixLIZJ);
        } else {
            fArr = new float[2];
        }
        this.h.set(fArr[0], fArr[1]);
    }
}
