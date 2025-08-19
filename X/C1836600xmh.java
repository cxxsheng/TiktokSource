package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xmh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1836600xmh {
    public final FragmentActivity LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final Long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1836600xmh)) {
            return false;
        }
        C1836600xmh c1836600xmh = (C1836600xmh) obj;
        return Intrinsics.areEqual(this.LIZ, c1836600xmh.LIZ) && this.LIZIZ == c1836600xmh.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1836600xmh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1836600xmh.LIZLLL) && Intrinsics.areEqual(this.LJ, c1836600xmh.LJ) && this.LJFF == c1836600xmh.LJFF && Intrinsics.areEqual(this.LJI, c1836600xmh.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJFF) * 31;
        Long l = this.LJI;
        return iHashCode4 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JoinParams(context=");
        sb.append(this.LIZ);
        sb.append(", needFloatMode=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", pageEnterFrom=");
        sb.append(this.LIZLLL);
        sb.append(", groupOwnerId=");
        sb.append(this.LJ);
        sb.append(", position=");
        sb.append(this.LJFF);
        sb.append(", addUid=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1836600xmh(FragmentActivity context, boolean z, String str, String str2, int i, Long l) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = z;
        this.LIZJ = "fans_group_list";
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = i;
        this.LJI = l;
    }
}
