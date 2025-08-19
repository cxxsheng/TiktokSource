package X;

import com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams;
import com.bytedance.android.ec.model.live.model.IBTMInfo;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OEz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C620420OEz {
    public final ILiveRoomInfo LIZ;
    public final IBTMInfo LIZIZ;
    public final String LIZJ;
    public final IECLiveReplayParams LIZLLL;
    public final C620530OFk LJ;

    public C620420OEz(C620390OEw roomInfo, C620400OEx btmInfo, String ecomSceneId, C0OFV replayParams, C620530OFk c620530OFk) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
        Intrinsics.checkNotNullParameter(ecomSceneId, "ecomSceneId");
        Intrinsics.checkNotNullParameter(replayParams, "replayParams");
        this.LIZ = roomInfo;
        this.LIZIZ = btmInfo;
        this.LIZJ = ecomSceneId;
        this.LIZLLL = replayParams;
        this.LJ = c620530OFk;
    }
}
