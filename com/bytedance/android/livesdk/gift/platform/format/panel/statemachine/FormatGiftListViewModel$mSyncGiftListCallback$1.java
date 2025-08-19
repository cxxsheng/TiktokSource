package com.bytedance.android.livesdk.gift.platform.format.panel.statemachine;

import X.AbstractC1639400sed;
import X.AbstractC1647960ssR;
import X.C1647950ssQ;
import X.C1648090sse;
import X.C1648610stU;
import X.C21223317um;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class FormatGiftListViewModel$mSyncGiftListCallback$1 extends AbstractC1639400sed {
    public boolean LIZ = true;
    public final /* synthetic */ FormatGiftListViewModel LIZIZ;

    @Override // X.AbstractC1639400sed
    public final void LIZ() {
        C1647950ssQ c1647950ssQ;
        List<IGiftPage> list;
        C21223317um.LIZ("FormatGiftListViewModel", "onSyncGiftFailure");
        if (this.LIZ) {
            AbstractC1647960ssR abstractC1647960ssRLIZIZ = this.LIZIZ.j.LIZIZ();
            if ((abstractC1647960ssRLIZIZ instanceof C1648610stU) && (c1647950ssQ = ((C1648610stU) abstractC1647960ssRLIZIZ).LIZ) != null && (list = c1647950ssQ.LIZ) != null) {
                FormatGiftListViewModel formatGiftListViewModel = this.LIZIZ;
                formatGiftListViewModel.LJIIIZ(list, new ALambdaS916S0100000_32(formatGiftListViewModel, 430), false);
                return;
            }
            return;
        }
        this.LIZIZ.j.transition(C1648090sse.LIZIZ, null);
    }

    public FormatGiftListViewModel$mSyncGiftListCallback$1(FormatGiftListViewModel formatGiftListViewModel) {
        this.LIZIZ = formatGiftListViewModel;
    }

    @Override // X.AbstractC1639400sed
    public final void LIZIZ(List<IGiftPage> giftPages) {
        List<IGiftPage> listLIZ;
        Intrinsics.checkNotNullParameter(giftPages, "giftPages");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSyncGiftPageListFinish ");
        sb.append(giftPages);
        C21223317um.LIZ("FormatGiftListViewModel", StringBuilderCache.release(sb));
        if (!this.LIZ && (listLIZ = this.LIZIZ.j.LIZIZ().LIZ()) != null && !listLIZ.isEmpty()) {
            this.LIZIZ.j.transition(C1648090sse.LIZIZ, null);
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
                for (IGift iGift : iGiftPage.getGifts()) {
                    iGift.isDisplayedOnPanel();
                    if (iGift.isForLinkMic()) {
                        iGift.isDisplayedOnPanel();
                    }
                }
            }
        }
        FormatGiftListViewModel formatGiftListViewModel = this.LIZIZ;
        formatGiftListViewModel.LJIIIZ(giftPages, new ALambdaS916S0100000_32(formatGiftListViewModel, 431), false);
    }
}
