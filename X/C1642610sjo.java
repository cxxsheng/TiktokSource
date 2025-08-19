package X;

import com.bytedance.android.livesdk.gift.platform.business.pkTray.TrayActionType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sjo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642610sjo {
    public final TrayActionType LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1642610sjo) {
            return CheckNpe.checkEqual(((C1642610sjo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrayAction:%s,%s", LIZ());
    }

    public C1642610sjo(TrayActionType actionType, long j) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.LIZ = actionType;
        this.LIZIZ = j;
    }
}
