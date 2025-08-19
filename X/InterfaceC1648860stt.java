package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus;
import java.util.List;

/* renamed from: X.0stt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1648860stt {
    void LIZ();

    void LIZIZ(IGift iGift);

    void LIZJ(long j, Integer num);

    void LJFF();

    boolean LJII(AbsPanel<?> absPanel, int i, int i2, IBaseUser iBaseUser, boolean z, List<? extends IBaseUser> list, C1644440sml c1644440sml, C1645690som c1645690som, C1645690som c1645690som2, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo, String str, int i3, String str2, C1645720sop c1645720sop);

    boolean LJIIIIZZ(AbsPanel<?> absPanel, SelectedStatus selectedStatus, Integer num);

    boolean LJIIIZ(AbsPanel<?> absPanel, int i, int i2, IBaseUser iBaseUser, boolean z, List<? extends IBaseUser> list, boolean z2, C1644440sml c1644440sml, C1645690som c1645690som, C1645690som c1645690som2, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo, String str, String str2, C1645720sop c1645720sop);

    void LJIIJ(ISendGiftResult iSendGiftResult);

    void LJIILJJIL();

    void LJIILL(AbsPanel absPanel);

    void LJIJ();

    void LJIJI();
}
