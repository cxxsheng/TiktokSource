package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBubbleStructBaseTask;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyDotCacheManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c94, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004790c94 implements InterfaceC1005020c9R {
    public final NearbyTabDotInfo LIZ;
    public final NearbyGeneralBubbleStruct LIZIZ;
    public final NearbyBubbleStructBaseTask LIZJ;

    @Override // X.InterfaceC1005020c9R
    public final void LIZ(C1021060cZJ entity, NearbyGeneralBubbleStruct dslStruct) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(dslStruct, "dslStruct");
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = this.LIZIZ;
        if (nearbyGeneralBubbleStruct == null) {
            return;
        }
        C1004650c8q.LJI(nearbyGeneralBubbleStruct);
    }

    @Override // X.InterfaceC1005020c9R
    public final void LIZJ(C1021060cZJ entity, NearbyGeneralBubbleStruct dslStruct, int i) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(dslStruct, "dslStruct");
        C1004650c8q.LJFF(this.LIZ);
    }

    @Override // X.InterfaceC1005020c9R
    public final void LIZIZ(C1021060cZJ entity, NearbyGeneralBubbleStruct dslStruct, AbstractC1007290cD6 reason) {
        C1005950cAw c1005950cAw;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(dslStruct, "dslStruct");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if ((reason instanceof C1005950cAw) && (c1005950cAw = (C1005950cAw) reason) != null && (numValueOf = Integer.valueOf(c1005950cAw.LIZIZ)) != null) {
            if (numValueOf.intValue() == 3) {
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = NearbyDotCacheManager.LIZ;
                NearbyDotCacheManager.LIZJ(this.LIZ.getNearbyGeneralBubble());
            }
            if (numValueOf.intValue() == 2 || numValueOf.intValue() == 3) {
                this.LIZJ.LJIIJJI("reason_dot_not_show_for_frame", false);
            }
        }
    }

    @Override // X.InterfaceC1005020c9R
    public final void LIZLLL(C1021060cZJ entity, NearbyGeneralBubbleStruct dslStruct, AbstractC1005910cAs result) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(dslStruct, "dslStruct");
        Intrinsics.checkNotNullParameter(result, "result");
        C1004650c8q.LIZ(this.LIZ);
        if ((result instanceof C1005900cAr) && ((C1005900cAr) result).LIZ == 1) {
            this.LIZ.setDotType(0);
        }
        NearbyBubbleStructBaseTask nearbyBubbleStructBaseTask = this.LIZJ;
        nearbyBubbleStructBaseTask.LJIIZILJ();
        NearbyBubbleStruct nearbyBubbleStruct = nearbyBubbleStructBaseTask.d;
        if (nearbyBubbleStruct != null) {
            nearbyBubbleStruct.nearbyDotInfo = this.LIZ;
        }
        C972480bIx c972480bIx = NewNearbyUndertakeManager.Companion;
        NearbyPageType nearbyPageTypeLJIIIZ = nearbyBubbleStructBaseTask.LJIIIZ();
        c972480bIx.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageTypeLJIIIZ);
        if (newNearbyUndertakeManagerLIZ != null) {
            newNearbyUndertakeManagerLIZ.setUndertakeParams(nearbyBubbleStructBaseTask.d);
        }
        nearbyBubbleStructBaseTask.LJIILIIL();
        nearbyBubbleStructBaseTask.LJIIJJI(null, true);
    }

    public C1004790c94(NearbyTabDotInfo dotInfo, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, NearbyBubbleStructBaseTask bubbleTask, AbstractC1004940c9J badgeCallFrom) {
        Intrinsics.checkNotNullParameter(dotInfo, "dotInfo");
        Intrinsics.checkNotNullParameter(bubbleTask, "bubbleTask");
        Intrinsics.checkNotNullParameter(badgeCallFrom, "badgeCallFrom");
        this.LIZ = dotInfo;
        this.LIZIZ = nearbyGeneralBubbleStruct;
        this.LIZJ = bubbleTask;
    }
}
