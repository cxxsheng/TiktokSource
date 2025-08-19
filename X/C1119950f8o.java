package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f8o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1119950f8o {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Aweme LIZLLL;
    public final Boolean LJ;
    public final Long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1119950f8o)) {
            return false;
        }
        C1119950f8o c1119950f8o = (C1119950f8o) obj;
        return Intrinsics.areEqual(this.LIZ, c1119950f8o.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1119950f8o.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1119950f8o.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1119950f8o.LIZLLL) && Intrinsics.areEqual(this.LJ, c1119950f8o.LJ) && Intrinsics.areEqual(this.LJFF, c1119950f8o.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        Boolean bool = this.LJ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.LJFF;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloseFriendsWidgetModel(name=");
        sb.append(this.LIZ);
        sb.append(", date=");
        sb.append(this.LIZIZ);
        sb.append(", pic=");
        sb.append(this.LIZJ);
        sb.append(", aweme=");
        sb.append(this.LIZLLL);
        sb.append(", showMask=");
        sb.append(this.LJ);
        sb.append(", noSendNoSeeGameTime=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1119950f8o(String name, String date, String pic, Aweme aweme) {
        Boolean bool = Boolean.FALSE;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(pic, "pic");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = name;
        this.LIZIZ = date;
        this.LIZJ = pic;
        this.LIZLLL = aweme;
        this.LJ = bool;
        this.LJFF = 0L;
    }
}
