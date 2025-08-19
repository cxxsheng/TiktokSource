package X;

import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o0U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1460750o0U {
    public final String LIZ;
    public final String LIZIZ;
    public final InteractID LIZJ;
    public String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1460750o0U) {
            return CheckNpe.checkEqual(((C1460750o0U) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenPlatformAppInfo:%s,%s,%s", LIZ());
    }

    public C1460750o0U(String appId, String appName, InteractID appType) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(appType, "appType");
        this.LIZ = appId;
        this.LIZIZ = appName;
        this.LIZJ = appType;
        this.LIZLLL = "";
    }
}
