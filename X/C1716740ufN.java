package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ufN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716740ufN {
    public final CharSequence LIZ;
    public final Long LIZIZ;
    public final Integer LIZJ;
    public final List<C1717130ug0> LIZLLL;
    public final C1717210ug8 LJ;
    public final C1717200ug7 LJFF;
    public final C1717220ug9 LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1716740ufN)) {
            return false;
        }
        C1716740ufN c1716740ufN = (C1716740ufN) obj;
        return Intrinsics.areEqual(this.LIZ, c1716740ufN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1716740ufN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1716740ufN.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1716740ufN.LIZLLL) && Intrinsics.areEqual(this.LJ, c1716740ufN.LJ) && Intrinsics.areEqual(this.LJFF, c1716740ufN.LJFF) && Intrinsics.areEqual(this.LJI, c1716740ufN.LJI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<C1717130ug0> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        C1717210ug8 c1717210ug8 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1717210ug8 == null ? 0 : c1717210ug8.hashCode())) * 31;
        C1717200ug7 c1717200ug7 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1717200ug7 == null ? 0 : c1717200ug7.hashCode())) * 31;
        C1717220ug9 c1717220ug9 = this.LJI;
        return iHashCode6 + (c1717220ug9 != null ? c1717220ug9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DraftResult(content=");
        sb.append((Object) this.LIZ);
        sb.append(", editMsgId=");
        sb.append(this.LIZIZ);
        sb.append(", relateMsgType=");
        sb.append(this.LIZJ);
        sb.append(", mentionSpans=");
        sb.append(this.LIZLLL);
        sb.append(", suggestMsgDataSpan=");
        sb.append(this.LJ);
        sb.append(", componentInfoDataSpan=");
        sb.append(this.LJFF);
        sb.append(", quickReplyDataSpan=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZIZ() {
        if (this.LIZ.length() > 0 || this.LIZIZ != null) {
            return true;
        }
        return false;
    }

    public /* synthetic */ C1716740ufN(CharSequence charSequence, Long l) {
        this(charSequence, l, null, null, null, null, null);
    }

    public static C1716740ufN LIZ(C1716740ufN c1716740ufN, Long l, Integer num, int i) {
        CharSequence content;
        List<C1717130ug0> list;
        C1717210ug8 c1717210ug8;
        C1717200ug7 c1717200ug7;
        Integer num2 = num;
        Long l2 = l;
        C1717220ug9 c1717220ug9 = null;
        if ((i & 1) != 0) {
            content = c1716740ufN.LIZ;
        } else {
            content = null;
        }
        if ((i & 2) != 0) {
            l2 = c1716740ufN.LIZIZ;
        }
        if ((i & 4) != 0) {
            num2 = c1716740ufN.LIZJ;
        }
        if ((i & 8) != 0) {
            list = c1716740ufN.LIZLLL;
        } else {
            list = null;
        }
        if ((i & 16) != 0) {
            c1717210ug8 = c1716740ufN.LJ;
        } else {
            c1717210ug8 = null;
        }
        if ((i & 32) != 0) {
            c1717200ug7 = c1716740ufN.LJFF;
        } else {
            c1717200ug7 = null;
        }
        if ((i & 64) != 0) {
            c1717220ug9 = c1716740ufN.LJI;
        }
        Intrinsics.checkNotNullParameter(content, "content");
        return new C1716740ufN(content, l2, num2, list, c1717210ug8, c1717200ug7, c1717220ug9);
    }

    public C1716740ufN(CharSequence content, Long l, Integer num, List<C1717130ug0> list, C1717210ug8 c1717210ug8, C1717200ug7 c1717200ug7, C1717220ug9 c1717220ug9) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = content;
        this.LIZIZ = l;
        this.LIZJ = num;
        this.LIZLLL = list;
        this.LJ = c1717210ug8;
        this.LJFF = c1717200ug7;
        this.LJI = c1717220ug9;
    }
}
