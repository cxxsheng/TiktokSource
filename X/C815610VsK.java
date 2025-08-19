package X;

import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.NoticeType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VsK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815610VsK {
    public final C2246471CpW LIZ;
    public final List<Integer> LIZIZ;
    public final String LIZJ;
    public final NoticeType LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C815610VsK) {
            return CheckNpe.checkEqual(((C815610VsK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AntiAddictionPushConfigV2:%s,%s,%s,%s", LIZ());
    }

    public C815610VsK(C2246471CpW antiAddictionPushConfig, List<Integer> secondaryButtonConfigs, String secondaryRemindTitle, NoticeType noticeType) {
        Intrinsics.checkNotNullParameter(antiAddictionPushConfig, "antiAddictionPushConfig");
        Intrinsics.checkNotNullParameter(secondaryButtonConfigs, "secondaryButtonConfigs");
        Intrinsics.checkNotNullParameter(secondaryRemindTitle, "secondaryRemindTitle");
        Intrinsics.checkNotNullParameter(noticeType, "noticeType");
        this.LIZ = antiAddictionPushConfig;
        this.LIZIZ = secondaryButtonConfigs;
        this.LIZJ = secondaryRemindTitle;
        this.LIZLLL = noticeType;
    }
}
