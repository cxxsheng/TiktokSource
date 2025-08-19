package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D2J, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D2J {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public final String LJFF;
    public Integer LJI;
    public final String LJII;
    public final int LJIIIIZZ;
    public boolean LJIIIZ;

    public C1D2J() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1D2J)) {
            return false;
        }
        C1D2J c1d2j = (C1D2J) obj;
        return this.LIZ == c1d2j.LIZ && this.LIZIZ == c1d2j.LIZIZ && this.LIZJ == c1d2j.LIZJ && this.LIZLLL == c1d2j.LIZLLL && this.LJ == c1d2j.LJ && Intrinsics.areEqual(this.LJFF, c1d2j.LJFF) && Intrinsics.areEqual(this.LJI, c1d2j.LJI) && Intrinsics.areEqual(this.LJII, c1d2j.LJII) && this.LJIIIIZZ == c1d2j.LJIIIIZZ && this.LJIIIZ == c1d2j.LJIIIZ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF.hashCode()) * 31;
        Integer num = this.LJI;
        return ((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ) * 31) + (this.LJIIIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoteBubbleTextConfig(singleTextSize=");
        sb.append(this.LIZ);
        sb.append(", singleTextViewHeight=");
        sb.append(this.LIZIZ);
        sb.append(", multiLineTextSize=");
        sb.append(this.LIZJ);
        sb.append(", multiLineTextViewHeight=");
        sb.append(this.LIZLLL);
        sb.append(", maxTextLine=");
        sb.append(this.LJ);
        sb.append(", ellipsis=");
        sb.append(this.LJFF);
        sb.append(", textColor=");
        sb.append(this.LJI);
        sb.append(", defaultText=");
        sb.append(this.LJII);
        sb.append(", gravity=");
        sb.append(this.LJIIIIZZ);
        sb.append(", supportScroll=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1D2J(int i) {
        this.LIZ = 0;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = UserPublishActiveness.INVALID_VALUE;
        this.LJFF = "…";
        this.LJI = null;
        this.LJII = "";
        this.LJIIIIZZ = 17;
        this.LJIIIZ = false;
    }
}
