package X;

import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.bean.live_tab.banner.OperationBanner;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Exq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C385870Exq {
    public final int LIZ;
    public final OperationBanner LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final float LJ;
    public final Function3<Room, Integer, Map<String, ? extends Object>, Unit> LJFF;
    public final Function1<Integer, Unit> LJI;

    static {
        OperationBanner.Companion companion = OperationBanner.Companion;
    }

    public C385870Exq() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C385870Exq)) {
            return false;
        }
        C385870Exq c385870Exq = (C385870Exq) obj;
        return this.LIZ == c385870Exq.LIZ && Intrinsics.areEqual(this.LIZIZ, c385870Exq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c385870Exq.LIZJ) && this.LIZLLL == c385870Exq.LIZLLL && C386750EzG.LIZIZ(this.LJ, c385870Exq.LJ) && Intrinsics.areEqual(this.LJFF, c385870Exq.LJFF) && Intrinsics.areEqual(this.LJI, c385870Exq.LJI);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OperationBannerCardInfo(itemType=");
        sb.append(this.LIZ);
        sb.append(", banner=");
        sb.append(this.LIZIZ);
        sb.append(", requestId=");
        sb.append(this.LIZJ);
        sb.append(", bannerInitIndex=");
        sb.append(this.LIZLLL);
        sb.append(", containerWidth=");
        sb.append((Object) C386750EzG.LIZJ(this.LJ));
        sb.append(", onClick=");
        sb.append(this.LJFF);
        sb.append(", onCenterItemShow=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iHashCode;
        int i = this.LIZ * 31;
        OperationBanner operationBanner = this.LIZIZ;
        int iHashCode2 = 0;
        if (operationBanner == null) {
            iHashCode = 0;
        } else {
            iHashCode = operationBanner.hashCode();
        }
        int iHashCode3 = (((((((i + iHashCode) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + Float.floatToIntBits(this.LJ)) * 31;
        Function3<Room, Integer, Map<String, ? extends Object>, Unit> function3 = this.LJFF;
        if (function3 != null) {
            iHashCode2 = function3.hashCode();
        }
        return ((iHashCode3 + iHashCode2) * 31) + this.LJI.hashCode();
    }

    public C385870Exq(int i, OperationBanner operationBanner, String requestId, int i2, float f, Function3 function3, Function1 onCenterItemShow) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(onCenterItemShow, "onCenterItemShow");
        this.LIZ = i;
        this.LIZIZ = operationBanner;
        this.LIZJ = requestId;
        this.LIZLLL = i2;
        this.LJ = f;
        this.LJFF = function3;
        this.LJI = onCenterItemShow;
    }
}
