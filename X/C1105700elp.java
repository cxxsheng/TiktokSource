package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0elp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1105700elp {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1105700elp) {
            return CheckNpe.checkEqual(((C1105700elp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SocialCampaignCommonParam:%s,%s,%s", LIZ());
    }

    public C1105700elp(String activityId, String topic, String taskToken) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(taskToken, "taskToken");
        this.LIZ = activityId;
        this.LIZIZ = topic;
        this.LIZJ = taskToken;
    }
}
