package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.p010new;

import X.AbstractC1649950sve;
import X.AbstractC1650660swn;
import X.C1643830slm;
import X.C1643980sm1;
import X.C21223317um;
import X.InterfaceC1650000svj;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPreloadSettingsKt;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftExtraPreloader extends AbstractC1650660swn {
    public final GiftExtraRepo LIZ;
    public final InterfaceC1650000svj LIZIZ;
    public Long LIZJ;
    public final boolean LIZLLL;
    public IGift LJ;

    @Override // X.InterfaceC1650740swv
    public final GiftPreloadResType resourceType() {
        return GiftPreloadResType.GIFT_EXTRA;
    }

    @Override // X.InterfaceC1650740swv
    public final void LIZ(AbstractC1649950sve trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        IGift iGift = this.LJ;
        if (iGift == null) {
            return;
        }
        if ((iGift.getReqExtraType() & 2) != 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("intercept preload ");
            sb.append(iGift.getId());
            sb.append(" since reqExtraType=");
            sb.append(iGift.getReqExtraType());
            C21223317um.LIZJ(4, "ttlive_gift_extra_preload", StringBuilderCache.release(sb), null);
            return;
        }
        this.LIZJ = Long.valueOf(iGift.getId());
        this.LIZ.LJJ(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(iGift.getId())), "touchDownPreload", this.LIZIZ.LIZ(), new ALambdaS863S0100000_32(this, 153));
    }

    @Override // X.InterfaceC1650740swv
    public final boolean LIZIZ(AbstractC1649950sve trigger) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        if (trigger instanceof C1643830slm) {
            Iterator<T> it = ((C1643830slm) trigger).LIZ.iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (((IGiftPage) next).getPageType() == 1) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IGiftPage iGiftPage = (IGiftPage) next;
            if (iGiftPage != null) {
                Iterator<T> it2 = iGiftPage.getGifts().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (((IGift) next2).isDisplayedOnPanel()) {
                        obj = next2;
                        break;
                    }
                }
                this.LJ = (IGift) obj;
            }
        }
        if (!(trigger instanceof C1643980sm1) || this.LIZJ != null || !this.LIZ.h.isEmpty() || !this.LIZLLL) {
            return false;
        }
        return true;
    }

    public GiftExtraPreloader(GiftExtraRepo giftExtraRepo, InterfaceC1650000svj preloadContext) {
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(preloadContext, "preloadContext");
        this.LIZ = giftExtraRepo;
        this.LIZIZ = preloadContext;
        this.LIZLLL = GiftPreloadSettingsKt.LIZ().LJI();
    }
}
