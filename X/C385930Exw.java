package X;

import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.bean.live_tab.banner.OperationCard;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Exw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C385930Exw {
    public final int LIZ;
    public final OperationCard LIZIZ;
    public final float LIZJ;
    public final String LIZLLL;
    public final Function3<Room, Integer, Map<String, ? extends Object>, Unit> LJ;
    public final boolean LJFF;

    public C385930Exw() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C385930Exw)) {
            return false;
        }
        C385930Exw c385930Exw = (C385930Exw) obj;
        return this.LIZ == c385930Exw.LIZ && Intrinsics.areEqual(this.LIZIZ, c385930Exw.LIZIZ) && Float.compare(this.LIZJ, c385930Exw.LIZJ) == 0 && Intrinsics.areEqual(this.LIZLLL, c385930Exw.LIZLLL) && Intrinsics.areEqual(this.LJ, c385930Exw.LJ) && this.LJFF == c385930Exw.LJFF;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        OperationCard operationCard = this.LIZIZ;
        int iHashCode = (((((i + (operationCard == null ? 0 : operationCard.hashCode())) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + this.LIZLLL.hashCode()) * 31;
        Function3<Room, Integer, Map<String, ? extends Object>, Unit> function3 = this.LJ;
        return ((iHashCode + (function3 != null ? function3.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OperationBannerItemInfo(itemType=");
        sb.append(this.LIZ);
        sb.append(", cardData=");
        sb.append(this.LIZIZ);
        sb.append(", scale=");
        sb.append(this.LIZJ);
        sb.append(", requestId=");
        sb.append(this.LIZLLL);
        sb.append(", onClick=");
        sb.append(this.LJ);
        sb.append(", showLivingStatus=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C385930Exw(int i, OperationCard operationCard, float f, String requestId, Function3 function3) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.LIZ = i;
        this.LIZIZ = operationCard;
        this.LIZJ = f;
        this.LIZLLL = requestId;
        this.LJ = function3;
        this.LJFF = true;
    }
}
