package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cmf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244701Cmf<T> {
    public final List<C0O4I<T>> LIZ;
    public final T LIZIZ;
    public final boolean LIZJ;
    public final Bundle LIZLLL;
    public final C039G LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2244701Cmf)) {
            return false;
        }
        C2244701Cmf c2244701Cmf = (C2244701Cmf) obj;
        return Intrinsics.areEqual(this.LIZ, c2244701Cmf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2244701Cmf.LIZIZ) && this.LIZJ == c2244701Cmf.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2244701Cmf.LIZLLL) && Intrinsics.areEqual(this.LJ, c2244701Cmf.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        T t2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (t2 == null ? 0 : t2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Bundle bundle = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (bundle == null ? 0 : bundle.hashCode())) * 31;
        C039G c039g = this.LJ;
        return iHashCode3 + (c039g != null ? c039g.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComponentExecuteParam(componentStateInfos=");
        sb.append(this.LIZ);
        sb.append(", state=");
        sb.append(this.LIZIZ);
        sb.append(", async=");
        sb.append(this.LIZJ);
        sb.append(", bundle=");
        sb.append(this.LIZLLL);
        sb.append(", model=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2244701Cmf(List<C0O4I<T>> componentStateInfos, T t2, boolean z, Bundle bundle, C039G c039g) {
        Intrinsics.checkNotNullParameter(componentStateInfos, "componentStateInfos");
        this.LIZ = componentStateInfos;
        this.LIZIZ = t2;
        this.LIZJ = z;
        this.LIZLLL = bundle;
        this.LJ = c039g;
    }
}
