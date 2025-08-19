package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longvideoplus.ad.common.AdHintType;
import com.ss.android.ugc.aweme.longvideoplus.ad.common.PlayerIntegratedState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1456, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1456 {
    public Aweme LIZ;
    public PlayerIntegratedState LIZIZ = null;
    public AdHintType LIZJ = null;
    public C202489144u LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1456)) {
            return false;
        }
        AnonymousClass1456 anonymousClass1456 = (AnonymousClass1456) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1456.LIZ) && this.LIZIZ == anonymousClass1456.LIZIZ && this.LIZJ == anonymousClass1456.LIZJ && Intrinsics.areEqual(this.LIZLLL, anonymousClass1456.LIZLLL);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        PlayerIntegratedState playerIntegratedState = this.LIZIZ;
        int iHashCode2 = (iHashCode + (playerIntegratedState == null ? 0 : playerIntegratedState.hashCode())) * 31;
        AdHintType adHintType = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (adHintType == null ? 0 : adHintType.hashCode())) * 31;
        C202489144u c202489144u = this.LIZLLL;
        return iHashCode3 + (c202489144u != null ? c202489144u.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MidAdMeta(aweme=");
        sb.append(this.LIZ);
        sb.append(", playerIntegratedState=");
        sb.append(this.LIZIZ);
        sb.append(", hintType=");
        sb.append(this.LIZJ);
        sb.append(", loadStepMonitor=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass1456(Aweme aweme, C202489144u c202489144u) {
        this.LIZ = aweme;
        this.LIZLLL = c202489144u;
    }
}
