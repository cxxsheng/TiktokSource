package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07m6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2002307m6 {
    public final List<Aweme> LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2002307m6)) {
            return false;
        }
        C2002307m6 c2002307m6 = (C2002307m6) obj;
        return Intrinsics.areEqual(this.LIZ, c2002307m6.LIZ) && this.LIZIZ == c2002307m6.LIZIZ && this.LIZJ == c2002307m6.LIZJ && this.LIZLLL == c2002307m6.LIZLLL && this.LJ == c2002307m6.LJ && Intrinsics.areEqual(this.LJFF, c2002307m6.LJFF) && Intrinsics.areEqual(this.LJI, c2002307m6.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str = this.LJFF;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdapterDataParams(data=");
        sb.append(this.LIZ);
        sb.append(", newCount=");
        sb.append(this.LIZIZ);
        sb.append(", preCount=");
        sb.append(this.LIZJ);
        sb.append(", isLoadMore=");
        sb.append(this.LIZLLL);
        sb.append(", isAdInsert=");
        sb.append(this.LJ);
        sb.append(", playSceneID=");
        sb.append(this.LJFF);
        sb.append(", eventType=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2002307m6() {
        this(new ArrayList(), 0, 0, false, false, "", "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2002307m6(List<? extends Aweme> data, int i, int i2, boolean z, boolean z2, String str, String str2) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = str;
        this.LJI = str2;
    }
}
