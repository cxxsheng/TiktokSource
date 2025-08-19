package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.Pair;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0vGe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1739850vGe {
    public static final /* synthetic */ int LJII = 0;
    public int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public float LJI = 1.0f;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageViewParams(columnCount=");
        sb.append(this.LIZ);
        sb.append(", phoneWidth=");
        sb.append(this.LIZIZ);
        sb.append(", rvMarginStartPx=");
        sb.append(this.LIZJ);
        sb.append(", rvMarginEndPx=");
        sb.append(this.LIZLLL);
        sb.append(", itemWithPx=");
        sb.append(this.LJ);
        sb.append(", parentViewWidth=");
        sb.append(this.LJFF);
        sb.append(", largeFontScale=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZIZ(boolean z) {
        int statusBarHeight = (this.LIZIZ - this.LIZJ) - this.LIZLLL;
        if (z) {
            statusBarHeight -= ScreenUtils.getStatusBarHeight();
        }
        float f = statusBarHeight * 1.0f;
        int i = this.LJ;
        int i2 = this.LIZ;
        return (int) ((f - (i * i2)) / (i2 - 1));
    }

    public final Pair<Integer, Integer> LIZ(boolean z) {
        int statusBarHeight = (this.LIZIZ - this.LIZJ) - this.LIZLLL;
        int i = this.LIZ;
        if (z) {
            statusBarHeight -= ScreenUtils.getStatusBarHeight();
        }
        int i2 = this.LJ;
        float f = statusBarHeight * 1.0f;
        int i3 = (int) ((f - (i2 * i)) / (i - 1));
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (i3 > iRoundToInt) {
            return new Pair<>(Integer.valueOf(i2), Integer.valueOf(i3));
        }
        return new Pair<>(Integer.valueOf((int) ((f - (r5 * iRoundToInt)) / i)), Integer.valueOf(iRoundToInt));
    }

    public C1739850vGe(int i, int i2, int i3, int i4, int i5, int i6) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
    }
}
