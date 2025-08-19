package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SecType;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.141l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202402141l {
    public final Map<SecType, List<C141Y>> LIZ;
    public final Context LIZIZ;
    public final Map<SecType, C202406141p> LIZJ;
    public final List<C141Y> LIZLLL;
    public final int LJ;
    public final C141S LJFF;
    public final Map<C141R<Object>, List<C141Y>> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C202402141l)) {
            return false;
        }
        C202402141l c202402141l = (C202402141l) obj;
        return Intrinsics.areEqual(this.LIZ, c202402141l.LIZ) && Intrinsics.areEqual(this.LIZIZ, c202402141l.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c202402141l.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c202402141l.LIZLLL) && this.LJ == c202402141l.LJ && Intrinsics.areEqual(this.LJFF, c202402141l.LJFF) && Intrinsics.areEqual(this.LJI, c202402141l.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31;
        C141S c141s = this.LJFF;
        return ((iHashCode + (c141s == null ? 0 : c141s.hashCode())) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InsertHighValueMethodParams(tempListMap=");
        sb.append(this.LIZ);
        sb.append(", context=");
        sb.append(this.LIZIZ);
        sb.append(", newMap=");
        sb.append(this.LIZJ);
        sb.append(", resultList=");
        sb.append(this.LIZLLL);
        sb.append(", meaningfulCnt=");
        sb.append(this.LJ);
        sb.append(", bizConfig=");
        sb.append(this.LJFF);
        sb.append(", tempBizMap=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C202402141l(Map<SecType, List<C141Y>> tempListMap, Context context, Map<SecType, C202406141p> newMap, List<C141Y> resultList, int i, C141S c141s, Map<C141R<Object>, List<C141Y>> tempBizMap) {
        Intrinsics.checkNotNullParameter(tempListMap, "tempListMap");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(newMap, "newMap");
        Intrinsics.checkNotNullParameter(resultList, "resultList");
        Intrinsics.checkNotNullParameter(tempBizMap, "tempBizMap");
        this.LIZ = tempListMap;
        this.LIZIZ = context;
        this.LIZJ = newMap;
        this.LIZLLL = resultList;
        this.LJ = i;
        this.LJFF = c141s;
        this.LJI = tempBizMap;
    }
}
