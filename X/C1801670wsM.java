package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wsM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1801670wsM {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1801670wsM) {
            return CheckNpe.checkEqual(((C1801670wsM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MissionItem:%s,%s,%s", LIZ());
    }

    public C1801670wsM(String missionItemType, String missionItemId, int i) {
        Intrinsics.checkNotNullParameter(missionItemType, "missionItemType");
        Intrinsics.checkNotNullParameter(missionItemId, "missionItemId");
        this.LIZ = missionItemType;
        this.LIZIZ = missionItemId;
        this.LIZJ = i;
    }
}
