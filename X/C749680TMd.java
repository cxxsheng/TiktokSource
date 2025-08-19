package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.familiar.sticker.RecommendStickerCardServiceImpl;
import com.ss.android.ugc.aweme.sticker.IRecommendStickerCardService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TMd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749680TMd implements IRecommendStickerCardService {
    public static final C749680TMd LIZIZ = new C749680TMd();
    public final /* synthetic */ IRecommendStickerCardService LIZ;

    @Override // com.ss.android.ugc.aweme.sticker.IRecommendStickerCardService
    public final void LIZ(String publishId, String couponId) {
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        Intrinsics.checkNotNullParameter(couponId, "couponId");
        this.LIZ.LIZ(publishId, couponId);
    }

    @Override // com.ss.android.ugc.aweme.sticker.IRecommendStickerCardService
    public final void LIZIZ() {
        this.LIZ.LIZIZ();
    }

    public C749680TMd() {
        IRecommendStickerCardService recommendStickerCardServiceImpl;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRecommendStickerCardService.class, false);
        if (serviceFromMap != null) {
            recommendStickerCardServiceImpl = (IRecommendStickerCardService) serviceFromMap;
        } else {
            recommendStickerCardServiceImpl = new RecommendStickerCardServiceImpl();
        }
        this.LIZ = recommendStickerCardServiceImpl;
    }
}
