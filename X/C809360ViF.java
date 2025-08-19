package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ViF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C809360ViF {
    public final String LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final View.OnClickListener LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C809360ViF)) {
            return false;
        }
        C809360ViF c809360ViF = (C809360ViF) obj;
        return Intrinsics.areEqual(this.LIZ, c809360ViF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c809360ViF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c809360ViF.LIZJ) && this.LIZLLL == c809360ViF.LIZLLL && Intrinsics.areEqual(this.LJ, c809360ViF.LJ) && Intrinsics.areEqual(this.LJFF, c809360ViF.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        View.OnClickListener onClickListener = this.LJFF;
        return iHashCode4 + (onClickListener != null ? onClickListener.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ButtonInfo(text=");
        sb.append(this.LIZ);
        sb.append(", textColor=");
        sb.append(this.LIZIZ);
        sb.append(", iconResId=");
        sb.append(this.LIZJ);
        sb.append(", dismissOnClick=");
        sb.append(this.LIZLLL);
        sb.append(", tag=");
        sb.append(this.LJ);
        sb.append(", clickListener=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C809360ViF() {
        this(null, null, null, true, null, null);
    }

    public C809360ViF(String str, Integer num, Integer num2, boolean z, String str2, View.OnClickListener onClickListener) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = z;
        this.LJ = str2;
        this.LJFF = onClickListener;
    }
}
