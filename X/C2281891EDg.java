package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EDg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2281891EDg {
    public final List<Aweme> LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;

    public C2281891EDg() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2281891EDg)) {
            return false;
        }
        C2281891EDg c2281891EDg = (C2281891EDg) obj;
        return Intrinsics.areEqual(this.LIZ, c2281891EDg.LIZ) && this.LIZIZ == c2281891EDg.LIZIZ && this.LIZJ == c2281891EDg.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2281891EDg.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailResult(diffAwemeList=");
        sb.append(this.LIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZIZ);
        sb.append(", isFirstLoad=");
        sb.append(this.LIZJ);
        sb.append(", errorMsg=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2281891EDg(List diffAwemeList, boolean z, boolean z2, String str, int i) {
        z2 = (i & 4) != 0 ? false : z2;
        str = (i & 8) != 0 ? null : str;
        Intrinsics.checkNotNullParameter(diffAwemeList, "diffAwemeList");
        this.LIZ = diffAwemeList;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = str;
    }
}
