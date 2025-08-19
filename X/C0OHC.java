package X;

import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams;
import com.bytedance.android.ec.model.event.history.ECEventHistoryMap;
import com.bytedance.android.ec.model.live.model.IBTMInfo;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0OHC, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OHC {
    public final int LIZ;
    public final ILiveRoomInfo LIZIZ;
    public final ECEventHistoryMap LIZJ;
    public final IBTMInfo LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final JSONObject LJI;
    public final String LJII;
    public final IECLiveReplayParams LJIIIIZZ;
    public final ViewModelProvider.Factory LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0OHC) {
            return CheckNpe.checkEqual(((C0OHC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECScrollProductCardAdapterParams:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0OHC(int i, ILiveRoomInfo liveInfo, ECEventHistoryMap eventMap, IBTMInfo btmInfo, String ecomSceneId, String replayId, JSONObject queryEntranceInfo, String enterFrom, IECLiveReplayParams replayParams, ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(liveInfo, "liveInfo");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
        Intrinsics.checkNotNullParameter(ecomSceneId, "ecomSceneId");
        Intrinsics.checkNotNullParameter(replayId, "replayId");
        Intrinsics.checkNotNullParameter(queryEntranceInfo, "queryEntranceInfo");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(replayParams, "replayParams");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.LIZ = i;
        this.LIZIZ = liveInfo;
        this.LIZJ = eventMap;
        this.LIZLLL = btmInfo;
        this.LJ = ecomSceneId;
        this.LJFF = replayId;
        this.LJI = queryEntranceInfo;
        this.LJII = enterFrom;
        this.LJIIIIZZ = replayParams;
        this.LJIIIZ = factory;
    }
}
