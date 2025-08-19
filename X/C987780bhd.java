package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bhd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C987780bhd {
    public final C994360bsF LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C987780bhd) {
            return CheckNpe.checkEqual(((C987780bhd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CacheDiamondInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C987780bhd(C994360bsF renderParam, int i, int i2, int i3, String anchorViewId, String groupID) {
        Intrinsics.checkNotNullParameter(renderParam, "renderParam");
        Intrinsics.checkNotNullParameter(anchorViewId, "anchorViewId");
        Intrinsics.checkNotNullParameter(groupID, "groupID");
        this.LIZ = renderParam;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = anchorViewId;
        this.LJFF = groupID;
    }
}
