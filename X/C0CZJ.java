package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZJ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CZJ {
    public final boolean LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CZJ)) {
            return false;
        }
        C0CZJ c0czj = (C0CZJ) obj;
        return this.LIZ == c0czj.LIZ && Intrinsics.areEqual(this.LIZIZ, c0czj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0czj.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31;
        List<String> list = this.LIZJ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewMannorWidgetEvent(visible=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", showOrHideList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CZJ(boolean z, String type, List<String> list) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = z;
        this.LIZIZ = type;
        this.LIZJ = list;
    }
}
