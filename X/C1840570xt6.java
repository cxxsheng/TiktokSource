package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xt6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840570xt6 {
    public final C1840670xtG LIZ;
    public final int LIZIZ;
    public final List<IMContact> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1840570xt6)) {
            return false;
        }
        C1840570xt6 c1840570xt6 = (C1840570xt6) obj;
        return Intrinsics.areEqual(this.LIZ, c1840570xt6.LIZ) && this.LIZIZ == c1840570xt6.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1840570xt6.LIZJ);
    }

    public final int hashCode() {
        C1840670xtG c1840670xtG = this.LIZ;
        return ((((c1840670xtG == null ? 0 : c1840670xtG.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataSectionInfo(sectionInfoParam=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", list=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1840570xt6(C1840670xtG c1840670xtG, int i, List<IMContact> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = c1840670xtG;
        this.LIZIZ = i;
        this.LIZJ = list;
    }
}
