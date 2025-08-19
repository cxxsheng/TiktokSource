package X;

import com.bytedance.android.live.room.api.messagewindow.state.CardAction;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oIM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471830oIM {
    public final CardAction LIZ;
    public final C1626160sJH LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1471830oIM) {
            return CheckNpe.checkEqual(((C1471830oIM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommonCardEvent:%s,%s", LIZ());
    }

    public C1471830oIM(CardAction action, C1626160sJH commonCard) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(commonCard, "commonCard");
        this.LIZ = action;
        this.LIZIZ = commonCard;
    }
}
