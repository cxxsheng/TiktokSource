package X;

import android.view.ViewGroup;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.GiftLabelTextView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveSendGiftAnimationView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemStatus;
import com.bytedance.common.utility.StringUtils;
import com.ss.android.ugc.aweme.R;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sz1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1652040sz1 extends C1651990syw {
    @Override // X.C1651990syw
    public final void LJJIJ(C1651860syj dialogIconModel) {
        Intrinsics.checkNotNullParameter(dialogIconModel, "dialogIconModel");
        this.LJJJLZIJ.setText(this.LJIIIZ.getContext().getString(R.string.__res_0x7f11a17d, Integer.valueOf(dialogIconModel.LJI.LIZIZ)));
        this.LJJJLZIJ.setVisibility(0);
        this.LJJIIJ.setVisibility(0);
        if (StringUtils.isEmpty(dialogIconModel.LJI.LJIIIZ)) {
            GiftLabelTextView giftLabelTextView = this.LJJIIJ;
            C1652130szA c1652130szA = dialogIconModel.LJI;
            long j = c1652130szA.LIZLLL;
            long j2 = c1652130szA.LJ;
            giftLabelTextView.getClass();
            long j3 = C21075617St.h.a;
            giftLabelTextView.LJIL(j * j3, j2 * j3);
        } else {
            this.LJJIIJ.setText(dialogIconModel.LJI.LJIIIZ);
        }
        long j4 = dialogIconModel.LJI.LIZLLL;
        if (j4 <= 0 || j4 - ((System.currentTimeMillis() / 1000) + dialogIconModel.LJI.LJ) < TimeUnit.DAYS.toSeconds(1L)) {
            this.LJJIIJ.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08620f));
        } else if (((Boolean) C1646450sq0.LJJIL.getValue(null, C1646450sq0.LIZ[37])).booleanValue()) {
            this.LJJIIJ.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086212));
        }
        this.LJJ.setText(dialogIconModel.LJI.LJIIIIZZ);
        LJIIZILJ().LJ(dialogIconModel.LJI.LJIIIIZZ);
        C1652130szA c1652130szA2 = dialogIconModel.LJI;
        if (c1652130szA2.LIZIZ > 0 && !c1652130szA2.LJII) {
            this.LJJIIJZLJL.setAlpha(this.LJIILL);
            this.LJJJLZIJ.setAlpha(this.LJIILL);
            C1652000syx c1652000syxLJIIZILJ = LJIIZILJ();
            if (c1652000syxLJIIZILJ.LIZLLL) {
                LiveSendGiftAnimationView liveSendGiftAnimationView = c1652000syxLJIIZILJ.LJ;
                if (liveSendGiftAnimationView != null) {
                    liveSendGiftAnimationView.setLockStatus(false);
                }
                c1652000syxLJIIZILJ.LJIILIIL = false;
                return;
            }
            c1652000syxLJIIZILJ.LJIILIIL = false;
            return;
        }
        this.LJJIIJZLJL.setAlpha(this.LJIILJJIL);
        this.LJJJLZIJ.setAlpha(this.LJIILJJIL);
        C1652000syx c1652000syxLJIIZILJ2 = LJIIZILJ();
        if (c1652000syxLJIIZILJ2.LIZLLL) {
            LiveSendGiftAnimationView liveSendGiftAnimationView2 = c1652000syxLJIIZILJ2.LJ;
            if (liveSendGiftAnimationView2 != null) {
                liveSendGiftAnimationView2.setLockStatus(true);
            }
            c1652000syxLJIIZILJ2.LJIILIIL = true;
            return;
        }
        c1652000syxLJIIZILJ2.LJIILIIL = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1652040sz1(ViewGroup parent, int i) {
        super(parent, i, -1);
        Intrinsics.checkNotNullParameter(parent, "parent");
    }

    @Override // X.C1651990syw, X.AbstractC1651980syv
    public final void LJIJJ(C21111217ch<ItemListData> c21111217ch, ItemListData state) {
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<ItemListData, C1651860syj> itemData = state.getItemData();
        Object objLIZ = c21111217ch.LIZJ.LIZ(itemData);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(itemData);
            LJJIJ((C1651860syj) objLIZ);
        }
        InterfaceC21118517ds<ItemListData, ItemStatus> itemStatus = state.getItemStatus();
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(itemStatus);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(itemStatus);
            LJJIIZI((ItemStatus) objLIZ2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1652040sz1(ViewGroup parent, int i, int i2) {
        super(parent, i, i2);
        Intrinsics.checkNotNullParameter(parent, "parent");
    }
}
