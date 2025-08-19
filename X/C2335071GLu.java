package X;

import com.bytedance.ies.nle.mediapublic.util.NLEMediaSessionArrayDiffUtil;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GLu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335071GLu {
    public final NLEMediaSessionArrayDiffUtil.ChangeType LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2335071GLu) {
            return CheckNpe.checkEqual(((C2335071GLu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NLEMediaSessionArrayDiffUtil$ChangeInfo:%s,%s,%s", LIZ());
    }

    public C2335071GLu() {
        this(NLEMediaSessionArrayDiffUtil.ChangeType.NONE, 0, 0);
    }

    public C2335071GLu(NLEMediaSessionArrayDiffUtil.ChangeType changeType, int i, int i2) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        this.LIZ = changeType;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
