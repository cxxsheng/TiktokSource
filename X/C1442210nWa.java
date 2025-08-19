package X;

import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nWa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1442210nWa {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final Function0<Boolean> LIZLLL;
    public final Integer LJ;

    public C1442210nWa() {
        this(0, 0, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1442210nWa)) {
            return false;
        }
        C1442210nWa c1442210nWa = (C1442210nWa) obj;
        return this.LIZ == c1442210nWa.LIZ && this.LIZIZ == c1442210nWa.LIZIZ && this.LIZJ == c1442210nWa.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1442210nWa.LIZLLL) && Intrinsics.areEqual(this.LJ, c1442210nWa.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31;
        Integer num = this.LJ;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewDialogUiConfig(itemIconWidth=");
        sb.append(this.LIZ);
        sb.append(", itemIconHeight=");
        sb.append(this.LIZIZ);
        sb.append(", fontSize=");
        sb.append(this.LIZJ);
        sb.append(", isSelected=");
        sb.append(this.LIZLLL);
        sb.append(", selectedBg=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1442210nWa(int i, int i2, Function0 isSelected, Integer num, int i3) {
        int i4;
        i = (i3 & 1) != 0 ? (int) UtilityKotlinExtentionsKt.LJIIIZ(48) : i;
        i2 = (i3 & 2) != 0 ? (int) UtilityKotlinExtentionsKt.LJIIIZ(48) : i2;
        if ((i3 & 4) != 0) {
            i4 = 12;
        } else {
            i4 = 0;
        }
        isSelected = (i3 & 8) != 0 ? AFLambdaS328S0000000_30.get$arr$(130) : isSelected;
        num = (i3 & 16) != 0 ? null : num;
        Intrinsics.checkNotNullParameter(isSelected, "isSelected");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i4;
        this.LIZLLL = isSelected;
        this.LJ = num;
    }
}
