package X;

import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPTrackService;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nzv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1460400nzv {
    public final IGameCPTrackService LIZ;

    public final Map<String, String> LIZ() {
        Map<String, String> gPCommonParams$default;
        IGameCPTrackService iGameCPTrackService = this.LIZ;
        if (iGameCPTrackService == null || (gPCommonParams$default = IGameCPTrackService.CC.getGPCommonParams$default(iGameCPTrackService, null, null, 2, null)) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return gPCommonParams$default;
    }

    public C1460400nzv(IGameCPTrackService iGameCPTrackService) {
        this.LIZ = iGameCPTrackService;
    }

    public final void LIZIZ(Map extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        IGameCPTrackService iGameCPTrackService = this.LIZ;
        if (iGameCPTrackService != null) {
            iGameCPTrackService.sendLog("dygame_result_show", extra);
        }
    }
}
