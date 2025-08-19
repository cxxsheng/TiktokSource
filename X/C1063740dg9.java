package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dg9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063740dg9 implements InterfaceC374110Ees {
    public final CharSequence LIZ;
    public final C1063820dgH LIZIZ;
    public final C1063750dgA LIZJ;
    public final C1063850dgK LIZLLL;
    public final boolean LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1063740dg9)) {
            return false;
        }
        C1063740dg9 c1063740dg9 = (C1063740dg9) obj;
        return Intrinsics.areEqual(this.LIZ, c1063740dg9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1063740dg9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1063740dg9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1063740dg9.LIZLLL) && this.LJ == c1063740dg9.LJ && Intrinsics.areEqual(this.LJFF, c1063740dg9.LJFF) && Intrinsics.areEqual(this.LJI, c1063740dg9.LJI) && this.LJII == c1063740dg9.LJII;
    }

    public final int hashCode() {
        CharSequence charSequence = this.LIZ;
        int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        C1063820dgH c1063820dgH = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1063820dgH == null ? 0 : c1063820dgH.hashCode())) * 31;
        C1063750dgA c1063750dgA = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1063750dgA == null ? 0 : c1063750dgA.hashCode())) * 31;
        C1063850dgK c1063850dgK = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (c1063850dgK == null ? 0 : c1063850dgK.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        Integer num = this.LJFF;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJI;
        return ((iHashCode5 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputBarEditState(hint=");
        sb.append((Object) this.LIZ);
        sb.append(", changeEdit=");
        sb.append(this.LIZIZ);
        sb.append(", extraParam=");
        sb.append(this.LIZJ);
        sb.append(", setWHMarginParams=");
        sb.append(this.LIZLLL);
        sb.append(", reColorMention=");
        sb.append(this.LJ);
        sb.append(", minLines=");
        sb.append(this.LJFF);
        sb.append(", height=");
        sb.append(this.LJI);
        sb.append(", modCount=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1063740dg9(CharSequence charSequence, C1063820dgH c1063820dgH, C1063750dgA c1063750dgA, C1063850dgK c1063850dgK, boolean z, Integer num, Integer num2, int i) {
        this.LIZ = charSequence;
        this.LIZIZ = c1063820dgH;
        this.LIZJ = c1063750dgA;
        this.LIZLLL = c1063850dgK;
        this.LJ = z;
        this.LJFF = num;
        this.LJI = num2;
        this.LJII = i;
    }

    public /* synthetic */ C1063740dg9(CharSequence charSequence, C1063820dgH c1063820dgH, C1063750dgA c1063750dgA, C1063850dgK c1063850dgK, boolean z, Integer num, Integer num2, int i, int i2) {
        this(charSequence, (i2 & 2) != 0 ? null : c1063820dgH, (i2 & 4) != 0 ? null : c1063750dgA, (i2 & 8) != 0 ? null : c1063850dgK, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? null : num, (i2 & 64) == 0 ? num2 : null, (i2 & 128) != 0 ? 0 : i);
    }
}
