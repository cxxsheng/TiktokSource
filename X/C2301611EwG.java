package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EwG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301611EwG {
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2301611EwG)) {
            return false;
        }
        C2301611EwG c2301611EwG = (C2301611EwG) obj;
        return Intrinsics.areEqual(this.LIZ, c2301611EwG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2301611EwG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2301611EwG.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedirectOutputInfo(schema=");
        sb.append(this.LIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C2301611EwG(String str) {
        this(str, 0, "");
    }

    public C2301611EwG(String str, Integer num, String str2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
    }
}
