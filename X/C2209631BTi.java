package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.IMallBubbleService;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.service.MallBubbleServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BTi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209631BTi implements IMallBubbleService {
    public static final C2209631BTi LIZIZ = new C2209631BTi();
    public final /* synthetic */ IMallBubbleService LIZ;

    @Override // com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.IMallBubbleService
    public final void LIZ() {
        this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.IMallBubbleService
    public final void LIZIZ(long j, String str) {
        this.LIZ.LIZIZ(j, str);
    }

    @Override // com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.IMallBubbleService
    public final void LIZJ(int i, String toastText, String productId) {
        Intrinsics.checkNotNullParameter(toastText, "toastText");
        Intrinsics.checkNotNullParameter(productId, "productId");
        this.LIZ.LIZJ(i, toastText, productId);
    }

    @Override // com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.IMallBubbleService
    public final void LIZLLL(int i, String toastText, String productId) {
        Intrinsics.checkNotNullParameter(toastText, "toastText");
        Intrinsics.checkNotNullParameter(productId, "productId");
        this.LIZ.LIZLLL(i, toastText, productId);
    }

    @Override // com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.IMallBubbleService
    public final void LJ(long j, String messageData) {
        Intrinsics.checkNotNullParameter(messageData, "messageData");
        this.LIZ.LJ(j, messageData);
    }

    public C2209631BTi() {
        IMallBubbleService iMallBubbleServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMallBubbleService.class, false);
        if (serviceFromMap != null) {
            iMallBubbleServiceLJFF = (IMallBubbleService) serviceFromMap;
        } else {
            iMallBubbleServiceLJFF = MallBubbleServiceImpl.LJFF();
        }
        this.LIZ = iMallBubbleServiceLJFF;
    }
}
