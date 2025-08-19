package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o8i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465850o8i {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final long LJII;
    public final boolean LJIIIIZZ;
    public final String LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameInfo(appId='");
        sb.append(this.LIZ);
        sb.append("', gameId=");
        sb.append(this.LIZIZ);
        sb.append(", gameName='");
        sb.append(this.LJ);
        sb.append("', gameIconUrl='");
        sb.append(this.LJFF);
        sb.append("', schema='");
        sb.append(this.LJI);
        sb.append("', connId=");
        sb.append(this.LJII);
        sb.append(", businessType=");
        sb.append(this.LJIIJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1465850o8i(long j, long j2, int i, String appId, int i2, String appVersion, boolean z, int i3, String gameName, String gameIconUrl, String schema, String developer) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(gameIconUrl, "gameIconUrl");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(developer, "developer");
        this.LIZ = appId;
        this.LIZIZ = j;
        this.LIZJ = appVersion;
        this.LIZLLL = i;
        this.LJ = gameName;
        this.LJFF = gameIconUrl;
        this.LJI = schema;
        this.LJII = j2;
        this.LJIIIIZZ = z;
        this.LJIIIZ = developer;
        this.LJIIJ = i2;
        this.LJIIJJI = i3;
    }
}
