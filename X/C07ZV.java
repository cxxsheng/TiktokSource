package X;

import com.bytedance.android.live.broadcast.viewmodel.IndicatorTitleStyle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ZV, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07ZV {
    public final String LIZ;
    public final IndicatorTitleStyle LIZIZ;
    public final String LIZJ;
    public final IndicatorTitleStyle LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C07ZV)) {
            return false;
        }
        C07ZV c07zv = (C07ZV) obj;
        return Intrinsics.areEqual(this.LIZ, c07zv.LIZ) && this.LIZIZ == c07zv.LIZIZ && Intrinsics.areEqual(this.LIZJ, c07zv.LIZJ) && this.LIZLLL == c07zv.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        String str2 = this.LIZJ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IndicatorTitleAreaData(leftText=");
        sb.append(this.LIZ);
        sb.append(", leftTextStyle=");
        sb.append(this.LIZIZ);
        sb.append(", rightText=");
        sb.append(this.LIZJ);
        sb.append(", rightTextStyle=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C07ZV(String str, IndicatorTitleStyle leftTextStyle, String str2, IndicatorTitleStyle rightTextStyle) {
        Intrinsics.checkNotNullParameter(leftTextStyle, "leftTextStyle");
        Intrinsics.checkNotNullParameter(rightTextStyle, "rightTextStyle");
        this.LIZ = str;
        this.LIZIZ = leftTextStyle;
        this.LIZJ = str2;
        this.LIZLLL = rightTextStyle;
    }
}
