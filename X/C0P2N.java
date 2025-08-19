package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P2N, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P2N {
    public String LIZ;
    public String LIZIZ;
    public C0P2M LIZJ;
    public C642440P1r LIZLLL;

    public C0P2N() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0P2N)) {
            return false;
        }
        C0P2N c0p2n = (C0P2N) obj;
        return Intrinsics.areEqual(this.LIZ, c0p2n.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0p2n.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0p2n.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0p2n.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C0P2M c0p2m = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c0p2m == null ? 0 : c0p2m.hashCode())) * 31;
        C642440P1r c642440P1r = this.LIZLLL;
        return iHashCode3 + (c642440P1r != null ? c642440P1r.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveRTCExtInfo(infoString=");
        sb.append(this.LIZ);
        sb.append(", rtcBusinessId=");
        sb.append(this.LIZIZ);
        sb.append(", rtcEngineConfig=");
        sb.append(this.LIZJ);
        sb.append(", rtcVideoParam=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0P2N(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }
}
