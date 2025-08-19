package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BOp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208401BOp {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public List<C2208391BOo> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2208401BOp)) {
            return false;
        }
        C2208401BOp c2208401BOp = (C2208401BOp) obj;
        return Intrinsics.areEqual(this.LIZ, c2208401BOp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2208401BOp.LIZIZ) && this.LIZJ == c2208401BOp.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2208401BOp.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        List<C2208391BOo> list = this.LIZLLL;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MainBottomTabConfigAdapterTab(id=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", isTopBottomReplace=");
        sb.append(this.LIZJ);
        sb.append(", subChannels=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2208401BOp(String id, String name) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = id;
        this.LIZIZ = name;
        this.LIZJ = false;
        this.LIZLLL = null;
    }
}
