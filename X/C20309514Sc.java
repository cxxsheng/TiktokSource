package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Sc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20309514Sc {
    public final String LIZ;
    public final C20453414tt LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20309514Sc) {
            return CheckNpe.checkEqual(((C20309514Sc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PendantInfoTask:%s,%s", LIZ());
    }

    public C20309514Sc(String roomId, C20453414tt countDownTimer) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(countDownTimer, "countDownTimer");
        this.LIZ = roomId;
        this.LIZIZ = countDownTimer;
    }
}
