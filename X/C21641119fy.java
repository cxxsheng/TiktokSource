package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.anchor.framework.util.animation.StrategyTypeEnum;
import com.ss.ugc.aweme.AnchorDisplayControl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19fy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21641119fy {
    public AnchorDisplayControl LIZ;
    public boolean LIZIZ;
    public StrategyTypeEnum LIZJ;
    public long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21641119fy)) {
            return false;
        }
        C21641119fy c21641119fy = (C21641119fy) obj;
        return Intrinsics.areEqual(this.LIZ, c21641119fy.LIZ) && this.LIZIZ == c21641119fy.LIZIZ && this.LIZJ == c21641119fy.LIZJ && this.LIZLLL == c21641119fy.LIZLLL;
    }

    public final int hashCode() {
        AnchorDisplayControl anchorDisplayControl = this.LIZ;
        int iHashCode = (((((anchorDisplayControl == null ? 0 : anchorDisplayControl.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31;
        long j = this.LIZLLL;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrategyControlModify(rawStrategy=");
        sb.append(this.LIZ);
        sb.append(", enableAnimation=");
        sb.append(this.LIZIZ);
        sb.append(", strategyTypeModify=");
        sb.append(this.LIZJ);
        sb.append(", delayTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21641119fy(AnchorDisplayControl anchorDisplayControl, boolean z, StrategyTypeEnum strategyTypeModify, long j) {
        Intrinsics.checkNotNullParameter(strategyTypeModify, "strategyTypeModify");
        this.LIZ = anchorDisplayControl;
        this.LIZIZ = z;
        this.LIZJ = strategyTypeModify;
        this.LIZLLL = j;
    }
}
