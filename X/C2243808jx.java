package X;

import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import kotlin.jvm.JvmStatic;

/* renamed from: X.08jx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2243808jx {
    @JvmStatic
    public static final Rect LIZ(View view, int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int width = view.getWidth();
        int height = view.getHeight();
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr2);
        int i3 = iArr2[0];
        int i4 = iArr2[1];
        Rect rect = new Rect(i3, i4, width + i3, height + i4);
        rect.height();
        int iWidth = rect.width();
        int[] iArr3 = {rect.centerX(), rect.centerY()};
        int i5 = rect.left;
        Rect rect2 = new Rect();
        int i6 = iArr3[1];
        int i7 = ((int) (iWidth * (i2 / i))) / 2;
        rect2.set(i5, i6 - i7, iWidth + i5, i6 + i7);
        return rect2;
    }
}
