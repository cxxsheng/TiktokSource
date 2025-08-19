package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777350UUo {
    public Integer LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;
    public final Long LIZLLL;

    public C777350UUo() {
        this(null, null, null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777350UUo)) {
            return false;
        }
        C777350UUo c777350UUo = (C777350UUo) obj;
        return Intrinsics.areEqual(this.LIZ, c777350UUo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c777350UUo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c777350UUo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c777350UUo.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.LIZLLL;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlsGuestRequestHostParam(actionType=");
        sb.append(this.LIZ);
        sb.append(", actionParam=");
        sb.append(this.LIZIZ);
        sb.append(", actionPreLoad=");
        sb.append(this.LIZJ);
        sb.append(", actionTimeStamp=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C777350UUo(Boolean bool, Integer num, Long l, String str, int i) {
        num = (i & 1) != 0 ? 0 : num;
        str = (i & 2) != 0 ? null : str;
        bool = (i & 4) != 0 ? Boolean.FALSE : bool;
        l = (i & 8) != 0 ? 0L : l;
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = bool;
        this.LIZLLL = l;
    }
}
