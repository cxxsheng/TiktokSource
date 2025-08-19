package X;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1H1D, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H1D {
    public final C2359451HHo LIZ;
    public final int LIZIZ;
    public final float LIZJ;

    public C1H1D(Context context, C2359451HHo detector) {
        int i;
        DisplayMetrics displayMetrics;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(detector, "detector");
        this.LIZ = detector;
        Resources resources = context.getResources();
        if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            i = displayMetrics.heightPixels;
        } else {
            i = 0;
        }
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android");
        this.LIZIZ = (i + (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0 ? context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier) : 0)) / 2;
        this.LIZJ = 0.3f;
    }
}
