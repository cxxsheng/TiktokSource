package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yzf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1883080yzf {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1883080yzf)) {
            return false;
        }
        C1883080yzf c1883080yzf = (C1883080yzf) obj;
        return Intrinsics.areEqual(this.LIZ, c1883080yzf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1883080yzf.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoInfo(desc=");
        sb.append(this.LIZ);
        sb.append(", totalTimeFormat=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1883080yzf(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
