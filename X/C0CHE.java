package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CHE, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CHE {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0CHE) {
            return CheckNpe.checkEqual(((C0CHE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameIconInfo:%s,%s,%s", LIZ());
    }

    public C0CHE(String appId, String gameName, String iconUrl) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        this.LIZ = appId;
        this.LIZIZ = gameName;
        this.LIZJ = iconUrl;
    }
}
