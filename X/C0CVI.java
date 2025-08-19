package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVI, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CVI {
    public String LIZ;
    public String LIZIZ;
    public Integer LIZJ;
    public Integer LIZLLL;

    public C0CVI() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CVI)) {
            return false;
        }
        C0CVI c0cvi = (C0CVI) obj;
        return Intrinsics.areEqual(this.LIZ, c0cvi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cvi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cvi.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0cvi.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareParams(userAddrId=");
        sb.append(this.LIZ);
        sb.append(", packLogId=");
        sb.append(this.LIZIZ);
        sb.append(", addrType=");
        sb.append(this.LIZJ);
        sb.append(", shopRecTabIndex=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CVI(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }
}
