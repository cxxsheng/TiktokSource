package X;

import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dgr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064180dgr {
    public final TextView LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final int LJ = 2;
    public final String LJFF = "...▼";
    public final String LJI = " ▲";
    public final InterfaceC1064200dgt LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1064180dgr)) {
            return false;
        }
        C1064180dgr c1064180dgr = (C1064180dgr) obj;
        return Intrinsics.areEqual(this.LIZ, c1064180dgr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1064180dgr.LIZIZ) && this.LIZJ == c1064180dgr.LIZJ && Float.compare(this.LIZLLL, c1064180dgr.LIZLLL) == 0 && this.LJ == c1064180dgr.LJ && Intrinsics.areEqual(this.LJFF, c1064180dgr.LJFF) && Intrinsics.areEqual(this.LJI, c1064180dgr.LJI) && Intrinsics.areEqual(this.LJII, c1064180dgr.LJII);
    }

    public final int hashCode() {
        TextView textView = this.LIZ;
        int iHashCode = (textView == null ? 0 : textView.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + this.LJ) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        InterfaceC1064200dgt interfaceC1064200dgt = this.LJII;
        return iHashCode2 + (interfaceC1064200dgt != null ? interfaceC1064200dgt.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongTextParam(textView=");
        sb.append(this.LIZ);
        sb.append(", rawText=");
        sb.append(this.LIZIZ);
        sb.append(", textWidth=");
        sb.append(this.LIZJ);
        sb.append(", spanTextSize=");
        sb.append(this.LIZLLL);
        sb.append(", maxLine=");
        sb.append(this.LJ);
        sb.append(", extendText=");
        sb.append(this.LJFF);
        sb.append(", foldText=");
        sb.append(this.LJI);
        sb.append(", spanClick=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1064180dgr(TextView textView, String str, int i, float f, C1059360dZ5 c1059360dZ5) {
        this.LIZ = textView;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = f;
        this.LJII = c1059360dZ5;
    }
}
