package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.bytedance.live.artist.render.RenderEntity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rfw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1601770rfw extends AbstractC1601750rfu {
    public Paint LIZLLL;
    public final Rect LJ = new Rect();
    public final Rect LJFF = new Rect();
    public final int LJI;
    public final int LJII;
    public final Bitmap LJIIIIZZ;
    public final InterfaceC1602100rgT LJIIIZ;
    public final boolean LJIIJ;

    @Override // X.AbstractC1601660rfl
    public final void LIZLLL() {
        this.LJIIIZ.LIZIZ(this.LJIIIIZZ);
    }

    @Override // X.AbstractC1601740rft, X.AbstractC1601660rfl
    public final void LJ() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.LIZLLL = paint;
        if (!this.LJIIJ) {
            float f = this.LJI;
            float f2 = this.LJII;
            RenderEntity renderEntity = this.LIZ;
            if (renderEntity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entity");
            }
            C1601790rfy c1601790rfy = renderEntity.LIZJ;
            c1601790rfy.a = f;
            c1601790rfy.b = f2;
        }
        int i = this.LJI;
        int i2 = this.LJII;
        C1601790rfy c1601790rfy2 = this.LIZIZ;
        c1601790rfy2.a = i;
        c1601790rfy2.b = i2;
        this.LJ.set(0, 0, i, i2);
    }

    @Override // X.AbstractC1601660rfl
    public final void LJFF() {
        int i;
        this.LJFF.set(this.LJ);
        RenderEntity renderEntity = this.LIZ;
        if (renderEntity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entity");
        }
        C1601840rg3 c1601840rg3 = renderEntity.LIZLLL;
        this.LJFF.offset((int) c1601840rg3.a, (int) c1601840rg3.b);
        RenderEntity renderEntity2 = this.LIZ;
        if (renderEntity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entity");
        }
        C1599510rcI c1599510rcI = (C1599510rcI) renderEntity2.LJ(C1599510rcI.class);
        if (c1599510rcI != null) {
            i = c1599510rcI.a;
        } else {
            i = 255;
        }
        Paint paint = this.LIZLLL;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bitmapPaint");
        }
        paint.setAlpha(i);
        Canvas canvas = this.LIZJ;
        if (canvas != null) {
            Bitmap bitmap = this.LJIIIIZZ;
            Rect rect = this.LJ;
            Rect rect2 = this.LJFF;
            Paint paint2 = this.LIZLLL;
            if (paint2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bitmapPaint");
            }
            canvas.drawBitmap(bitmap, rect, rect2, paint2);
        }
    }

    public C1601770rfw(int i, int i2, Bitmap bitmap, InterfaceC1602100rgT interfaceC1602100rgT, boolean z) {
        this.LJI = i;
        this.LJII = i2;
        this.LJIIIIZZ = bitmap;
        this.LJIIIZ = interfaceC1602100rgT;
        this.LJIIJ = z;
    }
}
