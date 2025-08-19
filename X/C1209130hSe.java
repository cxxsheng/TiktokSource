package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hSe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209130hSe {
    public final boolean LIZ;
    public final List<C1209370hT2> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1209130hSe)) {
            return false;
        }
        C1209130hSe c1209130hSe = (C1209130hSe) obj;
        return this.LIZ == c1209130hSe.LIZ && Intrinsics.areEqual(this.LIZIZ, c1209130hSe.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<C1209370hT2> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CopilotSpanInfo(hasFinish=");
        sb.append(this.LIZ);
        sb.append(", copilotSpanList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1209130hSe(boolean z, List<C1209370hT2> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
