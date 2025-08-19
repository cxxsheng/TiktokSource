package X;

import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c99, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004840c99 implements InterfaceC1005020c9R {
    public final NearbyTabDotInfo LIZ;
    public final NearbyGeneralBubbleStruct LIZIZ;
    public final AbstractC1004940c9J LIZJ;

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

    public C1004840c99(NearbyTabDotInfo dotInfo, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, AbstractC1004940c9J badgeCallFrom) {
        Intrinsics.checkNotNullParameter(dotInfo, "dotInfo");
        Intrinsics.checkNotNullParameter(badgeCallFrom, "badgeCallFrom");
        this.LIZ = dotInfo;
        this.LIZIZ = nearbyGeneralBubbleStruct;
        this.LIZJ = badgeCallFrom;
    }

    @Override // X.InterfaceC1005020c9R
    public final void LIZIZ(C1021060cZJ entity, NearbyGeneralBubbleStruct dslStruct, AbstractC1007290cD6 reason) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(dslStruct, "dslStruct");
        Intrinsics.checkNotNullParameter(reason, "reason");
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = this.LIZIZ;
        if (nearbyGeneralBubbleStruct == null) {
            return;
        }
        C1004650c8q.LJII(nearbyGeneralBubbleStruct, entity.LJI instanceof C1013910cNm, reason);
    }

    @Override // X.InterfaceC1005020c9R
    public final void LIZLLL(C1021060cZJ entity, NearbyGeneralBubbleStruct dslStruct, AbstractC1005910cAs result) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(dslStruct, "dslStruct");
        Intrinsics.checkNotNullParameter(result, "result");
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = this.LIZIZ;
        if (nearbyGeneralBubbleStruct == null) {
            return;
        }
        C1004650c8q.LJIIIIZZ(this.LIZ, this.LIZJ.LIZ, nearbyGeneralBubbleStruct, false, result);
        Object obj = C983070ba2.LIZ;
        C983070ba2.LIZ(nearbyGeneralBubbleStruct.getFreqKeyArray());
        NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
        PopViewManager.LIZ.getClass();
        NearbyGeneralBubbleManager.LJJI(PopViewManager.LIZJ(), nearbyGeneralBubbleStruct, nearbyGeneralBubbleStruct.getExposeUploadType());
    }
}
