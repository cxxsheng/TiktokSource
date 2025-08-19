package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zmp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914120Zmp {
    public final String LIZ;
    public final long[] LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C914120Zmp)) {
            return false;
        }
        C914120Zmp c914120Zmp = (C914120Zmp) obj;
        return Intrinsics.areEqual(this.LIZ, c914120Zmp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c914120Zmp.LIZIZ) && this.LIZJ == c914120Zmp.LIZJ && Intrinsics.areEqual(this.LIZLLL, c914120Zmp.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long[] jArr = this.LIZIZ;
        return ((((iHashCode + (jArr == null ? 0 : Arrays.hashCode(jArr))) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FloatWindowEnterConfig(drawUrl=");
        sb.append(this.LIZ);
        sb.append(", roomIds=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", isFromXTab=");
        sb.append(this.LIZJ);
        sb.append(", multiTabEvent=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C914120Zmp(String drawUrl, long[] jArr, boolean z, String multiTabEvent) {
        Intrinsics.checkNotNullParameter(drawUrl, "drawUrl");
        Intrinsics.checkNotNullParameter(multiTabEvent, "multiTabEvent");
        this.LIZ = drawUrl;
        this.LIZIZ = jArr;
        this.LIZJ = z;
        this.LIZLLL = multiTabEvent;
    }
}
