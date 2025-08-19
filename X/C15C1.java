package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15C1, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15C1 {
    public final String LIZ;
    public final String LIZIZ;
    public final C15C3 LIZJ;
    public final C15C3 LIZLLL;
    public final C20804516Mm LJ;
    public final boolean LJFF;
    public final Object LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15C1)) {
            return false;
        }
        C15C1 c15c1 = (C15C1) obj;
        return Intrinsics.areEqual(this.LIZ, c15c1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c15c1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c15c1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c15c1.LIZLLL) && Intrinsics.areEqual(this.LJ, c15c1.LJ) && this.LJFF == c15c1.LJFF && Intrinsics.areEqual(this.LJI, c15c1.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C15C3 c15c3 = this.LIZJ;
        int iHashCode2 = (iHashCode + (c15c3 == null ? 0 : c15c3.hashCode())) * 31;
        C15C3 c15c32 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c15c32 == null ? 0 : c15c32.hashCode())) * 31;
        C20804516Mm c20804516Mm = this.LJ;
        int iHashCode4 = (((iHashCode3 + (c20804516Mm == null ? 0 : c20804516Mm.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        Object obj = this.LJI;
        return iHashCode4 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveReminderStyle(relaxTipsTitle=");
        sb.append(this.LIZ);
        sb.append(", relaxTipsContent=");
        sb.append(this.LIZIZ);
        sb.append(", mainButtonStyle=");
        sb.append(this.LIZJ);
        sb.append(", secondaryButtonStyle=");
        sb.append(this.LIZLLL);
        sb.append(", videoConfig=");
        sb.append(this.LJ);
        sb.append(", isCountDownVisible=");
        sb.append(this.LJFF);
        sb.append(", hostStyle=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C15C1(String relaxTipsTitle, String relaxTipsContent, C15C3 c15c3, C15C3 c15c32, C20804516Mm c20804516Mm, boolean z, C1316710kGA c1316710kGA) {
        Intrinsics.checkNotNullParameter(relaxTipsTitle, "relaxTipsTitle");
        Intrinsics.checkNotNullParameter(relaxTipsContent, "relaxTipsContent");
        this.LIZ = relaxTipsTitle;
        this.LIZIZ = relaxTipsContent;
        this.LIZJ = c15c3;
        this.LIZLLL = c15c32;
        this.LJ = c20804516Mm;
        this.LJFF = z;
        this.LJI = c1316710kGA;
    }
}
