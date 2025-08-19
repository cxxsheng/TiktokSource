package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.GiftPreviewInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;

/* renamed from: X.0str, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1648840str extends AbstractC1648400st9<IGift> {
    @Override // X.AbstractC1648400st9
    public final void LJIIJ() {
    }

    @Override // X.AbstractC1648400st9
    public final String LJIIJJI() {
        return "";
    }

    @Override // X.AbstractC1648400st9
    public final boolean LJIILJJIL() {
        return false;
    }

    @Override // X.AbstractC1648400st9
    public final boolean LJIILL() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel
    public final String LIZ() {
        return ((IGift) this.LJII).getDescribe();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel
    public final long LIZJ() {
        return ((IGift) this.LJII).getId();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel
    public final IImageModel LIZLLL() {
        return ((IGift) this.LJII).getImage();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel
    public final IImageModel LJ() {
        return ((IGift) this.LJII).getLeftLogo();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel
    public String LJFF() {
        return ((IGift) this.LJII).getName();
    }

    @Override // X.AbstractC1648400st9
    public final long LJIIIZ() {
        return ((IGift) this.LJII).getDiamondCount();
    }

    @Override // X.AbstractC1648400st9
    public final boolean LJIIL() {
        return !((IGift) this.LJII).getGiftGroupList().isEmpty();
    }

    @Override // X.AbstractC1648400st9
    public final boolean LJIILIIL() {
        return ((IGift) this.LJII).isSupportLongPressCombo();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel
    public final IImageModel LJI() {
        DIYGiftCardInfo dIYGiftCardInfoLJIILL;
        if (C1641900sif.LIZ() == null || (dIYGiftCardInfoLJIILL = C1641900sif.LIZ().LJIILL(Long.valueOf(LIZJ()))) == null) {
            return null;
        }
        this.LJFF = AbsPanel.GiftPanelIconSource.DIY_CARD;
        return dIYGiftCardInfoLJIILL.getIconImg();
    }

    public final void LJIILLIIL() {
        DIYGiftCardInfo dIYGiftCardInfoLJIILL;
        if (C1641900sif.LIZ() != null && (dIYGiftCardInfoLJIILL = C1641900sif.LIZ().LJIILL(Long.valueOf(LIZJ()))) != null) {
            this.LJFF = AbsPanel.GiftPanelIconSource.DIY_CARD;
            this.LIZIZ = C1651930syq.LJFF(dIYGiftCardInfoLJIILL);
            this.LJI = dIYGiftCardInfoLJIILL.getConfigId();
            this.LIZJ = dIYGiftCardInfoLJIILL.getCardName();
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel
    public final boolean LJIIIIZZ() {
        boolean z;
        GiftPreviewInfo giftPreviewInfo = ((IGift) this.LJII).getGiftPreviewInfo();
        if (giftPreviewInfo != null && giftPreviewInfo.getLockStatus() != GiftPreviewInfo.UNLOCKED) {
            z = true;
        } else {
            z = false;
        }
        if (((IGift) this.LJII).getType() == 1 || ((IGift) this.LJII).getType() == 5 || ((IGift) this.LJII).getType() == 10 || ((IGift) this.LJII).getType() == 12 || z) {
            return false;
        }
        return true;
    }

    public C1648840str(IGift iGift) {
        super(1, iGift);
        if (GiftUtilsKt.LJIJJLI()) {
            LJIILLIIL();
        }
    }

    public C1648840str(IGift iGift, int i) {
        super(5, iGift);
        if (GiftUtilsKt.LJIJJLI()) {
            LJIILLIIL();
        }
    }
}
