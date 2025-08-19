package X;

import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0brO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993830brO {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(NearbyPageType pageType) {
        NearbyBubbleStruct nearbyBubbleStructLIZ;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Keva keva = C1003980c7l.LIZ;
        NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
        if (C1003980c7l.LJIIJJI(NearbyGeneralBubbleManager.LJIIJJI(pageType), pageType)) {
            int iLJIIJJI = NearbyGeneralBubbleManager.LJIIJJI(pageType);
            C1003870c7a c1003870c7aLJI = C1003980c7l.LJI(pageType);
            String bubbleId = null;
            if (c1003870c7aLJI != null && (nearbyBubbleStructLIZ = c1003870c7aLJI.LIZ(iLJIIJJI)) != null) {
                NewNearbyUndertakeManager.Companion.getClass();
                NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(pageType);
                if (newNearbyUndertakeManagerLIZ != null) {
                    newNearbyUndertakeManagerLIZ.inState();
                }
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = nearbyBubbleStructLIZ.nearbyGeneralBubbleStruct;
                if (nearbyGeneralBubbleStruct != null) {
                    bubbleId = nearbyGeneralBubbleStruct.getBubbleId();
                }
                NearbyGeneralBubbleManager.LIZIZ(bubbleId);
            }
        }
    }
}
