package X;

import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.live.broadcast.model.GameDisplayRatio;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0od1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484640od1 {
    public static final Pair<Integer, Integer> LJIIIIZZ;
    public static final Pair<Integer, Integer> LJIIIZ;
    public static final Pair<Integer, Integer> LJIIJ;
    public static final String LJIIJJI;
    public static final String LJIIL;
    public static final String LJIILIIL;
    public static final String LJIILJJIL;
    public final TextView LIZ;
    public final int LIZIZ;
    public final GameDisplayRatio LIZJ;
    public final int LIZLLL;
    public final Pair<Integer, Integer> LJ;
    public final String LJFF;
    public final String LJI;
    public final FrameLayout LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1484640od1)) {
            return false;
        }
        C1484640od1 c1484640od1 = (C1484640od1) obj;
        return Intrinsics.areEqual(this.LIZ, c1484640od1.LIZ) && this.LIZIZ == c1484640od1.LIZIZ && this.LIZJ == c1484640od1.LIZJ && this.LIZLLL == c1484640od1.LIZLLL && Intrinsics.areEqual(this.LJ, c1484640od1.LJ) && Intrinsics.areEqual(this.LJFF, c1484640od1.LJFF) && Intrinsics.areEqual(this.LJI, c1484640od1.LJI) && Intrinsics.areEqual(this.LJII, c1484640od1.LJII);
    }

    public final int hashCode() {
        TextView textView = this.LIZ;
        int iHashCode = (((((((((((textView == null ? 0 : textView.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        String str = this.LJI;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        FrameLayout frameLayout = this.LJII;
        return iHashCode2 + (frameLayout != null ? frameLayout.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DisplayRatioConfig(textView=");
        sb.append(this.LIZ);
        sb.append(", liveType=");
        sb.append(this.LIZIZ);
        sb.append(", ratio=");
        sb.append(this.LIZJ);
        sb.append(", imageResId=");
        sb.append(this.LIZLLL);
        sb.append(", imageResSize=");
        sb.append(this.LJ);
        sb.append(", tipsText=");
        sb.append(this.LJFF);
        sb.append(", toast=");
        sb.append(this.LJI);
        sb.append(", layout=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        Integer numValueOf = Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT);
        LJIIIIZZ = TuplesKt.to(116, numValueOf);
        LJIIIZ = TuplesKt.to(132, numValueOf);
        LJIIJ = TuplesKt.to(162, numValueOf);
        LJIIJJI = "已切换成横屏原始比例";
        LJIIL = "已切换成16:9比例";
        LJIILIIL = "已切换成4:3比例";
        LJIILJJIL = "已切换成竖屏原始比例";
    }

    public /* synthetic */ C1484640od1(TextView textView, GameDisplayRatio gameDisplayRatio, int i, Pair pair, String str, String str2) {
        this(textView, 1, gameDisplayRatio, i, pair, str, str2, null);
    }

    public C1484640od1(TextView textView, int i, GameDisplayRatio ratio, int i2, Pair<Integer, Integer> imageResSize, String tipsText, String str, FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(ratio, "ratio");
        Intrinsics.checkNotNullParameter(imageResSize, "imageResSize");
        Intrinsics.checkNotNullParameter(tipsText, "tipsText");
        this.LIZ = textView;
        this.LIZIZ = i;
        this.LIZJ = ratio;
        this.LIZLLL = i2;
        this.LJ = imageResSize;
        this.LJFF = tipsText;
        this.LJI = str;
        this.LJII = frameLayout;
    }
}
