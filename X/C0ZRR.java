package X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZRR, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZRR {
    public final View LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Bitmap LIZ() {
        int width = (this.LIZ.getWidth() - this.LIZIZ) / 10;
        int height = (this.LIZ.getHeight() - this.LIZJ) / 10;
        if (width > 0 && height > 0) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.RGB_565);
        }
        return null;
    }

    public final Rect LIZIZ() {
        int i;
        int i2;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LIZ, iArr);
        int i3 = this.LIZIZ;
        if (i3 >= 0) {
            i = iArr[0] + i3;
        } else {
            i = iArr[0];
        }
        int i4 = this.LIZJ;
        if (i4 >= 0) {
            i2 = iArr[1] + i4;
        } else {
            i2 = iArr[1];
        }
        int width = iArr[0] + this.LIZ.getWidth();
        int height = iArr[1] + this.LIZ.getHeight();
        if (i < width && i2 < height) {
            return new Rect(i, i2, width, height);
        }
        return null;
    }

    public C0ZRR(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = 0;
        this.LIZJ = i;
    }
}
