package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CHH, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CHH {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{appId:");
        sb.append(this.LIZ);
        sb.append(", gameId:");
        sb.append(this.LIZIZ);
        sb.append(", gameName: ");
        sb.append(this.LIZJ);
        sb.append(", audienceEnable:");
        sb.append(this.LIZLLL);
        sb.append(" scoreEnable:");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0CHH(long j, String appId, String gameName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        this.LIZ = appId;
        this.LIZIZ = j;
        this.LIZJ = gameName;
        this.LIZLLL = z;
        this.LJ = z2;
    }
}
