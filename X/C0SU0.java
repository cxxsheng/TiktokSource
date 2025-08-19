package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ttm.player.MediaPlayer;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SU0, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SU0 {
    public final C724570SNo LIZ;
    public final C0SOU LIZIZ;
    public final C726410SUq LIZJ;
    public final C01H0 LIZLLL;
    public final C349001Gz LJ;

    public C0SU0() {
        this(null, null, null, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SU0) {
            return CheckNpe.checkEqual(((C0SU0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BottomUIConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C0SU0(C724570SNo c724570SNo, C0SOU optPanelViewConfig, C726410SUq resourceListViewConfig, int i) {
        C01H0 filterPanelViewConfig;
        C724570SNo funcBarViewConfig = c724570SNo;
        funcBarViewConfig = (i & 1) != 0 ? new C724570SNo(0, 0, 0, 0, 4095) : funcBarViewConfig;
        optPanelViewConfig = (i & 2) != 0 ? new C0SOU(0) : optPanelViewConfig;
        resourceListViewConfig = (i & 4) != 0 ? new C726410SUq(null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME) : resourceListViewConfig;
        if ((i & 8) != 0) {
            filterPanelViewConfig = new C01H0(0);
        } else {
            filterPanelViewConfig = null;
        }
        C349001Gz adjustPanelViewConfig = (i & 16) != 0 ? new C349001Gz(0) : null;
        Intrinsics.checkNotNullParameter(funcBarViewConfig, "funcBarViewConfig");
        Intrinsics.checkNotNullParameter(optPanelViewConfig, "optPanelViewConfig");
        Intrinsics.checkNotNullParameter(resourceListViewConfig, "resourceListViewConfig");
        Intrinsics.checkNotNullParameter(filterPanelViewConfig, "filterPanelViewConfig");
        Intrinsics.checkNotNullParameter(adjustPanelViewConfig, "adjustPanelViewConfig");
        this.LIZ = funcBarViewConfig;
        this.LIZIZ = optPanelViewConfig;
        this.LIZJ = resourceListViewConfig;
        this.LIZLLL = filterPanelViewConfig;
        this.LJ = adjustPanelViewConfig;
    }
}
