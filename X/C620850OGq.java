package X;

import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0OGq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C620850OGq {
    public final ILiveRoomInfo LIZ;
    public final JSONObject LIZIZ;
    public final int LIZJ;
    public final Function0<Integer> LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C620850OGq) {
            return CheckNpe.checkEqual(((C620850OGq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECScrollProductCardRequestParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C620850OGq(ILiveRoomInfo roomInfo, JSONObject entranceInfo, int i, Function0<Integer> getTotalCount, String replayId) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
        Intrinsics.checkNotNullParameter(getTotalCount, "getTotalCount");
        Intrinsics.checkNotNullParameter(replayId, "replayId");
        this.LIZ = roomInfo;
        this.LIZIZ = entranceInfo;
        this.LIZJ = i;
        this.LIZLLL = getTotalCount;
        this.LJ = replayId;
    }
}
