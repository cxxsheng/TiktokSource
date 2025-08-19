package X;

import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PD3, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PD3 {
    public final KtvMusic LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;
    public final Long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0PD3)) {
            return false;
        }
        C0PD3 c0pd3 = (C0PD3) obj;
        return Intrinsics.areEqual(this.LIZ, c0pd3.LIZ) && this.LIZIZ == c0pd3.LIZIZ && this.LIZJ == c0pd3.LIZJ && this.LIZLLL == c0pd3.LIZLLL && Intrinsics.areEqual(this.LJ, c0pd3.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        long j = this.LIZLLL;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        Long l = this.LJ;
        return i + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BGMMusicParams(music=");
        sb.append(this.LIZ);
        sb.append(", enableMixer=");
        sb.append(this.LIZIZ);
        sb.append(", enableKtvAccurateProgress=");
        sb.append(this.LIZJ);
        sb.append(", startTimeMs=");
        sb.append(this.LIZLLL);
        sb.append(", assignedDuration=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0PD3(KtvMusic music, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(music, "music");
        this.LIZ = music;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = 0L;
        this.LJ = null;
    }
}
