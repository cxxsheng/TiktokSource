package X;

import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ArN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196661ArN {
    public final MiniLunaEnterData LIZ;
    public final DiversionEntranceParam LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2196661ArN) {
            return CheckNpe.checkEqual(((C2196661ArN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DiversionDialogMiniLunaData:%s,%s", LIZ());
    }

    public C2196661ArN(MiniLunaEnterData miniLunaEnterData, DiversionEntranceParam diversionEntranceParam) {
        Intrinsics.checkNotNullParameter(miniLunaEnterData, "miniLunaEnterData");
        Intrinsics.checkNotNullParameter(diversionEntranceParam, "diversionEntranceParam");
        this.LIZ = miniLunaEnterData;
        this.LIZIZ = diversionEntranceParam;
    }
}
