package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.stage.ActivityStageBean;
import com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityBlockStage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.154G, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C154G {
    public final ActivityStageBean LIZ;
    public final C154H LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C154G)) {
            return false;
        }
        C154G c154g = (C154G) obj;
        return Intrinsics.areEqual(this.LIZ, c154g.LIZ) && Intrinsics.areEqual(this.LIZIZ, c154g.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C154H c154h = this.LIZIZ;
        return iHashCode + (c154h == null ? 0 : c154h.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WrappedStageBean(activityStageBean=");
        sb.append(this.LIZ);
        sb.append(", stageData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C154G() {
        this(new ActivityStageBean("", "", "", 0L, 0L, "", LuckyActivityBlockStage.UNKNOWN, "", 0, true), null);
    }

    public C154G(ActivityStageBean activityStageBean, C154H c154h) {
        Intrinsics.checkNotNullParameter(activityStageBean, "activityStageBean");
        this.LIZ = activityStageBean;
        this.LIZIZ = c154h;
    }
}
