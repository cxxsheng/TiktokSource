package X;

import android.util.DisplayMetrics;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;

/* renamed from: X.0q24, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1538610q24 {
    public final DisplayMetrics LIZ;
    public final int LIZIZ;
    public final DisplayMetrics LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public C1538610q24(FragmentActivity fragmentActivity) {
        DisplayMetrics displayMetrics;
        this.LIZ = (fragmentActivity == null || (displayMetrics = fragmentActivity.getResources().getDisplayMetrics()) == null) ? C1539540q3Z.LIZIZ() : displayMetrics;
        this.LIZIZ = -1;
        C1539540q3Z.LJII();
        this.LJ = C1539540q3Z.LJ().getConfiguration().orientation;
        if (fragmentActivity != null) {
            this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(fragmentActivity);
            this.LIZJ = C1539540q3Z.LIZLLL(fragmentActivity);
            this.LIZLLL = C1539780q3x.LIZJ(fragmentActivity);
        }
    }
}
