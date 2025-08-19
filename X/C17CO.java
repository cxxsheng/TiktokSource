package X;

import android.view.View;
import com.bytedance.android.live.link.player.MultiPlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17CO, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17CO {
    public final MultiPlayerScene LIZ;
    public final View LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17CO) {
            return CheckNpe.checkEqual(((C17CO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RevMultiMonitorParam:%s,%s,%s", LIZ());
    }

    public C17CO(MultiPlayerScene playerScene, AbsLivePlayerView playerView, String seiRaw) {
        Intrinsics.checkNotNullParameter(playerScene, "playerScene");
        Intrinsics.checkNotNullParameter(playerView, "playerView");
        Intrinsics.checkNotNullParameter(seiRaw, "seiRaw");
        this.LIZ = playerScene;
        this.LIZIZ = playerView;
        this.LIZJ = seiRaw;
    }
}
