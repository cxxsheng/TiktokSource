package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.listen.player.PlaySpeedMode;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y1J, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y1J {
    public final Aweme LIZ;
    public final PlaySpeedMode LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0Y1J) {
            return CheckNpe.checkEqual(((C0Y1J) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ListenAwemeSpeedPresenter$SpeedModeScene:%s,%s,%s", LIZ());
    }

    public C0Y1J(Aweme aweme, PlaySpeedMode speedMode, long j) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(speedMode, "speedMode");
        this.LIZ = aweme;
        this.LIZIZ = speedMode;
        this.LIZJ = j;
    }
}
