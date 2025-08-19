package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607140rob extends C1607130roa {
    public int LJIIZILJ;
    public final Lazy LJIJ;
    public float LJIJI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1607140rob(Bitmap bitmap) {
        super(bitmap);
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.LJIIZILJ = 153;
        this.LJIJ = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS330S0000000_32.get$arr$(329));
        this.LJIJI = 1.0f;
        RectF rectF = this.LJFF;
        rectF.right = rectF.left;
        rectF.bottom = rectF.top;
    }

    @Override // com.ss.ugc.live.barrage.barrage.AbsBarrage
    public final void LJI(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.LJI == AbsBarrage.State.VISIBLE && !this.LJIILLIIL.isRecycled()) {
            LJIIIIZZ().setAlpha(this.LJIIZILJ);
            float fWidth = this.LJFF.width();
            float fHeight = this.LJFF.height();
            float f = 2;
            float f2 = fWidth / f;
            float f3 = fHeight / f;
            ((Matrix) this.LJIJ.getValue()).setRotate(0.0f, f2, f3);
            Matrix matrix = (Matrix) this.LJIJ.getValue();
            float f4 = this.LJIJI;
            matrix.postScale(f4, f4);
            Matrix matrix2 = (Matrix) this.LJIJ.getValue();
            RectF rectF = this.LJFF;
            float f5 = rectF.left;
            float f6 = 1 - this.LJIJI;
            matrix2.postTranslate((f5 + ((fWidth * 0.5f) * f6)) - f2, (rectF.top + ((fHeight * 0.5f) * f6)) - f3);
            canvas.drawBitmap(this.LJIILLIIL, (Matrix) this.LJIJ.getValue(), LJIIIIZZ());
        }
    }
}
