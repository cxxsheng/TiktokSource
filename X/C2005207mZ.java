package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07mZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2005207mZ {
    public final List<String> LIZ;
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2005207mZ)) {
            return false;
        }
        C2005207mZ c2005207mZ = (C2005207mZ) obj;
        return Intrinsics.areEqual(this.LIZ, c2005207mZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2005207mZ.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMThreadSessionInfoConfig(threadRootMsgNeedCurrentSessionCellList=");
        sb.append(this.LIZ);
        sb.append(", threadMsgNeedRootSessionCellList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2005207mZ() {
        this(null, null);
    }

    public C2005207mZ(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
