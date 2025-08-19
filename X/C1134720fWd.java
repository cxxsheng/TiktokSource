package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fWd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134720fWd {
    public final C1133690fUy LIZ;
    public List<C1134810fWm> LIZIZ;
    public boolean LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1134720fWd() {
        this((C1133690fUy) null, (List) (0 == true ? 1 : 0), 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1134720fWd)) {
            return false;
        }
        C1134720fWd c1134720fWd = (C1134720fWd) obj;
        return Intrinsics.areEqual(this.LIZ, c1134720fWd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1134720fWd.LIZIZ) && this.LIZJ == c1134720fWd.LIZJ;
    }

    public final int hashCode() {
        C1133690fUy c1133690fUy = this.LIZ;
        int iHashCode = (c1133690fUy == null ? 0 : c1133690fUy.hashCode()) * 31;
        List<C1134810fWm> list = this.LIZIZ;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIData(pendantUIData=");
        sb.append(this.LIZ);
        sb.append(", pendantAnimationDataList=");
        sb.append(this.LIZIZ);
        sb.append(", isTemplateShow=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1134720fWd(C1133690fUy c1133690fUy, List list, int i) {
        this((i & 1) != 0 ? null : c1133690fUy, (List<C1134810fWm>) ((i & 2) != 0 ? null : list), false);
    }

    public C1134720fWd(C1133690fUy c1133690fUy, List<C1134810fWm> list, boolean z) {
        this.LIZ = c1133690fUy;
        this.LIZIZ = list;
        this.LIZJ = z;
    }
}
