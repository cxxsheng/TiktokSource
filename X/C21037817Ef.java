package X;

import android.view.View;
import com.bytedance.android.live.link.player.MultiPlayerScene;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21037817Ef {
    public final MultiPlayerScene LIZ;
    public final View LIZIZ;
    public final C21037717Ee LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21037817Ef) {
            return CheckNpe.checkEqual(((C21037817Ef) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiMonitorParam:%s,%s,%s", LIZ());
    }

    public C21037817Ef(MultiPlayerScene playerScene, View playerView, C21037717Ee seiLayouts) {
        Intrinsics.checkNotNullParameter(playerScene, "playerScene");
        Intrinsics.checkNotNullParameter(playerView, "playerView");
        Intrinsics.checkNotNullParameter(seiLayouts, "seiLayouts");
        this.LIZ = playerScene;
        this.LIZIZ = playerView;
        this.LIZJ = seiLayouts;
    }
}
