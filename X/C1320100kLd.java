package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kLd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320100kLd extends AbstractC1320130kLg {
    public final List<Aweme> LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final AbstractC1320090kLc LIZLLL;
    public final Object LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1320100kLd)) {
            return false;
        }
        C1320100kLd c1320100kLd = (C1320100kLd) obj;
        return Intrinsics.areEqual(this.LIZ, c1320100kLd.LIZ) && this.LIZIZ == c1320100kLd.LIZIZ && this.LIZJ == c1320100kLd.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1320100kLd.LIZLLL) && Intrinsics.areEqual(this.LJ, c1320100kLd.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31;
        Object obj = this.LJ;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Success(list=");
        sb.append(this.LIZ);
        sb.append(", loadType=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(", node=");
        sb.append(this.LIZLLL);
        sb.append(", result=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1320100kLd(List<? extends Aweme> list, int i, boolean z, AbstractC1320090kLc node, Object obj) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(node, "node");
        this.LIZ = list;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = node;
        this.LJ = obj;
    }
}
