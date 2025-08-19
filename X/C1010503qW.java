package X;

import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03qW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1010503qW {
    public static void LIZIZ(CoinPendantView pendantView) {
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        pendantView.LIZIZ(true);
        pendantView.LJIJJ();
        int i = pendantView.LJIL().LIZ;
        ConstraintLayout constraintLayout = null;
        if (i != 1) {
            if (i == 2) {
                LinearLayout pendantBusinessContainer$coin_release = pendantView.getPendantBusinessContainer$coin_release();
                if (pendantBusinessContainer$coin_release != null) {
                    constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pendantBusinessContainer$coin_release, R.id.d4d);
                }
                if ((constraintLayout instanceof ConstraintLayout) && constraintLayout != null) {
                    LIZ(constraintLayout, false);
                    return;
                }
                return;
            }
            return;
        }
        LinearLayout pendantBusinessContainer$coin_release2 = pendantView.getPendantBusinessContainer$coin_release();
        if (pendantBusinessContainer$coin_release2 != null) {
            constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pendantBusinessContainer$coin_release2, R.id.d4d);
        }
        if (!(constraintLayout instanceof ConstraintLayout) || constraintLayout == null) {
            return;
        }
        LIZ(constraintLayout, true);
    }

    public static void LIZ(ConstraintLayout constraintLayout, boolean z) {
        int i;
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(constraintLayout);
        int i2 = 2;
        if (z) {
            i = 2;
            i2 = 1;
        } else {
            i = 1;
        }
        constraintSet.clear(R.id.d4f, i);
        constraintSet.clear(R.id.d3__res_0x7f0a1edf, i);
        constraintSet.clear(R.id.d4b, i);
        constraintSet.connect(R.id.d4f, i2, R.id.d4d, i2);
        constraintSet.connect(R.id.d3__res_0x7f0a1edf, i2, R.id.d4d, i2);
        constraintSet.connect(R.id.d4b, i2, R.id.d4d, i2);
        constraintSet.applyTo(constraintLayout);
    }
}
