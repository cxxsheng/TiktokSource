package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.live.photoviewer.ZoomableControllerImp;

/* renamed from: X.0X3i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC846710X3i implements InterfaceC846790X3q<C846740X3l> {
    public final C846740X3l a;
    public InterfaceC846850X3w b;
    public boolean c;
    public float f;
    public float g;
    public boolean d = true;
    public boolean e = true;
    public final RectF h = new RectF();
    public final RectF i = new RectF();
    public final RectF j = new RectF();
    public final Matrix k = new Matrix();
    public final Matrix l = new Matrix();

    /* renamed from: m, reason: collision with root package name */
    public final float[] f2417m = new float[9];

    public final void LIZIZ() {
        this.k.mapRect(this.j, this.i);
        InterfaceC846850X3w interfaceC846850X3w = this.b;
        if (interfaceC846850X3w != null && this.c) {
            interfaceC846850X3w.LIZ();
        }
    }

    public final void LJ() {
        RectF rectF = this.h;
        RectF rectF2 = this.i;
        if (rectF2.width() <= rectF.width() && rectF2.height() <= rectF.height()) {
            this.g = Math.max(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
        } else {
            this.g = Math.max(rectF2.width() / rectF.width(), rectF2.height() / rectF.height());
        }
    }

    public AbstractC846710X3i(C846740X3l c846740X3l) {
        this.a = c846740X3l;
        c846740X3l.a = this;
    }

    public final void LIZLLL(boolean z) {
        this.c = z;
        if (!z) {
            ZoomableControllerImp zoomableControllerImp = (ZoomableControllerImp) this;
            zoomableControllerImp.LJIILL();
            if (zoomableControllerImp.y.computeScrollOffset()) {
                zoomableControllerImp.y.forceFinished(true);
            }
            zoomableControllerImp.r.reset();
            zoomableControllerImp.q.reset();
            zoomableControllerImp.k.reset();
            zoomableControllerImp.LIZIZ();
        }
    }
}
