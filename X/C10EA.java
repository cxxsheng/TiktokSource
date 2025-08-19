package X;

import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10EA, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10EA {
    public final BookDetailParams LIZ;
    public final C10EY LIZIZ;
    public C10EF LIZJ;
    public final C10EI LIZLLL;
    public final C10E4 LJ;
    public final Long LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C10EA() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10EA)) {
            return false;
        }
        C10EA c10ea = (C10EA) obj;
        return Intrinsics.areEqual(this.LIZ, c10ea.LIZ) && Intrinsics.areEqual(this.LIZIZ, c10ea.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c10ea.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c10ea.LIZLLL) && Intrinsics.areEqual(this.LJ, c10ea.LJ) && Intrinsics.areEqual(this.LJFF, c10ea.LJFF);
    }

    public final int hashCode() {
        BookDetailParams bookDetailParams = this.LIZ;
        int iHashCode = (bookDetailParams == null ? 0 : bookDetailParams.hashCode()) * 31;
        C10EY c10ey = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c10ey == null ? 0 : c10ey.hashCode())) * 31;
        C10EF c10ef = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c10ef == null ? 0 : c10ef.hashCode())) * 31;
        C10EI c10ei = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c10ei == null ? 0 : c10ei.hashCode())) * 31;
        C10E4 c10e4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c10e4 == null ? 0 : c10e4.hashCode())) * 31;
        Long l = this.LJFF;
        return iHashCode5 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentConfig(bookDetailParams=");
        sb.append(this.LIZ);
        sb.append(", bookDetail=");
        sb.append(this.LIZIZ);
        sb.append(", comment=");
        sb.append(this.LIZJ);
        sb.append(", scene=");
        sb.append(this.LIZLLL);
        sb.append(", commentCallBack=");
        sb.append(this.LJ);
        sb.append(", enterBookDetailTime=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C10EA(BookDetailParams bookDetailParams, C10EY c10ey, C10EF c10ef, C10EI c10ei, C10E4 c10e4, Long l) {
        this.LIZ = bookDetailParams;
        this.LIZIZ = c10ey;
        this.LIZJ = c10ef;
        this.LIZLLL = c10ei;
        this.LJ = c10e4;
        this.LJFF = l;
    }

    public /* synthetic */ C10EA(BookDetailParams bookDetailParams, C10EY c10ey, C10EF c10ef, C10EI c10ei, C10E4 c10e4, Long l, int i) {
        this((i & 1) != 0 ? null : bookDetailParams, (i & 2) != 0 ? null : c10ey, (i & 4) != 0 ? null : c10ef, (i & 8) != 0 ? null : c10ei, (i & 16) != 0 ? null : c10e4, (i & 32) == 0 ? l : null);
    }
}
