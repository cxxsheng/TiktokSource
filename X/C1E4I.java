package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E4I, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E4I {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public String LJFF;
    public String LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1E4I) {
            return CheckNpe.checkEqual(((C1E4I) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AsrInitSettings:%s,%s,%s,%s,%s", LIZ());
    }

    public C1E4I(String domain, String path, String appId, String appToken, String resourceId) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appToken, "appToken");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        this.LIZ = domain;
        this.LIZIZ = path;
        this.LIZJ = appId;
        this.LIZLLL = appToken;
        this.LJ = resourceId;
    }
}
