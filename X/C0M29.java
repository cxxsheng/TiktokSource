package X;

import android.graphics.Rect;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;

/* renamed from: X.0M29, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class C0M29 {
    public abstract View LIZ();

    public final Rect LIZIZ() {
        View viewLIZ = LIZ();
        if (viewLIZ != null && ViewCompat.isAttachedToWindow(viewLIZ)) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLIZ, iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            return new Rect(i, i2, (int) (i + (viewLIZ.getWidth() * viewLIZ.getScaleX())), (int) (i2 + (viewLIZ.getHeight() * viewLIZ.getScaleY())));
        }
        return null;
    }
}
