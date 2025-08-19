package X;

import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.CloseChallengeType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pa1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C651380Pa1 {
    public final CloseChallengeType LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C651380Pa1) {
            return CheckNpe.checkEqual(((C651380Pa1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CloseChallengeEvent:%s,%s", LIZ());
    }

    public C651380Pa1() {
        this(CloseChallengeType.UNKNOWN, false);
    }

    public C651380Pa1(CloseChallengeType closeChallengeType, boolean z) {
        Intrinsics.checkNotNullParameter(closeChallengeType, "closeChallengeType");
        this.LIZ = closeChallengeType;
        this.LIZIZ = z;
    }
}
