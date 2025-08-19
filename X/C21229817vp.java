package X;

import Y.ACListenerS43S0100000_6;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.BaseMVIListItem;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ChangePinupStatus;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.PinTopState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowMostlyUsedPinupPopup;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowMostlyUsedTabPinStatusChangeToast;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.dux.popover.PopoverHelper;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17vp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21229817vp extends BaseMVIListItem<ItemListData, GiftAction> {
    public final int LJIIJJI;
    public final LiveSwitchButton LJIIL;
    public final ImageView LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public DuxPopover LJIILLIIL;

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIILIIL, null);
        this.LJIIL.setToggleEventInterceptor(null);
        this.LJIIL.setOnCheckedChangeListener(null);
        DuxPopover duxPopover = this.LJIILLIIL;
        if (duxPopover != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
        this.LJIILLIIL = null;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        String strLIZJ = C1646420spx.LJIIIIZZ().LIZJ();
        if (strLIZJ != null && strLIZJ.length() > 0) {
            this.LJIILIIL.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIILIIL, new ACListenerS43S0100000_6(this, 251));
        } else {
            this.LJIILIIL.setVisibility(8);
        }
        this.LJIIL.setEnableDrag(false);
        this.LJIIL.setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.17vr
            @Override // X.InterfaceC1621510sBm
            public final void onCheckedChanged(LiveSwitchButton liveSwitchButton, boolean z) {
                int i;
                C21229817vp c21229817vp = this.a;
                if (z) {
                    i = 1;
                } else {
                    i = 2;
                }
                c21229817vp.LJIILJJIL(new ChangePinupStatus(i, c21229817vp.LJIIJJI));
            }
        });
        this.LJIIL.setToggleEventInterceptor(new InterfaceC21230217vt() { // from class: X.17vq
            @Override // X.InterfaceC21230217vt
            public final Boolean LIZ(boolean z) {
                C21229817vp c21229817vp = this.LIZ;
                if (!c21229817vp.LJIILL) {
                    ToastUtil.centerToast("当前不支持设置");
                    return Boolean.TRUE;
                }
                if (c21229817vp.LJIILJJIL) {
                    return Boolean.TRUE;
                }
                c21229817vp.LJIILJJIL = true;
                return Boolean.FALSE;
            }
        });
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(InterfaceC1479650oUy e) {
        Activity activity;
        boolean z;
        String strLIZ;
        String str;
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof ShowMostlyUsedTabPinStatusChangeToast) {
            int sortStrategy = ((ShowMostlyUsedTabPinStatusChangeToast) e).getSortStrategy();
            if (sortStrategy != 1) {
                if (sortStrategy == 2) {
                    str = "已取消设置，再次打开即可生效";
                }
                return true;
            }
            str = "设置成功，再次打开即可生效";
            ToastUtil.centerToast(str);
            return true;
        }
        if (!(e instanceof ShowMostlyUsedPinupPopup)) {
            return false;
        }
        DuxPopover duxPopover = this.LJIILLIIL;
        if (duxPopover != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
        this.LJIILLIIL = null;
        Context context = this.LJIIIZ.getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            DuxPopover.Builder builder = new DuxPopover.Builder(activity);
            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
            builder.LJJIIJZLJL = true;
            builder.LJJIIJ = true;
            builder.setAutoDismissDelayMillis(-1L);
            builder.setOutSideTouchable(true);
            builder.LIZ(80);
            builder.setUseDefaultView(false);
            Context context2 = this.LJIIIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C10708040p c10708040p = new C10708040p(context2);
            c10708040p.setTextColor(C1621630sBy.LJ(R.color.white));
            c10708040p.setTextSize(1, 12.0f);
            c10708040p.setTextAlignment(5);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c10708040p, new ViewGroup.LayoutParams(-2, -2));
            c10708040p.setMaxLines(1);
            c10708040p.setEllipsize(TextUtils.TruncateAt.END);
            InterfaceC20992016yZ interfaceC20992016yZ = (InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class);
            if (interfaceC20992016yZ != null && interfaceC20992016yZ.isAppInGuestMode()) {
                z = true;
            } else {
                z = false;
            }
            InterfaceC20992016yZ interfaceC20992016yZ2 = (InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class);
            if (interfaceC20992016yZ2 != null && interfaceC20992016yZ2.isPersonalRecommendOn() && !z) {
                strLIZ = C1646420spx.LJIIIIZZ().LIZJ();
            } else {
                strLIZ = C1646420spx.LJIIIIZZ().LIZ();
            }
            c10708040p.setText(strLIZ);
            c10708040p.setGravity(17);
            int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(10);
            int i = DuxPopoverLayout.C;
            c10708040p.setPadding(iLJIIJ, i, UtilityKotlinExtentionsKt.LJIIJ(10), i);
            builder.setView(c10708040p);
            DuxPopover duxPopoverBuild = builder.build();
            this.LJIILLIIL = duxPopoverBuild;
            PopoverHelper.LIZ.showPopoverSmartly(duxPopoverBuild, this.LJIILIIL, 80, false, 0.0f, -((i + UtilityKotlinExtentionsKt.LJIIJ(10)) - (this.LJIILIIL.getMeasuredWidth() / 2)), UtilityKotlinExtentionsKt.LJIIJ(4), false);
        }
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C21229817vp(android.view.ViewGroup r4, int r5) throws java.lang.Throwable {
        /*
            r3 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.0sw4 r0 = X.C1650210sw4.LIZ
            r0.getClass()
            boolean r0 = X.C1650210sw4.LIZ()
            r2 = 2131572779(0x7f0d382b, float:1.8771279E38)
            if (r0 == 0) goto L48
            X.0svq r0 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPanelViewPreloadService.j
            android.view.View r1 = X.C1650220sw5.LIZ(r2)
            if (r1 == 0) goto L48
        L1b:
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData r0 = new com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData
            r0.<init>()
            r3.<init>(r1, r0)
            r3.LJIIJJI = r5
            android.view.View r1 = r3.LJIIIZ
            r0 = 2131394524(0x7f0a7fdc, float:1.8409735E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            java.lang.String r2 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton r0 = (com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton) r0
            r3.LJIIL = r0
            android.view.View r1 = r3.LJIIIZ
            r0 = 2131391585(0x7f0a7461, float:1.8403774E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r3.LJIILIIL = r0
            return
        L48:
            android.content.Context r0 = r4.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 0
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r1, r2, r4, r0)
            java.lang.String r0 = "inflate(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21229817vp.<init>(android.view.ViewGroup, int):void");
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        ItemListData state = (ItemListData) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<ItemListData, PinTopState> pinTopStatus = state.getPinTopStatus();
        Object objLIZ = c21111217ch.LIZJ.LIZ(pinTopStatus);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(pinTopStatus);
            PinTopState pinTopState = (PinTopState) objLIZ;
            if (pinTopState.getPinStrategy() != 0) {
                if (pinTopState.getDisableSwitchToPinTop() && pinTopState.getPinStrategy() == 2) {
                    this.LJIIL.setAlpha(0.5f);
                    this.LJIILL = false;
                } else {
                    this.LJIIL.setAlpha(1.0f);
                    this.LJIILL = true;
                }
                boolean zIsChecked = this.LJIIL.isChecked();
                int pinStrategy = pinTopState.getPinStrategy();
                if (!zIsChecked ? pinStrategy != 2 : pinStrategy != 1) {
                    this.LJIIL.LJ(false, false);
                }
            }
            this.LJIILJJIL = pinTopState.isSwitching();
        }
    }
}
