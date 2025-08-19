package X;

import com.bytedance.android.live.broadcastgame.api.model.ReloadPanelType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o4O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463170o4O {
    public final String LIZ;
    public final ReloadPanelType LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1463170o4O)) {
            return false;
        }
        C1463170o4O c1463170o4O = (C1463170o4O) obj;
        return Intrinsics.areEqual(this.LIZ, c1463170o4O.LIZ) && this.LIZIZ == c1463170o4O.LIZIZ && this.LIZJ == c1463170o4O.LIZJ && this.LIZLLL == c1463170o4O.LIZLLL;
    }

    public final int hashCode() {
        return (((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id:");
        sb.append(this.LIZ);
        sb.append(" reload:");
        sb.append(this.LIZIZ);
        sb.append(" addRecentUsed:");
        sb.append(this.LIZJ);
        sb.append(" runningState:");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public C1463170o4O(String id, ReloadPanelType reloadPanel, boolean z, boolean z2, int i) {
        reloadPanel = (i & 2) != 0 ? ReloadPanelType.NOT_RELOAD : reloadPanel;
        z = (i & 4) != 0 ? false : z;
        z2 = (i & 8) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(reloadPanel, "reloadPanel");
        this.LIZ = id;
        this.LIZIZ = reloadPanel;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
