package X;

import com.bytedance.android.livesdk.gift.model.GiftMsgBoard;
import com.bytedance.android.livesdk.gift.model.GiftPreviewInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0svE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649690svE {
    public static final boolean LIZJ(AbsPanel<?> absPanel) {
        IGift iGift;
        GiftMsgBoard giftMsgBoard;
        Intrinsics.checkNotNullParameter(absPanel, "<this>");
        T t2 = absPanel.LJII;
        if (t2 instanceof IGift) {
            iGift = (IGift) t2;
        } else {
            iGift = null;
        }
        if (iGift == null || (giftMsgBoard = iGift.getGiftMsgBoard()) == null) {
            return false;
        }
        return giftMsgBoard.forMsgBoard;
    }

    public static final boolean LIZ(IGift iGift) {
        Intrinsics.checkNotNullParameter(iGift, "<this>");
        if (iGift.getType() != 2 && iGift.getType() != 8 && iGift.getType() != 4 && iGift.getType() != 13) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(IGift iGift) {
        GiftPreviewInfo giftPreviewInfo;
        Intrinsics.checkNotNullParameter(iGift, "<this>");
        if (iGift.getGiftPreviewInfo() == null || (giftPreviewInfo = iGift.getGiftPreviewInfo()) == null || giftPreviewInfo.getLockStatus() != GiftPreviewInfo.LOCKED_GRAY || GiftUtilsKt.LJIJJLI()) {
            return false;
        }
        return true;
    }

    public static final boolean LJFF(IGift iGift) {
        GiftPreviewInfo giftPreviewInfo;
        Intrinsics.checkNotNullParameter(iGift, "<this>");
        if (iGift.getGiftPreviewInfo() == null || (giftPreviewInfo = iGift.getGiftPreviewInfo()) == null || giftPreviewInfo.getLockStatus() != GiftPreviewInfo.LOCKED_NORMAL || GiftUtilsKt.LJIJJLI()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(AbsPanel<?> absPanel) {
        IGift iGift;
        Intrinsics.checkNotNullParameter(absPanel, "<this>");
        T t2 = absPanel.LJII;
        IProp iProp = null;
        if ((t2 instanceof IGift) && (iGift = (IGift) t2) != null) {
            return LIZ(iGift);
        }
        if (t2 instanceof IProp) {
            iProp = (IProp) t2;
        }
        if (iProp == null || (iProp.getGift().getType() != 2 && iProp.getGift().getType() != 8 && iProp.getGift().getType() != 4)) {
            return false;
        }
        return true;
    }

    public static final IGiftPage LIZLLL(IGiftPage iGiftPage) {
        Intrinsics.checkNotNullParameter(iGiftPage, "<this>");
        IGiftPage iGiftPage2 = (IGiftPage) ((FlexModel) C21248617yr.LIZLLL(IGiftPage.class));
        iGiftPage2.setPageType(iGiftPage.getPageType());
        iGiftPage2.setPageName(iGiftPage.getPageName());
        iGiftPage2.setGifts(iGiftPage.getGifts());
        iGiftPage2.setDisplay(iGiftPage.getDisplay());
        iGiftPage2.setEventName(iGiftPage.getEventName());
        iGiftPage2.setTopicList(iGiftPage.getTopicList());
        iGiftPage2.setPageSortStrategy(iGiftPage.getPageSortStrategy());
        iGiftPage2.setBackgroundImage(iGiftPage.getBackgroundImage());
        iGiftPage2.setPageInfo(iGiftPage.getPageInfo());
        iGiftPage2.setReceiversModBg(iGiftPage.getReceiversModBg());
        iGiftPage2.setSectionList(iGiftPage.getSectionList());
        iGiftPage2.setBaseGifts(iGiftPage.getBaseGifts());
        return iGiftPage2;
    }
}
