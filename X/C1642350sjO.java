package X;

import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sjO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642350sjO {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(IGiftPage iGiftPage) {
        if (!((Boolean) C1646450sq0.LJJIJL.getValue(null, C1646450sq0.LIZ[35])).booleanValue() || iGiftPage == null) {
            return;
        }
        HashSet hashSet = (HashSet) C1649330sue.LJJZZIII.getValue(null, C1649330sue.LIZ[73]);
        for (IGift iGift : iGiftPage.getGifts()) {
            Intrinsics.checkNotNullExpressionValue(iGift, "next(...)");
            IGift iGift2 = iGift;
            if (iGift2.isDisplayedOnPanel() && !(!((AssetsService) C1486800ogV.LIZ(AssetsService.class)).V9(iGift2.getPrimaryEffectId()))) {
                hashSet.add(String.valueOf(iGift2.getId()));
            }
        }
        Intrinsics.checkNotNullParameter(hashSet, "<set-?>");
        C1649330sue.LJJZZIII.setValue(null, C1649330sue.LIZ[73], hashSet);
    }
}
