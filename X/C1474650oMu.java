package X;

import android.content.Context;
import com.bytedance.android.live.broadcastgame.opengame.runtime.LaunchMode;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oMu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1474650oMu {
    public final String LIZ;
    public final long LIZIZ;
    public final Context LIZJ;
    public final LaunchMode LIZLLL;
    public final long LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, Long.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1474650oMu) {
            return CheckNpe.checkEqual(((C1474650oMu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenApiParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1474650oMu(String appId, long j, Context context, LaunchMode launchMode, long j2, String appName) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(launchMode, "launchMode");
        Intrinsics.checkNotNullParameter(appName, "appName");
        this.LIZ = appId;
        this.LIZIZ = j;
        this.LIZJ = context;
        this.LIZLLL = launchMode;
        this.LJ = j2;
        this.LJFF = appName;
    }
}
