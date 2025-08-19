package X;

import com.bytedance.android.live.base.abtest.ClientABTestKey;
import com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTouchData;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0svz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650160svz implements InterfaceC1648420stB, C07VH {
    public final C1647600srr a;
    public final C1645770sou b;
    public final GiftMVIVerticalListViewModel c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1648420stB
    public final void openRechargeDialog() {
        long availableDiamonds;
        C1651290sxo rechargeButton;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162204Zt<? extends GiftPanelTouchData> interfaceC1162204ZtKL0;
        GiftPanelTouchData value;
        InterfaceC21148917im interfaceC21148917imRechargeCenter;
        IRechargeService iRechargeService = (IRechargeService) ServiceManager.getService(IRechargeService.class);
        if (iRechargeService != null && (interfaceC21148917imRechargeCenter = iRechargeService.rechargeCenter()) != null) {
            availableDiamonds = interfaceC21148917imRechargeCenter.getAvailableDiamonds();
        } else {
            availableDiamonds = 0;
        }
        InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ = C1635900sYz.LJIIIIZZ();
        Map<String, String> map = null;
        if (interfaceC1635730sYiLJIIIIZZ != null && (interfaceC1162204ZtKL0 = interfaceC1635730sYiLJIIIIZZ.kL0()) != null && (value = interfaceC1162204ZtKL0.getValue()) != null) {
            rechargeButton = value.getRechargeButton();
        } else {
            rechargeButton = null;
        }
        C960600azn c960600azn = this.c.b4;
        if (c960600azn != null && StringsKt__StringsKt.contains$default((CharSequence) c960600azn.LIZJ, (CharSequence) "ClickGiftPanelIcon", false, 2, (Object) null)) {
            InterfaceC20992016yZ interfaceC20992016yZ = (InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class);
            ClientABTestKey<Boolean> LIVE_DEFAULT_SELECT_RECHARGE_PREVIEW_GIFT = InterfaceC1456830nuA.LJI;
            Intrinsics.checkNotNullExpressionValue(LIVE_DEFAULT_SELECT_RECHARGE_PREVIEW_GIFT, "LIVE_DEFAULT_SELECT_RECHARGE_PREVIEW_GIFT");
            if (((Boolean) interfaceC20992016yZ.getClientABValue(LIVE_DEFAULT_SELECT_RECHARGE_PREVIEW_GIFT)).booleanValue()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("record recharge gift ");
                sb.append(c960600azn);
                C21223317um.LIZLLL("ttlive_gift_panel", StringBuilderCache.release(sb));
                GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) giftContextLIZIZ.r.LIZ(giftContextLIZIZ, GiftContext.p2[19])) != null) {
                    interfaceC1162304Zu.setValue(new C1642320sjL(c960600azn.LIZ, 0, c960600azn.LIZIZ));
                }
            }
        }
        this.a.LJII(new C1645230so2("click", "gift_recharge"), true, false, null);
        C1645770sou c1645770sou = this.b;
        if (rechargeButton != null) {
            map = rechargeButton.LIZJ;
        }
        c1645770sou.LJJJJLI(1, availableDiamonds, map);
    }

    public C1650160svz(C1647600srr openDialogService, C1645770sou giftPanelLogService, GiftMVIVerticalListViewModel giftMVIVerticalListViewModel) {
        Intrinsics.checkNotNullParameter(openDialogService, "openDialogService");
        Intrinsics.checkNotNullParameter(giftPanelLogService, "giftPanelLogService");
        Intrinsics.checkNotNullParameter(giftMVIVerticalListViewModel, "giftMVIVerticalListViewModel");
        this.a = openDialogService;
        this.b = giftPanelLogService;
        this.c = giftMVIVerticalListViewModel;
    }
}
