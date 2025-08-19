package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UOj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775740UOj {
    public final long LIZ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    public final int LIZIZ = 30;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C775740UOj) {
            return CheckNpe.checkEqual(((C775740UOj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublicScreenStateHelper$Companion$CommentMessageStateConfig:%s,%s", LIZ());
    }
}
