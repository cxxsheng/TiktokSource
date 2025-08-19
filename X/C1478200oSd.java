package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oSd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1478200oSd {
    public final boolean LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ, Long.valueOf(this.LIZLLL), this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1478200oSd) {
            return CheckNpe.checkEqual(((C1478200oSd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScreenDetectorParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1478200oSd(String anchorId, String appId, long j, long j2, boolean z, String gameName) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = anchorId;
        this.LIZLLL = j2;
        this.LJ = appId;
        this.LJFF = gameName;
    }
}
