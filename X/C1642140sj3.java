package X;

import android.content.Context;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.platform.business.GiftPluginType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sj3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642140sj3 implements InterfaceC1642450sjY, InterfaceC1648860stt {
    public static final C1642140sj3 a = new C1642140sj3();
    public static final GiftPluginType b = GiftPluginType.DEFAULT;

    @Override // X.InterfaceC1648860stt
    public final void LIZ() {
    }

    @Override // X.InterfaceC1648860stt
    public final void LIZIZ(IGift gift) {
        Intrinsics.checkNotNullParameter(gift, "gift");
    }

    @Override // X.InterfaceC1648860stt
    public final void LIZJ(long j, Integer num) {
    }

    @Override // X.InterfaceC1642450sjY
    public final void LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1648860stt
    public final void LJFF() {
    }

    @Override // X.InterfaceC1648860stt
    public final boolean LJII(AbsPanel<?> absPanel, int i, int i2, IBaseUser toUser, boolean z, List<? extends IBaseUser> list, C1644440sml showInfo, C1645690som c1645690som, C1645690som c1645690som2, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo, String str, int i3, String str2, C1645720sop c1645720sop) {
        Intrinsics.checkNotNullParameter(toUser, "toUser");
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        return false;
    }

    @Override // X.InterfaceC1648860stt
    public final boolean LJIIIIZZ(AbsPanel<?> absPanel, SelectedStatus selectedStatus, Integer num) {
        Intrinsics.checkNotNullParameter(selectedStatus, "selectedStatus");
        return false;
    }

    @Override // X.InterfaceC1648860stt
    public final boolean LJIIIZ(AbsPanel<?> absPanel, int i, int i2, IBaseUser toUser, boolean z, List<? extends IBaseUser> list, boolean z2, C1644440sml showInfo, C1645690som c1645690som, C1645690som c1645690som2, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo, String str, String str2, C1645720sop c1645720sop) {
        Intrinsics.checkNotNullParameter(toUser, "toUser");
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        return false;
    }

    @Override // X.InterfaceC1648860stt
    public final void LJIIJ(ISendGiftResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // X.InterfaceC1642450sjY
    public final C1642230sjC<?> LJIIJJI() {
        return null;
    }

    @Override // X.InterfaceC1642450sjY
    public final void LJIILIIL() {
    }

    @Override // X.InterfaceC1648860stt
    public final void LJIILJJIL() {
    }

    @Override // X.InterfaceC1648860stt
    public final void LJIILL(AbsPanel absPanel) {
    }

    @Override // X.InterfaceC1642450sjY
    public final AbsPanel<?> LJIILLIIL(IGift gift) {
        Intrinsics.checkNotNullParameter(gift, "gift");
        return null;
    }

    @Override // X.InterfaceC1642450sjY
    public final void LJIIZILJ(IGiftPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
    }

    @Override // X.InterfaceC1648860stt
    public final void LJIJ() {
    }

    @Override // X.InterfaceC1648860stt
    public final void LJIJI() {
    }

    @Override // X.InterfaceC1642450sjY
    public final void LJIJJ() {
    }

    @Override // X.InterfaceC1642450sjY
    public final void onDestroy() {
    }
}
