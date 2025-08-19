package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1577, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1577 {
    public final UrlModel LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Long LJ;
    public final String LJFF;
    public final Boolean LJI;
    public final Integer LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1577)) {
            return false;
        }
        AnonymousClass1577 anonymousClass1577 = (AnonymousClass1577) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1577.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass1577.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass1577.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass1577.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass1577.LJ) && Intrinsics.areEqual(this.LJFF, anonymousClass1577.LJFF) && Intrinsics.areEqual(this.LJI, anonymousClass1577.LJI) && Intrinsics.areEqual(this.LJII, anonymousClass1577.LJII);
    }

    public final int hashCode() {
        UrlModel urlModel = this.LIZ;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.LJII;
        return iHashCode7 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SideBarNotice(icon=");
        sb.append(this.LIZ);
        sb.append(", iconUrl=");
        sb.append(this.LIZIZ);
        sb.append(", name=");
        sb.append(this.LIZJ);
        sb.append(", hint=");
        sb.append(this.LIZLLL);
        sb.append(", time=");
        sb.append(this.LJ);
        sb.append(", highLight=");
        sb.append(this.LJFF);
        sb.append(", hasRead=");
        sb.append(this.LJI);
        sb.append(", showForm=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass1577() {
        this(null, null, null, null, null, null, null, null);
    }

    public AnonymousClass1577(UrlModel urlModel, String str, String str2, String str3, Long l, String str4, Boolean bool, Integer num) {
        this.LIZ = urlModel;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = l;
        this.LJFF = str4;
        this.LJI = bool;
        this.LJII = num;
    }
}
