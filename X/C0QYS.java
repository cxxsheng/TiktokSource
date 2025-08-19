package X;

import android.graphics.Rect;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;

/* renamed from: X.0QYS, reason: invalid class name */
/* loaded from: classes9.dex */
public abstract class C0QYS {
    public abstract View LIZ();

    public final Rect LIZJ() {
        View viewLIZ = LIZ();
        if (viewLIZ != null && ViewCompat.isAttachedToWindow(viewLIZ)) {
            Rect rect = new Rect();
            viewLIZ.getGlobalVisibleRect(rect);
            return rect;
        }
        return null;
    }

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
