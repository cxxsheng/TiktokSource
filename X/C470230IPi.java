package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IPi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470230IPi {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final ArrayList<String> LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C470230IPi)) {
            return false;
        }
        C470230IPi c470230IPi = (C470230IPi) obj;
        return this.LIZ == c470230IPi.LIZ && this.LIZIZ == c470230IPi.LIZIZ && this.LIZJ == c470230IPi.LIZJ && this.LIZLLL == c470230IPi.LIZLLL && Intrinsics.areEqual(this.LJ, c470230IPi.LJ) && Intrinsics.areEqual(this.LJFF, c470230IPi.LJFF);
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31;
        String str = this.LJFF;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CrosstalkParams(containsLive=");
        sb.append(this.LIZ);
        sb.append(", crosstalkCount=");
        sb.append(this.LIZIZ);
        sb.append(", notSilenceCount=");
        sb.append(this.LIZJ);
        sb.append(", missWhiteListCount=");
        sb.append(this.LIZLLL);
        sb.append(", infoList=");
        sb.append(this.LJ);
        sb.append(", crosstalkScene=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public C470230IPi(int i, int i2, int i3, ArrayList infoList, String str) {
        Intrinsics.checkNotNullParameter(infoList, "infoList");
        this.LIZ = false;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = infoList;
        this.LJFF = str;
    }
}
