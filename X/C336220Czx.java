package X;

import android.graphics.Point;
import android.view.View;
import com.GlobalProxyLancet;

/* renamed from: X.0Czx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336220Czx {
    public static final /* synthetic */ int LIZ = 0;

    public static Point LIZ(int i, int i2, View view) {
        int[] iArr = C332600Cu7.LIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        return new Point(iArr[0] + i, (iArr[1] + i2) - C332600Cu7.LIZ());
    }
}
