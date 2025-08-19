package X;

import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0svu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650110svu {
    @JvmStatic
    public static final GiftExtraInfo LIZ(Long l) {
        Object objLJFF;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftExtraRepo.class);
        } else {
            objLJFF = null;
        }
        GiftExtraRepo giftExtraRepo = (GiftExtraRepo) objLJFF;
        if (giftExtraRepo == null || l == null) {
            return null;
        }
        return giftExtraRepo.LJIIJ(l.longValue());
    }

    @JvmStatic
    public static final IGift LIZIZ(Long l) {
        GiftExtraInfo giftExtraInfoLIZ;
        long relatedGiftId;
        SubscribeGiftPackInfo subscribeGiftPackInfo;
        GiftExtraInfo giftExtraInfoLIZ2 = LIZ(l);
        boolean z = false;
        if (giftExtraInfoLIZ2 != null && giftExtraInfoLIZ2.getSubscribeGiftPackInfo() != null && (subscribeGiftPackInfo = giftExtraInfoLIZ2.getSubscribeGiftPackInfo()) != null && subscribeGiftPackInfo.getLeftScores() > 0) {
            z = true;
        }
        if (!z || (giftExtraInfoLIZ = LIZ(l)) == null || giftExtraInfoLIZ.getSubscribeGiftPackInfo() == null) {
            return null;
        }
        SubscribeGiftPackInfo subscribeGiftPackInfo2 = giftExtraInfoLIZ.getSubscribeGiftPackInfo();
        if (subscribeGiftPackInfo2 != null) {
            relatedGiftId = subscribeGiftPackInfo2.getRelatedGiftId();
        } else {
            relatedGiftId = 0;
        }
        return GiftManagerKt.LJIIIIZZ(relatedGiftId, null);
    }
}
