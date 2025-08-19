package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tfw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756970Tfw {
    public final ALSComponentFirstFrameMonitor$MonitorScene LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C756970Tfw)) {
            return false;
        }
        C756970Tfw c756970Tfw = (C756970Tfw) obj;
        return this.LIZ == c756970Tfw.LIZ && Intrinsics.areEqual(this.LIZIZ, c756970Tfw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c756970Tfw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c756970Tfw.LIZLLL) && this.LJ == c756970Tfw.LJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        long j = this.LJ;
        return iHashCode4 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(scene=");
        sb.append(this.LIZ);
        sb.append(", contentType=");
        sb.append(this.LIZIZ);
        sb.append(", shootWay=");
        sb.append(this.LIZJ);
        sb.append(", contentSource=");
        sb.append(this.LIZLLL);
        sb.append(", pageFirstFrame=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C756970Tfw(ALSComponentFirstFrameMonitor$MonitorScene scene, String str, String str2, String str3, long j) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = j;
    }
}
