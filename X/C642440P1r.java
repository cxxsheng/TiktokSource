package X;

import com.bytedance.live.livelink.kmp.api.base.params.LiveRtcVideoParamsMode;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P1r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642440P1r {
    public static final C642330P1g LJII = new C642330P1g(800, 0, 15, 640, 368);
    public C0P2Q LIZ;
    public int LIZIZ;
    public C642600P2h LIZJ;
    public int LIZLLL;
    public C642330P1g LJ;
    public C642330P1g LJFF;
    public C642330P1g LJI;

    public C642440P1r() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C642440P1r)) {
            return false;
        }
        C642440P1r c642440P1r = (C642440P1r) obj;
        return Intrinsics.areEqual(this.LIZ, c642440P1r.LIZ) && this.LIZIZ == c642440P1r.LIZIZ && Intrinsics.areEqual(this.LIZJ, c642440P1r.LIZJ) && this.LIZLLL == c642440P1r.LIZLLL && Intrinsics.areEqual(this.LJ, c642440P1r.LJ) && Intrinsics.areEqual(this.LJFF, c642440P1r.LJFF) && Intrinsics.areEqual(this.LJI, c642440P1r.LJI);
    }

    public final int hashCode() {
        C0P2Q c0p2q = this.LIZ;
        int iHashCode = (((c0p2q == null ? 0 : c0p2q.hashCode()) * 31) + this.LIZIZ) * 31;
        C642600P2h c642600P2h = this.LIZJ;
        int iHashCode2 = (((iHashCode + (c642600P2h == null ? 0 : c642600P2h.hashCode())) * 31) + this.LIZLLL) * 31;
        C642330P1g c642330P1g = this.LJ;
        int iHashCode3 = (iHashCode2 + (c642330P1g == null ? 0 : c642330P1g.hashCode())) * 31;
        C642330P1g c642330P1g2 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (c642330P1g2 == null ? 0 : c642330P1g2.hashCode())) * 31;
        C642330P1g c642330P1g3 = this.LJI;
        return iHashCode4 + (c642330P1g3 != null ? c642330P1g3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveRTCVideoParam(serverMixParam=");
        sb.append(this.LIZ);
        sb.append(", rtcMixType=");
        sb.append(this.LIZIZ);
        sb.append(", rtcPerformanceProfiles=");
        sb.append(this.LIZJ);
        sb.append(", rtcUpStreamVideoParamsMode=");
        sb.append(this.LIZLLL);
        sb.append(", serverDefineUpstreamVideoParam=");
        sb.append(this.LJ);
        sb.append(", clientMixUpstreamVideoParam=");
        sb.append(this.LJFF);
        sb.append(", serverMixUpstreamVideoParam=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C642440P1r(int i) {
        int value = LiveRtcVideoParamsMode.DEFAULT_LIVE_VIDEO_MODE.getValue();
        this.LIZ = null;
        this.LIZIZ = 0;
        this.LIZJ = null;
        this.LIZLLL = value;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public final C642330P1g LIZ(C0P1M c0p1m) {
        C642330P1g c642330P1g;
        int i = this.LIZLLL;
        int value = LiveRtcVideoParamsMode.DEFAULT_LIVE_VIDEO_MODE.getValue();
        C642330P1g c642330P1g2 = LJII;
        if (i != value) {
            if (i == LiveRtcVideoParamsMode.SERVER_LIVE_VIDEO_MODE.getValue()) {
                c642330P1g = this.LJ;
                if (c642330P1g != null) {
                    return c642330P1g;
                }
            } else if (i == LiveRtcVideoParamsMode.ONE_TO_ONE_lIVE_VIDEO_MODE.getValue()) {
                if (c0p1m != null && c0p1m.LJIILLIIL()) {
                    c642330P1g = this.LJFF;
                    if (c642330P1g == null) {
                        return c642330P1g2;
                    }
                } else {
                    c642330P1g = this.LJI;
                    if (c642330P1g == null) {
                        return c642330P1g2;
                    }
                }
                return c642330P1g;
            }
        }
        return c642330P1g2;
    }
}
