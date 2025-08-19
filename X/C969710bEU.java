package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969710bEU {
    public final String LIZ = null;
    public final List<C346901Ge> LIZIZ = null;
    public final int LIZJ = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969710bEU)) {
            return false;
        }
        C969710bEU c969710bEU = (C969710bEU) obj;
        return Intrinsics.areEqual(this.LIZ, c969710bEU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c969710bEU.LIZIZ) && this.LIZJ == c969710bEU.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C346901Ge> list = this.LIZIZ;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlotChangeEvent(sendTogetherId=");
        sb.append(this.LIZ);
        sb.append(", slotList=");
        sb.append(this.LIZIZ);
        sb.append(", currentCount=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
