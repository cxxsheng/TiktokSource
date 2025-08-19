package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0hew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1216750hew {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final int LJII;
    public final int LJIIIIZZ;

    public C1216750hew() {
        this(null, null, null, 0, 0, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1216750hew)) {
            return false;
        }
        C1216750hew c1216750hew = (C1216750hew) obj;
        return Intrinsics.areEqual(this.LIZ, c1216750hew.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1216750hew.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1216750hew.LIZJ) && this.LIZLLL == c1216750hew.LIZLLL && this.LJ == c1216750hew.LJ && Intrinsics.areEqual(this.LJFF, c1216750hew.LJFF) && Intrinsics.areEqual(this.LJI, c1216750hew.LJI) && this.LJII == c1216750hew.LJII && this.LJIIIIZZ == c1216750hew.LJIIIIZZ;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        Integer num4 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJI;
        return ((((iHashCode4 + (num5 != null ? num5.hashCode() : 0)) * 31) + this.LJII) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DoubleColumnDecorationConfig(beginDrawableRes=");
        sb.append(this.LIZ);
        sb.append(", endDrawableRes=");
        sb.append(this.LIZIZ);
        sb.append(", middleColorRes=");
        sb.append(this.LIZJ);
        sb.append(", beginDrawableHeight=");
        sb.append(this.LIZLLL);
        sb.append(", endDrawableHeight=");
        sb.append(this.LJ);
        sb.append(", beginTranslationY=");
        sb.append(this.LJFF);
        sb.append(", endTranslationY=");
        sb.append(this.LJI);
        sb.append(", marginStart=");
        sb.append(this.LJII);
        sb.append(", marginEnd=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1216750hew(Integer num, Integer num2, Integer num3, int i, int i2, Integer num4, Integer num5, int i3) {
        num = (i3 & 1) != 0 ? null : num;
        num2 = (i3 & 2) != 0 ? null : num2;
        num3 = (i3 & 4) != 0 ? null : num3;
        i = (i3 & 8) != 0 ? MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) : i;
        i2 = (i3 & 16) != 0 ? MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) : i2;
        num4 = (i3 & 32) != 0 ? null : num4;
        num5 = (i3 & 64) != 0 ? null : num5;
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = num4;
        this.LJI = num5;
        this.LJII = 0;
        this.LJIIIIZZ = 0;
    }
}
