package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969740bEX {
    public final String LIZ;
    public final List<C1640000sfb> LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969740bEX)) {
            return false;
        }
        C969740bEX c969740bEX = (C969740bEX) obj;
        return Intrinsics.areEqual(this.LIZ, c969740bEX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c969740bEX.LIZIZ) && this.LIZJ == c969740bEX.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C1640000sfb> list = this.LIZIZ;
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

    public C969740bEX() {
        this(null, null, 0);
    }

    public C969740bEX(String str, List<C1640000sfb> list, int i) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = i;
    }
}
