package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;

/* renamed from: X.0Vvn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817760Vvn {
    public static Context LIZ() {
        return C840820Wrt.LIZJ();
    }

    public static Resources LJ() {
        return LIZ().getResources();
    }

    public static int LIZIZ(int i) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(LJ(), i);
    }

    public static int LIZJ(int i) {
        return LJ().getDimensionPixelSize(i);
    }

    public static Drawable LIZLLL(int i) {
        return LJ().getDrawable(i);
    }

    public static String LJFF(int i) {
        return LJ().getString(i);
    }
}
