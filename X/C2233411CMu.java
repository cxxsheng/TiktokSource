package X;

import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CMu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2233411CMu {
    public final int LIZ;
    public final long LIZIZ;
    public final Interpolator LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int[] LJFF;
    public final float[] LJI;

    public C2233411CMu(long j, InterpolatorC827910WTa interpolatorC827910WTa, int i) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        int i2;
        int[] shimmerColors;
        if ((i & 1) != 0) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ECECED");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = 0;
        }
        j = (i & 2) != 0 ? 1000L : j;
        Interpolator shimmerInterpolator = interpolatorC827910WTa;
        shimmerInterpolator = (i & 4) != 0 ? new LinearInterpolator() : shimmerInterpolator;
        if ((i & 8) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        int i3 = (i & 16) != 0 ? 1 : 0;
        if ((i & 32) != 0) {
            shimmerColors = new int[]{ViewCompat.MEASURED_SIZE_MASK, -855638017, ViewCompat.MEASURED_SIZE_MASK};
        } else {
            shimmerColors = null;
        }
        float[] shimmerPositions = (i & 64) != 0 ? new float[]{0.0f, 0.34f, 0.68f} : null;
        Intrinsics.checkNotNullParameter(shimmerInterpolator, "shimmerInterpolator");
        Intrinsics.checkNotNullParameter(shimmerColors, "shimmerColors");
        Intrinsics.checkNotNullParameter(shimmerPositions, "shimmerPositions");
        this.LIZ = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        this.LIZIZ = j;
        this.LIZJ = shimmerInterpolator;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = shimmerColors;
        this.LJI = shimmerPositions;
    }
}
