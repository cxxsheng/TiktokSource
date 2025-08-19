package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0op4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1492110op4 {
    public final String LIZ;
    public final String LIZIZ;
    public final Number LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1492110op4) {
            return CheckNpe.checkEqual(((C1492110op4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenIMFeedTogetherLiveEvent:%s,%s,%s", LIZ());
    }

    public C1492110op4(Number awemeType, String roomID, String cid) {
        Intrinsics.checkNotNullParameter(roomID, "roomID");
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(awemeType, "awemeType");
        this.LIZ = roomID;
        this.LIZIZ = cid;
        this.LIZJ = awemeType;
    }
}
