package com.bytedance.android.livesdk.gift.vs.panel.statemachine;

import X.AbstractC1639400sed;
import X.AbstractC1647960ssR;
import X.C1647950ssQ;
import X.C1648090sse;
import X.C1648610stU;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftListViewModelNew$mSyncGiftListCallback$1 extends AbstractC1639400sed {
    public boolean LIZ = true;
    public final /* synthetic */ GiftListViewModelNew LIZIZ;

    @Override // X.AbstractC1639400sed
    public final void LIZ() {
        C1647950ssQ c1647950ssQ;
        List<IGiftPage> list;
        if (this.LIZ) {
            AbstractC1647960ssR abstractC1647960ssRLIZIZ = this.LIZIZ.l.LIZIZ();
            if ((abstractC1647960ssRLIZIZ instanceof C1648610stU) && (c1647950ssQ = ((C1648610stU) abstractC1647960ssRLIZIZ).LIZ) != null && (list = c1647950ssQ.LIZ) != null) {
                GiftListViewModelNew giftListViewModelNew = this.LIZIZ;
                giftListViewModelNew.LJIIIIZZ(list, new ALambdaS916S0100000_32(giftListViewModelNew, 445), false);
                return;
            }
            return;
        }
        this.LIZIZ.l.transition(C1648090sse.LIZIZ, null);
    }

    public GiftListViewModelNew$mSyncGiftListCallback$1(GiftListViewModelNew giftListViewModelNew) {
        this.LIZIZ = giftListViewModelNew;
    }

    @Override // X.AbstractC1639400sed
    public final void LIZIZ(List<IGiftPage> giftPages) {
        List<IGiftPage> listLIZ;
        Intrinsics.checkNotNullParameter(giftPages, "giftPages");
        if (!this.LIZ && (listLIZ = this.LIZIZ.l.LIZIZ().LIZ()) != null && !listLIZ.isEmpty()) {
            this.LIZIZ.l.transition(C1648090sse.LIZIZ, null);
            return;
        }
        this.LIZIZ.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : giftPages) {
            if (((IGiftPage) obj).getDisplay()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            IGiftPage iGiftPage = (IGiftPage) it.next();
            if (iGiftPage.getPageType() == 1) {
                iGiftPage.getGifts().size();
                List<IGift> gifts = iGiftPage.getGifts();
                if (gifts != null) {
                    for (IGift iGift : gifts) {
                        iGift.isDisplayedOnPanel();
                        if (iGift.isForLinkMic()) {
                            iGift.isDisplayedOnPanel();
                        }
                    }
                }
            }
        }
        GiftListViewModelNew giftListViewModelNew = this.LIZIZ;
        giftListViewModelNew.LJIIIIZZ(giftPages, new ALambdaS916S0100000_32(giftListViewModelNew, 446), false);
    }
}
