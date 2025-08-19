package X;

import android.graphics.Matrix;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;

/* renamed from: X.0YSi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C878690YSi {
    public static void LIZIZ(float f, int i, int i2, TextureView textureView) {
        float f2;
        if (i2 > 0 && i > 0 && f > 0.0f) {
            float f3 = i2 / i;
            float f4 = 1.0f;
            if (f3 > f) {
                float f5 = f3 / f;
                f2 = 1.0f;
                f4 = f5;
            } else {
                f2 = f / f3;
            }
            int i3 = i / 2;
            int i4 = i2 / 2;
            if (textureView != null) {
                Matrix matrix = new Matrix();
                matrix.setScale(f4, f2, i3, i4);
                textureView.setTransform(matrix);
            }
        }
    }

    public static void LIZ(View view, int i, int i2, int i3, int i4) {
        if (i2 <= 0 || i <= 0 || i3 <= 0 || i4 <= 0 || !(view.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = (int) (i * ((i4 * 1.0f) / i3));
        layoutParams.addRule(13);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public static void LIZJ(View view, int i, int i2, int i3, int i4) {
        if (i2 <= 0 || i <= 0 || i3 <= 0 || i4 <= 0 || !(view.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = (int) (i * ((i4 * 1.0f) / i3));
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }
}
