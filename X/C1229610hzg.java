package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hzg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229610hzg implements InterfaceC534800KrT {
    public final String LIZ;
    public final AbstractC2204171B8i LIZIZ;
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1229610hzg)) {
            return false;
        }
        C1229610hzg c1229610hzg = (C1229610hzg) obj;
        return Intrinsics.areEqual(this.LIZ, c1229610hzg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1229610hzg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1229610hzg.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        AbstractC2204171B8i abstractC2204171B8i = this.LIZIZ;
        return ((iHashCode + (abstractC2204171B8i == null ? 0 : abstractC2204171B8i.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BizManualEvent(eventName=");
        sb.append(this.LIZ);
        sb.append(", cardContext=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1229610hzg(String eventName, AbstractC2204171B8i abstractC2204171B8i, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = eventName;
        this.LIZIZ = abstractC2204171B8i;
        this.LIZJ = extra;
    }
}
