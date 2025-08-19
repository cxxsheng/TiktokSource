package X;

import com.ss.android.ugc.aweme.memories.component.playcontrol.ui.PlayStatus;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GLx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335101GLx {
    public final PlayStatus LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MemoriesPlayControlStates:%s", this.LIZ);
    }

    public C2335101GLx(PlayStatus playStatus) {
        Intrinsics.checkNotNullParameter(playStatus, "playStatus");
        this.LIZ = playStatus;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2335101GLx)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2335101GLx) obj).LIZ}, new Object[]{this.LIZ});
    }
}
