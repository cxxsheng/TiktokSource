package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XUZ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XUZ {
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final String LJI;
    public final boolean LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XUZ)) {
            return false;
        }
        C0XUZ c0xuz = (C0XUZ) obj;
        return Intrinsics.areEqual(this.LIZ, c0xuz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xuz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0xuz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0xuz.LIZLLL) && Intrinsics.areEqual(this.LJ, c0xuz.LJ) && this.LJFF == c0xuz.LJFF && Intrinsics.areEqual(this.LJI, c0xuz.LJI) && this.LJII == c0xuz.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c0xuz.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0xuz.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        List<String> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str3 = this.LJI;
        int iHashCode5 = (((((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        String str4 = this.LJIIIZ;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SideBarCaptionConfig(businessId=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", limitTabs=");
        sb.append(this.LIZJ);
        sb.append(", strengthenIconLight=");
        sb.append(this.LIZLLL);
        sb.append(", strengthenIconDark=");
        sb.append(this.LJ);
        sb.append(", needLogin=");
        sb.append(this.LJFF);
        sb.append(", schema=");
        sb.append(this.LJI);
        sb.append(", needOpenSideBar=");
        sb.append(this.LJII);
        sb.append(", enterFrom=");
        sb.append(this.LJIIIIZZ);
        sb.append(", bizSubId=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0XUZ(String businessId, String title, List<String> list, String str, String str2, boolean z, String str3, boolean z2, String enterFrom, String str4) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = businessId;
        this.LIZIZ = title;
        this.LIZJ = list;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = z;
        this.LJI = str3;
        this.LJII = z2;
        this.LJIIIIZZ = enterFrom;
        this.LJIIIZ = str4;
    }

    public /* synthetic */ C0XUZ(String str, String str2, List list, String str3, String str4, boolean z, String str5, boolean z2, String str6, String str7, int i) {
        this(str, str2, (i & 4) != 0 ? null : list, str3, str4, (i & 32) != 0 ? false : z, str5, (i & 128) != 0 ? false : z2, (i & 256) != 0 ? "" : str6, (i & 512) == 0 ? str7 : "");
    }
}
