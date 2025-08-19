package X;

import com.bytedance.ug.sdk.luckydog.api.stage.ActivityStageBean;
import com.bytedance.ug.sdk.luckydog.api.stage.IActivityStatusListener;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.151y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204963151y {
    public final IActivityStatusListener LIZ;
    public final ActivityStageBean LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C204963151y) {
            return CheckNpe.checkEqual(((C204963151y) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyActivityStageManager$MessageBean:%s,%s,%s", LIZ());
    }

    public C204963151y(long j, ActivityStageBean activityStageBean, IActivityStatusListener iActivityStatusListener) {
        this.LIZ = iActivityStatusListener;
        this.LIZIZ = activityStageBean;
        this.LIZJ = j;
    }
}
