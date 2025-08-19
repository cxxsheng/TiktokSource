package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kt3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535780Kt3 {
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final Long LJ;
    public final Function1<Boolean, Unit> LJFF;

    public C535780Kt3() {
        this(0, null, false, null, null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C535780Kt3)) {
            return false;
        }
        C535780Kt3 c535780Kt3 = (C535780Kt3) obj;
        return this.LIZ == c535780Kt3.LIZ && Intrinsics.areEqual(this.LIZIZ, c535780Kt3.LIZIZ) && this.LIZJ == c535780Kt3.LIZJ && Intrinsics.areEqual(this.LIZLLL, c535780Kt3.LIZLLL) && Intrinsics.areEqual(this.LJ, c535780Kt3.LJ) && Intrinsics.areEqual(this.LJFF, c535780Kt3.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Function1<Boolean, Unit> function1 = this.LJFF;
        return iHashCode3 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnLandingEmojiPanelEvent(targetType=");
        sb.append(this.LIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZIZ);
        sb.append(", isCommentScene=");
        sb.append(this.LIZJ);
        sb.append(", targetKey=");
        sb.append(this.LIZLLL);
        sb.append(", convShortId=");
        sb.append(this.LJ);
        sb.append(", callback=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C535780Kt3(int i, String str, boolean z, String str2, Long l, Function1 function1, int i2) {
        i = (i2 & 1) != 0 ? -1 : i;
        str = (i2 & 2) != 0 ? null : str;
        z = (i2 & 4) != 0 ? false : z;
        str2 = (i2 & 8) != 0 ? null : str2;
        l = (i2 & 16) != 0 ? null : l;
        function1 = (i2 & 32) != 0 ? null : function1;
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = str2;
        this.LJ = l;
        this.LJFF = function1;
    }
}
