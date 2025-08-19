package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WKs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C825750WKs {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public String LIZLLL;
    public String LJ;
    public final String LJFF;
    public final int LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C825750WKs) {
            return CheckNpe.checkEqual(((C825750WKs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CaptchaParams:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C825750WKs(String language, int i, String appName, String iid, String did, String channel) {
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(iid, "iid");
        Intrinsics.checkNotNullParameter(did, "did");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.LIZ = language;
        this.LIZIZ = i;
        this.LIZJ = appName;
        this.LIZLLL = iid;
        this.LJ = did;
        this.LJFF = channel;
        this.LJI = 3058;
    }
}
