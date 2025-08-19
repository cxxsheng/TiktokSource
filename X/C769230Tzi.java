package X;

import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tzi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C769230Tzi {
    public final View LIZ;
    public final Rect LIZIZ;
    public final Rect LIZJ;
    public final int[] LIZLLL;

    public C769230Tzi(View container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = container;
        this.LIZIZ = new Rect();
        this.LIZJ = new Rect();
        this.LIZLLL = new int[2];
    }

    public final void LIZ(Rect rect, View view) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (width == 0 || height == 0) {
            rect.set(0, 0, 0, 0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, this.LIZLLL);
        int[] iArr = this.LIZLLL;
        int i = iArr[0];
        int i2 = iArr[1];
        rect.set(i, i2, width + i, height + i2);
    }
}
