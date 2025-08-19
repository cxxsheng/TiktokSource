package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Awc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283190Awc {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C283190Awc) {
            return CheckNpe.checkEqual(((C283190Awc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoTalkApplyVerifyModeChangeEvent:%s", LIZ());
    }

    public C283190Awc(boolean z) {
        this.LIZ = z;
    }
}
