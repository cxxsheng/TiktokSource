package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lU6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1363790lU6 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1363790lU6) {
            return CheckNpe.checkEqual(((C1363790lU6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GeckoLottieLoader$LoadConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C1363790lU6(String jsonFile, String cdnPrefix, String assetRootDirName, int i) {
        boolean z;
        cdnPrefix = (i & 4) != 0 ? "" : cdnPrefix;
        assetRootDirName = (i & 8) != 0 ? "" : assetRootDirName;
        if ((i & 16) != 0) {
            z = true;
        } else {
            z = false;
        }
        Intrinsics.checkNotNullParameter(jsonFile, "jsonFile");
        Intrinsics.checkNotNullParameter(cdnPrefix, "cdnPrefix");
        Intrinsics.checkNotNullParameter(assetRootDirName, "assetRootDirName");
        this.LIZ = "social_innovation_resource";
        this.LIZIZ = jsonFile;
        this.LIZJ = cdnPrefix;
        this.LIZLLL = assetRootDirName;
        this.LJ = z;
    }
}
