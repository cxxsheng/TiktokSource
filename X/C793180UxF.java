package X;

import android.util.DisplayMetrics;
import com.GlobalProxyLancet;

/* renamed from: X.0UxF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793180UxF {
    public static final int LIZ = (int) C677640QbH.LIZIZ(248);
    public static final int LIZIZ = (int) C677640QbH.LIZIZ(4);
    public static final int LIZJ = (int) C677640QbH.LIZIZ(50);
    public static final int LIZLLL = (int) C677640QbH.LIZIZ(50);
    public static final int LJ;

    static {
        int i;
        DisplayMetrics displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        if (displayMetrics != null) {
            i = displayMetrics.widthPixels;
        } else {
            i = 0;
        }
        LJ = i;
    }
}
