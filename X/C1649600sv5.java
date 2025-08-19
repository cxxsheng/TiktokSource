package X;

import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.GiftPreviewInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.scope.ScopeManager;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sv5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649600sv5 {
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZ(C1651860syj iconModel) {
        Long lValueOf;
        int i;
        GiftExtraInfo giftExtraInfoLJIIJ;
        boolean z;
        InterfaceC1162204Zt<C1642320sjL> interfaceC1162204ZtWl1;
        C1642320sjL value;
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        long j = iconModel.LIZIZ;
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        Object objLJFF = null;
        if (giftContextLIZIZ != null && (interfaceC1162204ZtWl1 = giftContextLIZIZ.wl1()) != null && (value = interfaceC1162204ZtWl1.getValue()) != null) {
            lValueOf = Long.valueOf(value.LIZ);
        } else {
            lValueOf = null;
        }
        if ((lValueOf != null && lValueOf.longValue() != 0 && lValueOf.longValue() == j) || iconModel.LJ) {
            return false;
        }
        IGift iGift = iconModel.LIZ;
        if (iGift.getSweepLightCount() == 0 || iGift.isHasSweepLight()) {
            return false;
        }
        if (((HashSet) C1649330sue.LJIILL.getValue(null, C1649330sue.LIZ[14])).contains(String.valueOf(iGift.getId()))) {
            return false;
        }
        IGift iGift2 = iconModel.LIZ;
        if (iGift2 != null) {
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftExtraRepo.class);
            }
            GiftExtraRepo giftExtraRepo = (GiftExtraRepo) objLJFF;
            if (giftExtraRepo != null && (giftExtraInfoLJIIJ = giftExtraRepo.LJIIJ(iGift2.getId())) != null) {
                GiftPreviewInfo giftPreviewInfo = iGift2.getGiftPreviewInfo();
                if (giftPreviewInfo != null && giftPreviewInfo.getLockStatus() == GiftPreviewInfo.UNLOCKED) {
                    z = true;
                } else {
                    z = false;
                }
                if (giftExtraInfoLJIIJ.getSubscribeGiftPackInfo() != null) {
                    SubscribeGiftPackInfo subscribeGiftPackInfo = giftExtraInfoLJIIJ.getSubscribeGiftPackInfo();
                    Intrinsics.checkNotNull(subscribeGiftPackInfo);
                    if (subscribeGiftPackInfo.getRelatedGiftId() != 0 && z) {
                        return false;
                    }
                }
                if (!giftExtraInfoLJIIJ.getGiftBuffInfos().isEmpty() && C1649330sue.LJIIIZ().contains(String.valueOf(iGift2.getId()))) {
                    return false;
                }
            }
        }
        String str = C1649330sue.LJIIJJI().get(String.valueOf(iGift.getId()));
        if (str != null) {
            i = Integer.parseInt(str);
        } else {
            i = 0;
        }
        if (i < iGift.getSweepLightCount()) {
            return true;
        }
        return false;
    }
}
