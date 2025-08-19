package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bOB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975720bOB {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C975720bOB) {
            return CheckNpe.checkEqual(((C975720bOB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoDoubleFeedRequestParam:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C975720bOB(String awemeId, String penetrateData, int i, int i2, int i3, String labelName) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(penetrateData, "penetrateData");
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        this.LIZ = awemeId;
        this.LIZIZ = penetrateData;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = labelName;
    }
}
