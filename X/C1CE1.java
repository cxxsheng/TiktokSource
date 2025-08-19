package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.lynx.animax.UIAnimaX;
import com.lynx.tasm.behavior.ui.utils.BackgroundDrawable;
import defpackage.v2;

/* renamed from: X.1CE1, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CE1 extends FrameLayout {
    public final C1CE3 a;
    public final TextureViewSurfaceTextureListenerC2349141Gqj b;

    public TextureViewSurfaceTextureListenerC2349141Gqj getAnimaXView() {
        return this.b;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Bitmap bitmap;
        BackgroundDrawable drawable;
        UIAnimaX uIAnimaX = ((C1CE2) this.a).LIZ;
        if (uIAnimaX.getLynxBackground() != null && (drawable = uIAnimaX.getLynxBackground().getDrawable()) != null) {
            Path innerClipPathForBorderRadius = drawable.getInnerClipPathForBorderRadius();
            if (innerClipPathForBorderRadius != null) {
                canvas.clipPath(innerClipPathForBorderRadius);
            } else if (uIAnimaX.getSkewX() != 0.0f || uIAnimaX.getSkewY() != 0.0f) {
                canvas.clipRect(uIAnimaX.getClipBounds());
            }
        }
        super.dispatchDraw(canvas);
        if (!canvas.isHardwareAccelerated() && ((C1CE2) this.a).LIZ.i && (bitmap = this.b.getBitmap()) != null) {
            canvas.drawBitmap(bitmap, getPaddingLeft(), getPaddingTop(), (Paint) null);
        }
    }

    public C1CE1(TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj, C1CE2 c1ce2) {
        super(textureViewSurfaceTextureListenerC2349141Gqj.getContext());
        this.a = c1ce2;
        this.b = textureViewSurfaceTextureListenerC2349141Gqj;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textureViewSurfaceTextureListenerC2349141Gqj, new FrameLayout.LayoutParams(-1, -1));
        addView(textureViewSurfaceTextureListenerC2349141Gqj);
    }
}
