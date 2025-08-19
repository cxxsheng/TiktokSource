package X;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;
import android.view.View;

/* renamed from: X.1CIH, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CIH implements C18X9 {
    public final boolean LIZ(View view) {
        if (Build.VERSION.SDK_INT < 31) {
            return false;
        }
        view.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(10.0f, 10.0f, Shader.TileMode.CLAMP), RenderEffect.createColorFilterEffect(new PorterDuffColorFilter(Color.argb(178, 0, 0, 0), PorterDuff.Mode.SRC_OVER))));
        return true;
    }
}
