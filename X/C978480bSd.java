package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bSd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978480bSd {
    public long LIZ = -1;

    public final void LIZ(C981220bX3 params, NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        if (C01N4.LIZ() > 0) {
            long j = this.LIZ;
            if (C01N4.LIZ() > 0) {
                long jLIZ = C01N4.LIZ();
                if (jLIZ <= 0 || (System.currentTimeMillis() - j) / 1000 < jLIZ || this.LIZ <= 0 || C989900bl3.LJIILJJIL(nearbyPageType)) {
                    return;
                }
                this.LIZ = -1L;
                C1002310c54.LIZJ("homepage_life_reshow_auto_refresh", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("resume_type", params.LIZ.name()), TuplesKt.to("page_type", nearbyPageType.getEnterFrom()), TuplesKt.to("time_out", String.valueOf(C01N4.LIZ()))));
                C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.REFRESH_FULL_AND_DUAL, null, null, null, null, false, null, 0, 508), nearbyPageType);
            }
        }
    }
}
