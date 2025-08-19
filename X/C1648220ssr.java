package X;

import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.IProp;
import java.util.HashSet;

/* renamed from: X.0ssr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648220ssr extends AbstractC1648400st9<IProp> {
    @Override // X.AbstractC1648400st9
    public final void LJIIJ() {
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel
    public final String LIZ() {
        return ((IProp) this.LJII).getDescription();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel
    public final IImageModel LIZIZ() {
        return ((IProp) this.LJII).getDiamondLabel();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel
    public final long LIZJ() {
        return ((IProp) this.LJII).getId();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel
    public final IImageModel LIZLLL() {
        return ((IProp) this.LJII).getIcon();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel
    public final IImageModel LJ() {
        return ((IProp) this.LJII).getLabelIcon();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel
    public final String LJFF() {
        return ((IProp) this.LJII).getName();
    }

    @Override // X.AbstractC1648400st9
    public final long LJIIIZ() {
        return ((IProp) this.LJII).getDiamond();
    }

    @Override // X.AbstractC1648400st9
    public final String LJIIJJI() {
        return ((IProp) this.LJII).getManual();
    }

    @Override // X.AbstractC1648400st9
    public final boolean LJIILIIL() {
        if (((IProp) this.LJII).getGift() == null) {
            return false;
        }
        return ((IProp) this.LJII).getGift().getRepeat();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel
    public final boolean LJIIIIZZ() {
        if (((IProp) this.LJII).getGift() == null || (((IProp) this.LJII).getGift().getType() != 1 && ((IProp) this.LJII).getGift().getType() != 5)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1648400st9
    public final boolean LJIIL() {
        if (((IProp) this.LJII).getGift() == null || C1649690svE.LIZ(((IProp) this.LJII).getGift())) {
            return false;
        }
        return !((IProp) this.LJII).getGift().getGiftGroupList().isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1648400st9
    public final boolean LJIILJJIL() {
        return !((HashSet) C1649330sue.LJIILIIL.getValue(null, C1649330sue.LIZ[12])).contains(String.valueOf(((IProp) this.LJII).getId()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1648400st9
    public final boolean LJIILL() {
        if (!TextUtils.isEmpty(((IProp) this.LJII).getManual()) && !((HashSet) C1649330sue.LJIIL.getValue(null, C1649330sue.LIZ[11])).contains(Long.valueOf(((IProp) this.LJII).getId()))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1648220ssr(IProp iProp) {
        int i;
        long propType = iProp.getPropType();
        if (propType == 4) {
            i = 9;
        } else if (propType == 9) {
            i = 14;
        } else if (propType == 5) {
            i = 18;
        } else {
            i = 2;
        }
        super(i, iProp);
    }
}
