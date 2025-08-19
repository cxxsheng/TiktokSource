package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qxw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574490qxw {
    public final boolean LIZ;
    public final String LIZIZ;
    public final AbstractC917010ZrU LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1574490qxw)) {
            return false;
        }
        C1574490qxw c1574490qxw = (C1574490qxw) obj;
        return this.LIZ == c1574490qxw.LIZ && Intrinsics.areEqual(this.LIZIZ, c1574490qxw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1574490qxw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1574490qxw.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = (((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardStatusData(isSuccess=");
        sb.append(this.LIZ);
        sb.append(", componentId=");
        sb.append(this.LIZIZ);
        sb.append(", slot=");
        sb.append(this.LIZJ);
        sb.append(", failReason=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1574490qxw(boolean z, String componentId, AbstractC917010ZrU slot, String str) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(slot, "slot");
        this.LIZ = z;
        this.LIZIZ = componentId;
        this.LIZJ = slot;
        this.LIZLLL = str;
    }
}
