package X;

import com.bytedance.ies.ugc.aweme.classroom.course.video.tips.TipType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ww9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843460Ww9 {
    public final CharSequence LIZ;
    public final TipType LIZIZ;
    public final AbstractC843600WwN LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final Long LJFF;
    public final C843460Ww9 LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C843460Ww9)) {
            return false;
        }
        C843460Ww9 c843460Ww9 = (C843460Ww9) obj;
        return Intrinsics.areEqual(this.LIZ, c843460Ww9.LIZ) && this.LIZIZ == c843460Ww9.LIZIZ && Intrinsics.areEqual(this.LIZJ, c843460Ww9.LIZJ) && this.LIZLLL == c843460Ww9.LIZLLL && this.LJ == c843460Ww9.LJ && Intrinsics.areEqual(this.LJFF, c843460Ww9.LJFF) && Intrinsics.areEqual(this.LJI, c843460Ww9.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        Long l = this.LJFF;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        C843460Ww9 c843460Ww9 = this.LJI;
        return iHashCode2 + (c843460Ww9 != null ? c843460Ww9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowTip(text=");
        sb.append((Object) this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", conflictStrategy=");
        sb.append(this.LIZJ);
        sb.append(", background=");
        sb.append(this.LIZLLL);
        sb.append(", leftPadding=");
        sb.append(this.LJ);
        sb.append(", showDuration=");
        sb.append(this.LJFF);
        sb.append(", nextTip=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C843460Ww9(CharSequence text, TipType type, AbstractC843600WwN conflictStrategy, int i, int i2, Long l, C843460Ww9 c843460Ww9) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(conflictStrategy, "conflictStrategy");
        this.LIZ = text;
        this.LIZIZ = type;
        this.LIZJ = conflictStrategy;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = l;
        this.LJI = c843460Ww9;
    }
}
