package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v5N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1732860v5N {
    public final Aweme LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1732860v5N)) {
            return false;
        }
        C1732860v5N c1732860v5N = (C1732860v5N) obj;
        return Intrinsics.areEqual(this.LIZ, c1732860v5N.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1732860v5N.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1732860v5N.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1732860v5N.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        return ((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraParams(aweme=");
        sb.append(this.LIZ);
        sb.append(", cameraFacing=");
        sb.append(this.LIZIZ);
        sb.append(", shootWay=");
        sb.append(this.LIZJ);
        sb.append(", entrance=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1732860v5N(Aweme aweme, Integer num, String shootWay, String entrance) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        this.LIZ = aweme;
        this.LIZIZ = num;
        this.LIZJ = shootWay;
        this.LIZLLL = entrance;
    }
}
