package X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XCs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C849150XCs extends BitmapDrawable {
    public final float LIZ;
    public final Rect LIZIZ;

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int iWidth;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Rect rect = this.LIZIZ;
        rect.left = getBounds().left;
        rect.top = getBounds().top;
        rect.right = getBounds().right;
        if (this.LIZ == 0.0f) {
            iWidth = getBounds().bottom;
        } else {
            iWidth = (int) (getBounds().width() / this.LIZ);
        }
        rect.bottom = iWidth;
        DitoUIUtils ditoUIUtils = DitoUIUtils.INSTANCE;
        Bitmap bitmap = getBitmap();
        Intrinsics.checkNotNullExpressionValue(bitmap, "getBitmap(...)");
        Rect rect2 = this.LIZIZ;
        ditoUIUtils.getClass();
        DitoUIUtils.LIZJ(canvas, bitmap, null, rect2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C849150XCs(Resources res, Bitmap bitmap) {
        super(res, bitmap);
        Intrinsics.checkNotNullParameter(res, "res");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.LIZ = 1.0f;
        this.LIZIZ = new Rect();
        Float fValueOf = Float.valueOf(bitmap.getHeight());
        if (fValueOf.floatValue() != 0.0f) {
            this.LIZ = bitmap.getWidth() / fValueOf.floatValue();
        }
    }
}
