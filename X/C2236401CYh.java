package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CYh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236401CYh {
    public final boolean LIZ;
    public final BaseNotice LIZIZ;
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2236401CYh)) {
            return false;
        }
        C2236401CYh c2236401CYh = (C2236401CYh) obj;
        return this.LIZ == c2236401CYh.LIZ && Intrinsics.areEqual(this.LIZIZ, c2236401CYh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2236401CYh.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        BaseNotice baseNotice = this.LIZIZ;
        int iHashCode = (i + (baseNotice == null ? 0 : baseNotice.hashCode())) * 31;
        List<String> list = this.LIZJ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MuteNoticeParam(disable=");
        sb.append(this.LIZ);
        sb.append(", baseNotice=");
        sb.append(this.LIZIZ);
        sb.append(", disableKeysList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2236401CYh(BaseNotice baseNotice, List list, boolean z) {
        this.LIZ = z;
        this.LIZIZ = baseNotice;
        this.LIZJ = list;
    }
}
