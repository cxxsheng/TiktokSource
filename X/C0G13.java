package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G13, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G13 {
    public final List<C0G12> LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0G13)) {
            return false;
        }
        C0G13 c0g13 = (C0G13) obj;
        return Intrinsics.areEqual(this.LIZ, c0g13.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0g13.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0g13.LIZJ);
    }

    public final int hashCode() {
        List<C0G12> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericEffectSearchTipsModel(data=");
        sb.append(this.LIZ);
        sb.append(", searchTips=");
        sb.append(this.LIZIZ);
        sb.append(", imprId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0G13() {
        this(null, null, null);
    }

    public C0G13(List<C0G12> list, String str, String str2) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
