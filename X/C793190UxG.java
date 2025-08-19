package X;

import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;

/* renamed from: X.0UxG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793190UxG {
    public static final int LIZ = (int) C677640QbH.LIZIZ(ReportExperiment.MASK_REPORT);
    public static final int LIZIZ = (int) C677640QbH.LIZIZ(30);
    public static final int LIZJ = (int) C677640QbH.LIZIZ(48);
    public static final int LIZLLL;

    static {
        int i;
        DisplayMetrics displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        if (displayMetrics != null) {
            i = displayMetrics.widthPixels;
        } else {
            i = 0;
        }
        LIZLLL = i;
    }
}
