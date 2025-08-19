package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.ui.AnimatedImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.144o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202483144o {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(int i, int i2) {
        return ((double) i) / ((double) i2) > 0.625d;
    }

    public static void LIZJ(View mVideoView, AnimatedImageView animatedImageView, int i, int i2, C202485144q screenSize, boolean z) {
        Intrinsics.checkNotNullParameter(mVideoView, "mVideoView");
        Intrinsics.checkNotNullParameter(screenSize, "screenSize");
        LIZIZ(mVideoView, z, i, i2, screenSize.LIZ, screenSize.LIZIZ);
        if (animatedImageView != null) {
            LIZIZ(animatedImageView, z, i, i2, screenSize.LIZ, screenSize.LIZIZ);
        }
    }

    public static void LIZIZ(View view, boolean z, int i, int i2, int i3, int i4) {
        C202485144q c202485144q;
        int i5 = i4;
        int i6 = i3;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!z) {
            double d = i;
            double d2 = i2;
            double d3 = i6;
            double d4 = i5;
            if (d / d2 > d3 / d4) {
                i6 = (int) ((d4 * d) / d2);
            } else {
                i5 = (int) ((d3 * d2) / d);
            }
            c202485144q = new C202485144q(i6, i5);
        } else {
            if (i / i2 > 0.625d) {
                i5 = (i <= 0 || i2 <= 0) ? i6 : (i * i6) / i2;
            } else {
                i6 = (i <= 0 || i2 <= 0) ? i5 : (i2 * i5) / i;
            }
            c202485144q = new C202485144q(i5, i6);
        }
        int i7 = c202485144q.LIZ;
        int i8 = c202485144q.LIZIZ;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams.width == i7 && marginLayoutParams.height == i8) {
            return;
        }
        marginLayoutParams.width = i7;
        marginLayoutParams.height = i8;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
    }
}
