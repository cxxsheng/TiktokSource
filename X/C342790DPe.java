package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DPe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342790DPe {
    public final String LIZ;
    public final List<C342820DPh> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C342790DPe)) {
            return false;
        }
        C342790DPe c342790DPe = (C342790DPe) obj;
        return Intrinsics.areEqual(this.LIZ, c342790DPe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c342790DPe.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C342820DPh> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CombinationSkusVO(combinationId=");
        sb.append(this.LIZ);
        sb.append(", skuInfoList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C342790DPe() {
        this(null, null);
    }

    public C342790DPe(String str, List<C342820DPh> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
