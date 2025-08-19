package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel;

import X.AbstractC1652270szO;
import X.AbstractC1652570szs;
import X.AbstractC21113517d4;
import X.AbstractC21117617dj;
import X.C07VH;
import X.C1621630sBy;
import X.C1645770sou;
import X.C1646450sq0;
import X.C1651860syj;
import X.C1651970syu;
import X.C21101917bC;
import X.C21102117bE;
import X.C21102717bK;
import X.C21108117cC;
import X.C21108617cH;
import X.C21108717cI;
import X.InterfaceC1642330sjM;
import X.InterfaceC21102317bG;
import X.InterfaceC21117017dd;
import X.InterfaceC21118517ds;
import X.InterfaceC289520BGh;
import android.content.SharedPreferences;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.gift.GiftType;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickMinorsNoticeCloseButton;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftMinorsNoticeState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftReceiverViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.MinorsNoticeChangeLayoutAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.StickerEffectClosed;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes39.dex */
public final class GiftMVIMinorsNoticeViewModel extends AbstractC21113517d4<GiftPanelState, GiftMinorsNoticeState, GiftAction> implements C07VH {
    public final C1645770sou u;
    public final InterfaceC1642330sjM v;
    public long w;
    public boolean x;
    public String y;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftPanelState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(81);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00db  */
    @Override // com.bytedance.android.anya.BaseMVIViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.anya.MVIState LJII(X.C1651970syu r15) {
        /*
            r14 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftMinorsNoticeState r13 = new com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftMinorsNoticeState
            r13.<init>()
            X.17bC r12 = X.C1646450sq0.LJIILJJIL()
            boolean r0 = r12.LIZ()
            if (r0 == 0) goto Lec
            X.0sjM r0 = r14.v
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r1 = r0.k6()
            java.lang.Class<com.bytedance.android.live.revenue.model.extension.main.IMainGiftRoom> r0 = com.bytedance.android.live.revenue.model.extension.main.IMainGiftRoom.class
            X.17yn r0 = r1.castToOrNull(r0)
            com.bytedance.android.live.revenue.model.extension.main.IMainGiftRoom r0 = (com.bytedance.android.live.revenue.model.extension.main.IMainGiftRoom) r0
            if (r0 == 0) goto L89
            com.bytedance.android.live.revenue.model.extension.main.IMainRoomOthersData r0 = r0.getOthers()
            if (r0 == 0) goto L89
            X.09iL r0 = r0.getGiftPanelTopperTray()
            if (r0 == 0) goto L89
            java.lang.String r0 = r0.b
        L32:
            r5 = 0
            if (r0 == 0) goto L3b
            int r0 = r0.length()
            if (r0 != 0) goto Lec
        L3b:
            android.content.Context r1 = X.C1621630sBy.LJI()
            java.lang.String r0 = "MinorsConsumeNoticeWidget"
            android.content.SharedPreferences r8 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r1, r0, r5)
            java.lang.String r7 = "sp_panel_open_times_key"
            int r10 = r8.getInt(r7, r5)
            java.lang.String r4 = "sp_panel_last_open_date_long_key"
            r0 = 0
            long r2 = r8.getLong(r4, r0)
            java.lang.String r6 = "sp_notice_show_times_int_key"
            int r5 = r8.getInt(r6, r5)
            java.lang.String r9 = "sp_notice_until_long_key"
            long r0 = r8.getLong(r9, r0)
            int r9 = r10 + 1
            java.util.Date r11 = new java.util.Date
            r11.<init>()
            java.util.Date r10 = new java.util.Date
            r10.<init>(r0)
            boolean r10 = r11.before(r10)
            if (r10 == 0) goto L8b
            X.17St r10 = new X.17St
            r10.<init>(r0)
            boolean r0 = X.C21102417bH.LIZJ(r10)
            if (r0 != 0) goto L8b
            X.17ds r1 = r13.getBlockShow()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r15.getClass()
            X.C1651970syu.LJIIIZ(r1, r0)
            return r13
        L89:
            r0 = 0
            goto L32
        L8b:
            X.17St r0 = new X.17St
            r0.<init>(r2)
            boolean r0 = X.C21102417bH.LIZJ(r0)
            if (r0 != 0) goto L98
            r9 = 1
            r5 = 0
        L98:
            X.17bD r0 = X.C1646450sq0.LJFF()
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto Ldd
            r2 = 1
        La3:
            int r5 = r5 + 1
        La5:
            int r0 = r12.LIZLLL()
            if (r5 > r0) goto Ldb
            r0 = 1
        Lac:
            X.17ds r1 = r13.getBlockShow()
            if (r2 == 0) goto Ld9
            if (r0 == 0) goto Ld9
            r0 = 0
        Lb5:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r15.getClass()
            X.C1651970syu.LJIIIZ(r1, r0)
            android.content.SharedPreferences$Editor r2 = r8.edit()
            r2.putInt(r7, r9)
            r2.putInt(r6, r5)
            java.util.Date r0 = new java.util.Date
            r0.<init>()
            long r0 = r0.getTime()
            r2.putLong(r4, r0)
            r2.apply()
            return r13
        Ld9:
            r0 = 1
            goto Lb5
        Ldb:
            r0 = 0
            goto Lac
        Ldd:
            int r1 = r9 + (-1)
            int r0 = r12.LIZJ()
            int r0 = r0 + 1
            int r1 = r1 % r0
            if (r1 != 0) goto Lea
            r2 = 1
            goto La3
        Lea:
            r2 = 0
            goto La5
        Lec:
            X.17ds r1 = r13.getBlockShow()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r15.getClass()
            X.C1651970syu.LJIIIZ(r1, r0)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIMinorsNoticeViewModel.LJII(X.0syu):com.bytedance.android.anya.MVIState");
    }

    public GiftMVIMinorsNoticeViewModel(C1645770sou giftPanelLogService, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(giftPanelLogService, "giftPanelLogService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.u = giftPanelLogService;
        this.v = roomDataService;
        this.y = "";
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJII(C1651970syu c1651970syu, MVIState mVIState, InterfaceC289520BGh interfaceC289520BGh) {
        GiftMinorsNoticeState state = (GiftMinorsNoticeState) mVIState;
        GiftAction action = (GiftAction) interfaceC289520BGh;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof ClickMinorsNoticeCloseButton) {
            C21101917bC c21101917bCLJIILJJIL = C1646450sq0.LJIILJJIL();
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C1621630sBy.LJI(), "MinorsConsumeNoticeWidget", 0).edit();
            int iLIZIZ = c21101917bCLJIILJJIL.LIZIZ();
            Calendar calendar = Calendar.getInstance();
            calendar.set(calendar.get(1), calendar.get(2), calendar.get(5), 0, 0, 0);
            calendar.add(5, iLIZIZ);
            editorEdit.putLong("sp_notice_until_long_key", calendar.getTimeInMillis()).apply();
            InterfaceC21118517ds<GiftMinorsNoticeState, Boolean> shouldShow = state.getShouldShow();
            Boolean bool = Boolean.FALSE;
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(shouldShow, bool);
            C1651970syu.LJIIIZ(state.getBlockShow(), Boolean.TRUE);
            C1645770sou c1645770sou = this.u;
            c1645770sou.getClass();
            c1645770sou.LJJLI("livesdk_minor_reward_toast_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("click_button", ProfileManager.VERSION)), true);
        }
        if (action instanceof MinorsNoticeChangeLayoutAction) {
            InterfaceC21118517ds<GiftMinorsNoticeState, Boolean> needChangeLayout = state.getNeedChangeLayout();
            Boolean bool2 = Boolean.TRUE;
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(needChangeLayout, bool2);
        }
        if (action instanceof StickerEffectClosed) {
            this.x = true;
            this.y = ((StickerEffectClosed) action).getNoticeText();
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJI(C21102717bK c21102717bK, MVIState mVIState, InterfaceC289520BGh action) {
        AbstractC21117617dj abstractC21117617dj;
        GiftSearchBusinessState.GiftSelected giftSelected;
        C1651860syj iconModel;
        IGift iGift;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        GiftListBusinessState.GiftSelected giftSelected2;
        C1651860syj iconModel2;
        IGift iGift2;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        GiftMinorsNoticeState state = (GiftMinorsNoticeState) mVIState;
        Intrinsics.checkNotNullParameter(c21102717bK, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        C21108117cC c21108117cCLIZ = c21102717bK.LIZ();
        InterfaceC21117017dd interfaceC21117017dd = (InterfaceC21117017dd) c21108117cCLIZ.LIZ(c21108117cCLIZ.LIZIZ(c21108117cCLIZ.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(120)), AFLambdaS402S0000000_43.get$arr$(BuildConfig.VERSION_CODE)).LIZ.invoke();
        boolean z10 = true;
        if (interfaceC21117017dd != null) {
            abstractC21117617dj = (AbstractC21117617dj) interfaceC21117017dd;
            try {
                Object objLIZJ = ((AbstractC21117617dj) interfaceC21117017dd).LIZJ();
                int i = ((AbstractC21117617dj) interfaceC21117017dd).c;
                Object obj = ((LinkedHashMap) c21102717bK.LIZLLL).get(interfaceC21117017dd);
                if (obj == null) {
                    obj = 0;
                }
                if (i > ((Number) obj).intValue()) {
                    z5 = true;
                    C21102117bE c21102117bE = C21102117bE.LIZ;
                    GiftVerticalState giftVerticalState = (GiftVerticalState) objLIZJ;
                    InterfaceC21118517ds<GiftMinorsNoticeState, Boolean> blockShow = state.getBlockShow();
                    c21102117bE.getClass();
                    if (!((Boolean) AbstractC1652570szs.LIZIZ(blockShow)).booleanValue() || this.x) {
                        InterfaceC21102317bG businessState = giftVerticalState.toBusinessState((AbstractC1652270szO) c21102117bE);
                        if ((businessState instanceof GiftListBusinessState.GiftSelected) && (giftSelected2 = (GiftListBusinessState.GiftSelected) businessState) != null && (iconModel2 = giftSelected2.getIconModel()) != null && (iGift2 = iconModel2.LIZ) != null) {
                            String bannerScheme = iGift2.getBannerScheme();
                            if (bannerScheme != null && bannerScheme.length() != 0) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (!((Boolean) AbstractC1652570szs.LIZIZ(state.getHasReceiverWidget())).booleanValue() && !z6) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            if (!((Boolean) AbstractC1652570szs.LIZIZ(state.getBlockShow())).booleanValue() && !z7) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (this.w != iGift2.getId() && z8) {
                                C1645770sou c1645770sou = this.u;
                                c1645770sou.getClass();
                                c1645770sou.LJJLI("livesdk_minor_reward_toast_show", new LinkedHashMap(), true);
                                this.w = iGift2.getId();
                            }
                            C1651970syu.LJIIIZ(state.getShouldShow(), Boolean.valueOf(z8));
                            if (GiftManagerKt.LJIJ(Integer.valueOf(iGift2.getType())) == GiftType.STICKER_GIFT) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if (this.x && !z7 && z9) {
                                String str = this.y;
                                if ((!StringsKt__StringsKt.isBlank(str)) && str != null) {
                                    C1651970syu.LJIIIZ(state.getShowAnchorEffectCloseNotice(), Boolean.TRUE);
                                    C1651970syu.LJIIIZ(state.getAnchorEffectCloseNotice(), str);
                                    this.u.LJJJJZI(iGift2.getId());
                                }
                            } else {
                                C1651970syu.LJIIIZ(state.getShowAnchorEffectCloseNotice(), Boolean.FALSE);
                                C1651970syu.LJIIIZ(state.getAnchorEffectCloseNotice(), "");
                            }
                        } else {
                            return;
                        }
                    }
                    c21102717bK.LIZIZ();
                    c21102717bK.LIZJ.put(interfaceC21117017dd, Integer.valueOf(abstractC21117617dj.c));
                } else {
                    z5 = false;
                }
                if (z5) {
                    c21102717bK.LIZIZ();
                }
                c21102717bK.LIZJ.put(interfaceC21117017dd, Integer.valueOf(abstractC21117617dj.c));
            } finally {
            }
        }
        C21108117cC c21108117cCLIZ2 = c21102717bK.LIZ();
        interfaceC21117017dd = (InterfaceC21117017dd) c21108117cCLIZ2.LIZIZ(c21108117cCLIZ2.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(122)).LIZ.invoke();
        if (interfaceC21117017dd != null) {
            abstractC21117617dj = (AbstractC21117617dj) interfaceC21117017dd;
            try {
                Object objLIZJ2 = ((AbstractC21117617dj) interfaceC21117017dd).LIZJ();
                int i2 = ((AbstractC21117617dj) interfaceC21117017dd).c;
                Object obj2 = ((LinkedHashMap) c21102717bK.LIZLLL).get(interfaceC21117017dd);
                if (obj2 == null) {
                    obj2 = 0;
                }
                if (i2 > ((Number) obj2).intValue()) {
                    C21102117bE c21102117bE2 = C21102117bE.LIZ;
                    GiftSearchViewState giftSearchViewState = (GiftSearchViewState) objLIZJ2;
                    InterfaceC21118517ds<GiftMinorsNoticeState, Boolean> blockShow2 = state.getBlockShow();
                    c21102117bE2.getClass();
                    if (!((Boolean) AbstractC1652570szs.LIZIZ(blockShow2)).booleanValue() || this.x) {
                        InterfaceC21102317bG businessState2 = giftSearchViewState.toBusinessState((AbstractC1652270szO) c21102117bE2);
                        if ((businessState2 instanceof GiftSearchBusinessState.GiftSelected) && (giftSelected = (GiftSearchBusinessState.GiftSelected) businessState2) != null && (iconModel = giftSelected.getIconModel()) != null && (iGift = iconModel.LIZ) != null) {
                            String bannerScheme2 = iGift.getBannerScheme();
                            if (bannerScheme2 != null && bannerScheme2.length() != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!((Boolean) AbstractC1652570szs.LIZIZ(state.getHasReceiverWidget())).booleanValue() && !z) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (!((Boolean) AbstractC1652570szs.LIZIZ(state.getBlockShow())).booleanValue() && !z2) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (this.w != iGift.getId() && z3) {
                                C1645770sou c1645770sou2 = this.u;
                                c1645770sou2.getClass();
                                c1645770sou2.LJJLI("livesdk_minor_reward_toast_show", new LinkedHashMap(), true);
                                this.w = iGift.getId();
                            }
                            C1651970syu.LJIIIZ(state.getShouldShow(), Boolean.valueOf(z3));
                            if (GiftManagerKt.LJIJ(Integer.valueOf(iGift.getType())) == GiftType.STICKER_GIFT) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (this.x && !z2 && z4) {
                                String str2 = this.y;
                                if ((!StringsKt__StringsKt.isBlank(str2)) && str2 != null) {
                                    C1651970syu.LJIIIZ(state.getShowAnchorEffectCloseNotice(), Boolean.TRUE);
                                    C1651970syu.LJIIIZ(state.getAnchorEffectCloseNotice(), str2);
                                    this.u.LJJJJZI(iGift.getId());
                                }
                            } else {
                                C1651970syu.LJIIIZ(state.getShowAnchorEffectCloseNotice(), Boolean.FALSE);
                                C1651970syu.LJIIIZ(state.getAnchorEffectCloseNotice(), "");
                            }
                        } else {
                            return;
                        }
                    }
                    c21102717bK.LIZIZ();
                }
            } finally {
            }
        }
        C21108117cC c21108117cCLIZ3 = c21102717bK.LIZ();
        interfaceC21117017dd = (InterfaceC21117017dd) c21108117cCLIZ3.LIZ(c21108117cCLIZ3.LIZIZ(c21108117cCLIZ3.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(123)), AFLambdaS402S0000000_43.get$arr$(124)).LIZ.invoke();
        if (interfaceC21117017dd != null) {
            abstractC21117617dj = (AbstractC21117617dj) interfaceC21117017dd;
            try {
                Object objLIZJ3 = ((AbstractC21117617dj) interfaceC21117017dd).LIZJ();
                int i3 = ((AbstractC21117617dj) interfaceC21117017dd).c;
                Object obj3 = ((LinkedHashMap) c21102717bK.LIZLLL).get(interfaceC21117017dd);
                if (obj3 == null) {
                    obj3 = 0;
                }
                if (i3 > ((Number) obj3).intValue()) {
                    GiftReceiverViewState.Mode mode = (GiftReceiverViewState.Mode) objLIZJ3;
                    InterfaceC21118517ds<GiftMinorsNoticeState, Boolean> hasReceiverWidget = state.getHasReceiverWidget();
                    GiftReceiverViewState.Mode mode2 = GiftReceiverViewState.Mode.IDLE;
                    if (mode == mode2) {
                        z10 = false;
                    }
                    C1651970syu.LJIIIZ(hasReceiverWidget, Boolean.valueOf(z10));
                    if (mode != mode2) {
                        C1651970syu.LJIIIZ(state.getShouldShow(), Boolean.FALSE);
                    }
                    c21102717bK.LIZIZ();
                }
            } finally {
            }
        }
    }
}
