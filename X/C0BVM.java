package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BVM, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BVM {
    public final String LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final Long LIZLLL;
    public final boolean LJ;
    public boolean LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0BVM)) {
            return false;
        }
        C0BVM c0bvm = (C0BVM) obj;
        return Intrinsics.areEqual(this.LIZ, c0bvm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0bvm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0bvm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0bvm.LIZLLL) && this.LJ == c0bvm.LJ && this.LJFF == c0bvm.LJFF && this.LJI == c0bvm.LJI;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Long l = this.LIZJ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        return ((((((iHashCode2 + (l2 != null ? l2.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraViewData(rtcUid=");
        sb.append(this.LIZ);
        sb.append(", deviceName=");
        sb.append(this.LIZIZ);
        sb.append(", viewId=");
        sb.append(this.LIZJ);
        sb.append(", deviceId=");
        sb.append(this.LIZLLL);
        sb.append(", isShowing=");
        sb.append(this.LJ);
        sb.append(", selected=");
        sb.append(this.LJFF);
        sb.append(", isCamera=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0BVM(String rtcUid, String deviceName, Long l, Long l2, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(rtcUid, "rtcUid");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        this.LIZ = rtcUid;
        this.LIZIZ = deviceName;
        this.LIZJ = l;
        this.LIZLLL = l2;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = z3;
    }
}
