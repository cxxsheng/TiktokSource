package X;

import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.11sc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19681111sc extends TrackRegisterStrategy {
    public String LIZ = "0";
    public String LIZIZ = "";

    @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
    public final int getAutoReportStrategy() {
        return 1;
    }

    @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
    public final Map<String, String> getShowExtraAttrs() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_followed", this.LIZ));
    }

    @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
    public final Map<String, String> getClickTempExtraAttrs() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("is_followed", this.LIZ), TuplesKt.to("to_user_id", this.LIZIZ));
    }
}
