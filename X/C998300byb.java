package X;

import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfScreenFmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.opt.FeedRenderTriggerReason;
import com.bytedance.locallife.aweme.groupon.bizmodule.opt.NearbyUndertakePerfOptManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.locallife.aweme.groupon.struct.RSState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletVideoPlayState;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0byb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C998300byb implements InterfaceC1917900ztp {
    public static final C998300byb a = new C998300byb();
    public static NearbyPageType b = NearbyPageType.TAB_GROUP_BUY;

    @Override // X.InterfaceC1917900ztp
    public final void I6() {
        boolean z;
        C972830bJW<NearbyHalfScreenFmpManager> c972830bJW = NearbyHalfScreenFmpManager.LJIIJ;
        NearbyHalfScreenFmpManager nearbyHalfScreenFmpManagerLIZ = C983220baH.LIZ(b);
        if (nearbyHalfScreenFmpManagerLIZ != null) {
            nearbyHalfScreenFmpManagerLIZ.LIZIZ(0, System.currentTimeMillis());
        }
        NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(b);
        C1022420cbV c1022420cbV = C1022420cbV.LIZ;
        RSState rSState = RSState.SUBPAGE_JUMP_TASK_START;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subPage_");
        boolean z2 = false;
        if (nearbyOpenSubPageHandlerLJIIJ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1022420cbV.LIZ.LIZ(rSState, StringBuilderCache.release(sb), MapsKt__MapsKt.emptyMap());
        if (nearbyOpenSubPageHandlerLJIIJ != null) {
            RSState rSState2 = RSState.SUBPAGE_JUMP_TASK;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("jumpTask_");
            if (nearbyOpenSubPageHandlerLJIIJ.LJI != null) {
                z2 = true;
            }
            sb2.append(z2);
            C1022420cbV.LIZ.LIZ(rSState2, StringBuilderCache.release(sb2), MapsKt__MapsKt.emptyMap());
            Function0<Unit> function0 = nearbyOpenSubPageHandlerLJIIJ.LJI;
            if (function0 != null) {
                function0.invoke();
            }
            nearbyOpenSubPageHandlerLJIIJ.LJI = null;
        }
        NearbyUndertakePerfOptManager nearbyUndertakePerfOptManagerLIZ = NearbyUndertakePerfOptManager.Companion.LIZ(b);
        if (nearbyUndertakePerfOptManagerLIZ != null && nearbyUndertakePerfOptManagerLIZ.LIZIZ) {
            nearbyUndertakePerfOptManagerLIZ.LJ = true;
            nearbyUndertakePerfOptManagerLIZ.LJII(FeedRenderTriggerReason.HALFPAGE_RENDER_FINISH);
        }
    }

    @Override // X.InterfaceC1917900ztp
    public final void Ff0(NearbyHalfType halfType) {
        Intrinsics.checkNotNullParameter(halfType, "halfType");
        C972830bJW<NearbyHalfScreenFmpManager> c972830bJW = NearbyHalfScreenFmpManager.LJIIJ;
        NearbyHalfScreenFmpManager nearbyHalfScreenFmpManagerLIZ = C983220baH.LIZ(b);
        if (nearbyHalfScreenFmpManagerLIZ != null) {
            nearbyHalfScreenFmpManagerLIZ.LJFF(halfType);
        }
    }

    @Override // X.InterfaceC1917900ztp
    public final void j51(NearbyHalfType halfType) {
        Intrinsics.checkNotNullParameter(halfType, "halfType");
        C972830bJW<NearbyHalfScreenFmpManager> c972830bJW = NearbyHalfScreenFmpManager.LJIIJ;
        NearbyHalfScreenFmpManager nearbyHalfScreenFmpManagerLIZ = C983220baH.LIZ(b);
        if (nearbyHalfScreenFmpManagerLIZ != null) {
            NearbyHalfScreenFmpManager.LJ(nearbyHalfScreenFmpManagerLIZ, halfType);
        }
        NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(b);
        if (nearbyOpenSubPageHandlerLJIIJ != null && nearbyOpenSubPageHandlerLJIIJ.LJFF()) {
            NearbyPageType nearbyPageType = b;
            Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
            if (!C980830bWQ.LIZJ(nearbyPageType)) {
                C1009660cGv.LIZ(new C0UTJ(BulletVideoPlayState.RESUME, new C1690660tzJ(0, 3, 0)));
            }
        }
    }
}
