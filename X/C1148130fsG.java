package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fsG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1148130fsG {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public String LJ;
    public Long LJFF;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1148130fsG) {
            return CheckNpe.checkEqual(((C1148130fsG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoadResult:%s,%s,%s,%s", LIZ());
    }

    public C1148130fsG(int i, int i2, String channel, String filePath) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = channel;
        this.LIZLLL = filePath;
    }
}
