package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a2Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923870a2Y {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public C923870a2Y() {
        this(null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C923870a2Y)) {
            return false;
        }
        C923870a2Y c923870a2Y = (C923870a2Y) obj;
        return Intrinsics.areEqual(this.LIZ, c923870a2Y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c923870a2Y.LIZIZ) && this.LIZJ == c923870a2Y.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreamInfo(defaultResolution=");
        sb.append(this.LIZIZ);
        sb.append(", isMute=");
        sb.append(this.LIZJ);
        sb.append(", streamData=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C923870a2Y(String str, String str2, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = false;
    }
}
