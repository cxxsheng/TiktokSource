package X;

import com.bytedance.ies.ugc.aweme.learning.model.ExternalFlowType;
import com.bytedance.ies.ugc.aweme.learning.model.FlowType;
import com.bytedance.ies.ugc.aweme.learning.model.PullType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AHU, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AHU {
    public final PullType LIZ;
    public final FlowType LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final ExternalFlowType LJFF;
    public final int LJI;
    public final Integer LJII;
    public final boolean LJIIIIZZ;
    public final Integer LJIIIZ;

    public C1AHU() {
        this(null, null, 0, null, false, null, 0, null, false, null, 1023);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1AHU)) {
            return false;
        }
        C1AHU c1ahu = (C1AHU) obj;
        return this.LIZ == c1ahu.LIZ && this.LIZIZ == c1ahu.LIZIZ && this.LIZJ == c1ahu.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1ahu.LIZLLL) && this.LJ == c1ahu.LJ && this.LJFF == c1ahu.LJFF && this.LJI == c1ahu.LJI && Intrinsics.areEqual(this.LJII, c1ahu.LJII) && this.LJIIIIZZ == c1ahu.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1ahu.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode()) * 31) + this.LJI) * 31;
        Integer num = this.LJII;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        Integer num2 = this.LJIIIZ;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedLearningRequest(pullType=");
        sb.append(this.LIZ);
        sb.append(", flowType=");
        sb.append(this.LIZIZ);
        sb.append(", count=");
        sb.append(this.LIZJ);
        sb.append(", clickedAwemeId=");
        sb.append(this.LIZLLL);
        sb.append(", isInternalFirstRequest=");
        sb.append(this.LJ);
        sb.append(", externalFlowType=");
        sb.append(this.LJFF);
        sb.append(", isFirstFeed=");
        sb.append(this.LJI);
        sb.append(", channelId=");
        sb.append(this.LJII);
        sb.append(", insertInterest=");
        sb.append(this.LJIIIIZZ);
        sb.append(", requestNum=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1AHU(PullType pullType, FlowType flowType, int i, String clickedAwemeId, boolean z, ExternalFlowType externalFlowType, int i2, Integer num, boolean z2, Integer num2, int i3) {
        pullType = (i3 & 1) != 0 ? PullType.REFRESH : pullType;
        flowType = (i3 & 2) != 0 ? FlowType.EXTERNAL : flowType;
        i = (i3 & 4) != 0 ? 10 : i;
        clickedAwemeId = (i3 & 8) != 0 ? "" : clickedAwemeId;
        z = (i3 & 16) != 0 ? false : z;
        externalFlowType = (i3 & 32) != 0 ? ExternalFlowType.CARD_LIST : externalFlowType;
        i2 = (i3 & 64) != 0 ? 0 : i2;
        num = (i3 & 128) != 0 ? null : num;
        z2 = (i3 & 256) != 0 ? false : z2;
        num2 = (i3 & 512) != 0 ? 0 : num2;
        Intrinsics.checkNotNullParameter(pullType, "pullType");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(clickedAwemeId, "clickedAwemeId");
        Intrinsics.checkNotNullParameter(externalFlowType, "externalFlowType");
        this.LIZ = pullType;
        this.LIZIZ = flowType;
        this.LIZJ = i;
        this.LIZLLL = clickedAwemeId;
        this.LJ = z;
        this.LJFF = externalFlowType;
        this.LJI = i2;
        this.LJII = num;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = num2;
    }
}
