package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07m9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2002607m9 {
    public final String LIZ;
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2002607m9)) {
            return false;
        }
        C2002607m9 c2002607m9 = (C2002607m9) obj;
        return Intrinsics.areEqual(this.LIZ, c2002607m9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2002607m9.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewSearchBottomBarState(awemeId=");
        sb.append(this.LIZ);
        sb.append(", barMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2002607m9(String awemeId, List<String> list) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.LIZ = awemeId;
        this.LIZIZ = list;
    }
}
