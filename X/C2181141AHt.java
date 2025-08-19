package X;

import com.bytedance.ies.ugc.aweme.learning.model.ActivityTopic;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AHt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181141AHt {
    public final String LIZ;
    public final ActivityTopic LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2181141AHt)) {
            return false;
        }
        C2181141AHt c2181141AHt = (C2181141AHt) obj;
        return Intrinsics.areEqual(this.LIZ, c2181141AHt.LIZ) && this.LIZIZ == c2181141AHt.LIZIZ && this.LIZJ == c2181141AHt.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2181141AHt.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        ActivityTopic activityTopic = this.LIZIZ;
        int iHashCode2 = activityTopic == null ? 0 : activityTopic.hashCode();
        long j = this.LIZJ;
        return ((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityTriggerRequest(activityId=");
        sb.append(this.LIZ);
        sb.append(", topic=");
        sb.append(this.LIZIZ);
        sb.append(", duration=");
        sb.append(this.LIZJ);
        sb.append(", itemId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2181141AHt() {
        this("", null, -1L, "");
    }

    public C2181141AHt(String activityId, ActivityTopic activityTopic, long j, String itemId) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.LIZ = activityId;
        this.LIZIZ = activityTopic;
        this.LIZJ = j;
        this.LIZLLL = itemId;
    }
}
