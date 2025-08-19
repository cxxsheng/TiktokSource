package X;

import com.ss.android.ugc.aweme.basic.experiment.setting.NearbyDynamicLoadReplaceTimeSetting;
import com.ss.android.ugc.aweme.container.full.NearbyFullScreenFragmentPanel;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c0F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999320c0F {
    public static final /* synthetic */ int LIZLLL = 0;
    public final NearbyFullScreenFragmentPanel LIZ;
    public long LIZIZ;
    public final int LIZJ;

    public C999320c0F(NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel) {
        Intrinsics.checkNotNullParameter(nearbyFullScreenFragmentPanel, "nearbyFullScreenFragmentPanel");
        this.LIZ = nearbyFullScreenFragmentPanel;
        Lazy lazy = NearbyDynamicLoadReplaceTimeSetting.LIZ;
        this.LIZJ = ((Number) NearbyDynamicLoadReplaceTimeSetting.LIZ.getValue()).intValue() * 1000;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(long r4) {
        /*
            r3 = this;
            boolean r0 = X.C149100as.LIZ
            if (r0 == 0) goto L89
            int r0 = r3.LIZJ
            long r1 = (long) r0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L89
            com.ss.android.ugc.aweme.container.full.NearbyFullScreenFragmentPanel r2 = r3.LIZ
            r2.getClass()
            X.0bi4 r0 = r2.LLZ()
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r0.getPageType()
            boolean r0 = X.C989900bl3.LJIILJJIL(r0)
            if (r0 != 0) goto L89
            com.bytedance.keva.Keva r0 = X.C1003980c7l.LIZ
            X.0bi4 r0 = r2.LLZ()
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r0.getPageType()
            boolean r0 = X.C1003980c7l.LJIIL(r0)
            if (r0 != 0) goto L89
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isLoading: "
            r1.append(r0)
            X.0c89 r0 = r2.s4
            if (r0 == 0) goto L87
            boolean r0 = r0.isLoading()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L43:
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.0c89 r0 = r2.s4
            if (r0 == 0) goto L89
            boolean r0 = r0.isLoading()
            if (r0 != 0) goto L89
            androidx.fragment.app.Fragment r0 = r2.getFragment()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment
            if (r0 == 0) goto L89
            androidx.fragment.app.Fragment r1 = r2.getFragment()
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment r1 = (com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment) r1
            int r2 = r1.hW()
        L6a:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r1 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "slot_time"
            r1.appendParam(r0, r4)
            java.lang.String r0 = "delete_num"
            r1.appendParam(r0, r2)
            java.util.Map r1 = r1.builder()
            java.lang.String r0 = "builder(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "nearby_back_time_slot"
            X.C1002310c54.LIZJ(r0, r1)
            return
        L87:
            r0 = 0
            goto L43
        L89:
            r2 = -1
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C999320c0F.LIZ(long):void");
    }
}
