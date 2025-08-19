package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.signal.config.DesktopSignal;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f6e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118610f6e {
    public final String LIZ = "search_business";
    public final List<DesktopSignal> LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1118610f6e)) {
            return false;
        }
        C1118610f6e c1118610f6e = (C1118610f6e) obj;
        return Intrinsics.areEqual(this.LIZ, c1118610f6e.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1118610f6e.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1118610f6e.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<DesktopSignal> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SignalStrategyConfigInfo(consumerScene=");
        sb.append(this.LIZ);
        sb.append(", defaultData=");
        sb.append(this.LIZIZ);
        sb.append(", installName=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1118610f6e(List list, String str) {
        this.LIZIZ = list;
        this.LIZJ = str;
    }
}
