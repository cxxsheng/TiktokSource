package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dq9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2272341Dq9 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final List<String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2272341Dq9)) {
            return false;
        }
        C2272341Dq9 c2272341Dq9 = (C2272341Dq9) obj;
        return Intrinsics.areEqual(this.LIZ, c2272341Dq9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2272341Dq9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2272341Dq9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2272341Dq9.LIZLLL) && this.LJ == c2272341Dq9.LJ && Intrinsics.areEqual(this.LJFF, c2272341Dq9.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31;
        List<String> list = this.LJFF;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SugSuggestData(id=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(", query=");
        sb.append(this.LIZJ);
        sb.append(", sessionId=");
        sb.append(this.LIZLLL);
        sb.append(", pos=");
        sb.append(this.LJ);
        sb.append(", hitWords=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2272341Dq9(int i, String id, String content, String query, String sessionId, List list) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ = id;
        this.LIZIZ = content;
        this.LIZJ = query;
        this.LIZLLL = sessionId;
        this.LJ = i;
        this.LJFF = list;
    }
}
