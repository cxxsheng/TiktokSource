package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VEUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K3V, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0K3V {
    public final boolean LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final VEUtils.VEVideoFileInfo LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0K3V)) {
            return false;
        }
        C0K3V c0k3v = (C0K3V) obj;
        return this.LIZ == c0k3v.LIZ && Intrinsics.areEqual(this.LIZIZ, c0k3v.LIZIZ) && this.LIZJ == c0k3v.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0k3v.LIZLLL) && this.LJ == c0k3v.LJ && Intrinsics.areEqual(this.LJFF, c0k3v.LJFF) && Intrinsics.areEqual(this.LJI, c0k3v.LJI);
    }

    public final int hashCode() {
        int iHashCode = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int iHashCode2 = (((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF.hashCode()) * 31;
        VEUtils.VEVideoFileInfo vEVideoFileInfo = this.LJI;
        return iHashCode2 + (vEVideoFileInfo == null ? 0 : vEVideoFileInfo.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCheckInfo(success=");
        sb.append(this.LIZ);
        sb.append(", checkerType=");
        sb.append(this.LIZIZ);
        sb.append(", costTime=");
        sb.append(this.LIZJ);
        sb.append(", fileSuffix=");
        sb.append(this.LIZLLL);
        sb.append(", errorCode=");
        sb.append(this.LJ);
        sb.append(", errorMsg=");
        sb.append(this.LJFF);
        sb.append(", videoFileInfo=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0K3V(boolean z, String str, long j, String str2, int i, String str3) {
        this(z, str, j, str2, i, str3, null);
    }

    public C0K3V(boolean z, String checkerType, long j, String fileSuffix, int i, String errorMsg, VEUtils.VEVideoFileInfo vEVideoFileInfo) {
        Intrinsics.checkNotNullParameter(checkerType, "checkerType");
        Intrinsics.checkNotNullParameter(fileSuffix, "fileSuffix");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZ = z;
        this.LIZIZ = checkerType;
        this.LIZJ = j;
        this.LIZLLL = fileSuffix;
        this.LJ = i;
        this.LJFF = errorMsg;
        this.LJI = vEVideoFileInfo;
    }
}
