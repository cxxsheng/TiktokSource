package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.gift.banner.BannerGiftHelperKt;
import com.bytedance.android.livesdk.gift.blindbox.BlindBoxGiftPlugin;
import com.bytedance.android.livesdk.gift.lynxbanner.LynxBannerGiftPlugin;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.GoodsBizItem;
import com.bytedance.android.livesdk.gift.model.IBannerInRoom;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.platform.business.GiftPluginType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.gift.vs.panel.view.VSGiftDialogFragmentNew;
import com.bytedance.android.livesdk.gift.vs.tray.view.VSGiftTrayWidget;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.google.common.collect.ImmutableMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import dagger.internal.Preconditions;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0srd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647460srd implements C07VH, InterfaceC1641350shm {
    public static final C1647470sre i;
    public final Context a;
    public final DataCenter b;
    public final Map<GiftPluginType, InterfaceC1642450sjY> c;
    public final List<C1640510sgQ> d;
    public final List<InterfaceC1648860stt> e;
    public Map<GiftPluginType, InterfaceC1647570sro> f;
    public InterfaceC1647560srn g;
    public InterfaceC1640670sgg h;

    @Override // X.InterfaceC1641350shm
    public final List<InterfaceC1648860stt> LIZ() {
        return this.e;
    }

    @Override // X.InterfaceC1641350shm
    public final Map<GiftPluginType, InterfaceC1642450sjY> LIZJ() {
        return this.c;
    }

    @Override // X.InterfaceC1641350shm
    public final List<C1640510sgQ> LJII() {
        return this.d;
    }

    @Override // X.InterfaceC1641350shm
    public final Context getContext() {
        return this.a;
    }

    static {
        C1647470sre c1647470sreLIZ = C2400151Iqo.LIZ();
        Intrinsics.checkNotNullExpressionValue(c1647470sreLIZ, "create(...)");
        i = c1647470sreLIZ;
    }

    @Override // X.InterfaceC1641350shm
    public final void LIZIZ() {
        Iterator it = ((LinkedHashMap) this.c).entrySet().iterator();
        while (it.hasNext()) {
            ((InterfaceC1642450sjY) ((Map.Entry) it.next()).getValue()).LJIJJ();
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        Iterator it = ((LinkedHashMap) this.c).entrySet().iterator();
        while (it.hasNext()) {
            ((InterfaceC1642450sjY) ((Map.Entry) it.next()).getValue()).onDestroy();
        }
        ((LinkedHashMap) this.c).clear();
        ((ArrayList) this.d).clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        C1647470sre c1647470sre = i;
        c1647470sre.getClass();
        C185F c185fBuilderWithExpectedSize = ImmutableMap.builderWithExpectedSize(13);
        GiftPluginType giftPluginType = GiftPluginType.TYPE_BANNER;
        c1647470sre.LIZ.getClass();
        InterfaceC1647570sro interfaceC1647570sro = new InterfaceC1647570sro() { // from class: X.0sj0
            @Override // X.InterfaceC1647570sro
            public final InterfaceC1642450sjY LIZ(Context context, DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                Intrinsics.checkNotNullParameter(context, "context");
                return new AbstractC1642130sj2(context, dataCenter) { // from class: X.0siz
                    @Override // X.AbstractC1642130sj2, X.InterfaceC1642450sjY
                    public final AbsPanel<?> LJIILLIIL(IGift gift) {
                        Intrinsics.checkNotNullParameter(gift, "gift");
                        if (gift.getItemType() == 2) {
                            IBannerInRoom iBannerInRoom = (IBannerInRoom) ((FlexModel) C21248617yr.LIZLLL(IBannerInRoom.class));
                            iBannerInRoom.setSchemaUrl(gift.getSchemeUrl());
                            iBannerInRoom.setImage(gift.getImage());
                            iBannerInRoom.setText(gift.getName());
                            return new AbsPanel<IBannerInRoom>(iBannerInRoom) { // from class: X.0siy
                                public final IImageModel LJIIIIZZ;

                                @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel
                                public final IImageModel LIZLLL() {
                                    return this.LJIIIIZZ;
                                }

                                @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel
                                public final String LIZ() {
                                    return ((IBannerInRoom) this.LJII).getText();
                                }

                                @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel
                                public final long LIZJ() {
                                    return ((IBannerInRoom) this.LJII).getId();
                                }

                                @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel
                                public final String LJFF() {
                                    return ((IBannerInRoom) this.LJII).getTitle();
                                }

                                {
                                    super(3, iBannerInRoom);
                                    this.LJIIIIZZ = iBannerInRoom.getImage();
                                }
                            };
                        }
                        super.LJIILLIIL(gift);
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, dataCenter);
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
                    public final boolean LJIIIIZZ(AbsPanel<?> bannerPanel, SelectedStatus selectedStatus, Integer num) {
                        Intrinsics.checkNotNullParameter(selectedStatus, "selectedStatus");
                        if (bannerPanel != null && bannerPanel.LIZ == 3) {
                            if (bannerPanel instanceof C1642090siy) {
                                if (selectedStatus == SelectedStatus.LOCATE) {
                                    return true;
                                }
                                Context context2 = getContext();
                                Intrinsics.checkNotNullParameter(bannerPanel, "bannerPanel");
                                T t2 = bannerPanel.LJII;
                                Intrinsics.checkNotNullExpressionValue(t2, "getObj(...)");
                                BannerGiftHelperKt.LIZ(context2, (IBannerInRoom) t2, null);
                            }
                            C1644670sn8.LJFF(new C1644680sn9(0L, 7));
                        }
                        return false;
                    }
                };
            }
        };
        Preconditions.checkNotNullFromProvides(interfaceC1647570sro);
        c185fBuilderWithExpectedSize.LIZIZ(giftPluginType, interfaceC1647570sro);
        GiftPluginType giftPluginType2 = GiftPluginType.TYPE_PROP_POPULAR_CARD;
        c1647470sre.LIZIZ.getClass();
        InterfaceC1647570sro interfaceC1647570sro2 = new InterfaceC1647570sro() { // from class: X.0srj
            @Override // X.InterfaceC1647570sro
            public final InterfaceC1642450sjY LIZ(Context context, DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                Intrinsics.checkNotNullParameter(context, "context");
                return new C1647530srk(context, dataCenter);
            }
        };
        Preconditions.checkNotNullFromProvides(interfaceC1647570sro2);
        c185fBuilderWithExpectedSize.LIZIZ(giftPluginType2, interfaceC1647570sro2);
        GiftPluginType giftPluginType3 = GiftPluginType.TYPE_BLIND_BOX;
        c1647470sre.LIZJ.getClass();
        InterfaceC1647570sro interfaceC1647570sro3 = new InterfaceC1647570sro() { // from class: X.0shf
            @Override // X.InterfaceC1647570sro
            public final InterfaceC1642450sjY LIZ(Context context, DataCenter dataCenter) {
                boolean zIsMediaRoom;
                long id;
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                Intrinsics.checkNotNullParameter(context, "context");
                IRoom iRoom = (IRoom) dataCenter.get("data_room", (String) null);
                if (iRoom != null) {
                    zIsMediaRoom = iRoom.isMediaRoom();
                    id = iRoom.getId();
                } else {
                    zIsMediaRoom = false;
                    id = 0;
                }
                JSONObject jSONObject = new JSONObject();
                C1641230sha.LJFF(jSONObject, "is_enabled", Boolean.TRUE);
                C1641230sha.LJFF(jSONObject, "room_id", Long.valueOf(id));
                C1641230sha.LJFF(jSONObject, "is_media_room", Boolean.valueOf(zIsMediaRoom));
                C1641230sha.LJ("ttlive_blind_box_plugin_status", 0, jSONObject);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ttlive_blind_box_plugin_status");
                sb.append(' ');
                sb.append(jSONObject);
                C21223317um.LIZ("ttlive_blind_box", StringBuilderCache.release(sb));
                return new BlindBoxGiftPlugin(context, dataCenter);
            }
        };
        Preconditions.checkNotNullFromProvides(interfaceC1647570sro3);
        c185fBuilderWithExpectedSize.LIZIZ(giftPluginType3, interfaceC1647570sro3);
        GiftPluginType giftPluginType4 = GiftPluginType.TYPE_FAST_GIFT;
        c1647470sre.LIZLLL.getClass();
        InterfaceC1647570sro interfaceC1647570sro4 = new InterfaceC1647570sro() { // from class: X.0siw
            @Override // X.InterfaceC1647570sro
            public final InterfaceC1642450sjY LIZ(Context context, DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                Intrinsics.checkNotNullParameter(context, "context");
                return new AbstractC1642130sj2(context, dataCenter) { // from class: X.0siv
                    public long e;

                    @Override // X.AbstractC1642130sj2, X.InterfaceC1642450sjY
                    public final void LJIJJ() {
                        super.LJIJJ();
                        if (System.currentTimeMillis() - this.e > PageSessionHandleDelay.DEFAULT) {
                            boolean z = C1641790siU.LIZ;
                            String strLIZ = C1640780sgr.LIZ("ttlive_fast_gift_show_status");
                            C1640980shB c1640980shB = new C1640980shB();
                            c1640980shB.LIZLLL.LIZ(EventModule.LIVE_GIFT);
                            C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZ);
                            c406200FpX.LIZ("status_code", 1);
                            c406200FpX.LIZ("status", 1);
                            InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
                            C1641780siT c1641780siT = c1640980shB.LIZLLL;
                            interfaceC1639920sfT.vi(strLIZ, c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
                        }
                    }

                    @Override // X.AbstractC1642130sj2, X.InterfaceC1642450sjY
                    public final void LIZLLL(Context context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        super.LIZLLL(context2);
                        this.e = System.currentTimeMillis();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, dataCenter);
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        Intrinsics.checkNotNullParameter(context, "context");
                    }
                };
            }
        };
        Preconditions.checkNotNullFromProvides(interfaceC1647570sro4);
        c185fBuilderWithExpectedSize.LIZIZ(giftPluginType4, interfaceC1647570sro4);
        GiftPluginType giftPluginType5 = GiftPluginType.TYPE_GOODS;
        c1647470sre.LJ.getClass();
        InterfaceC1647570sro interfaceC1647570sro5 = new InterfaceC1647570sro() { // from class: X.0spr
            @Override // X.InterfaceC1647570sro
            public final InterfaceC1642450sjY LIZ(Context context, DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                Intrinsics.checkNotNullParameter(context, "context");
                return new AbstractC1642130sj2(context, dataCenter) { // from class: X.0spm
                    public final CompositeDisposable e;

                    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
                    public final boolean LJII(AbsPanel<?> absPanel, int i2, int i3, IBaseUser toUser, boolean z, List<? extends IBaseUser> list, C1644440sml showInfo, C1645690som c1645690som, C1645690som c1645690som2, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo, String str, int i4, String str2, C1645720sop c1645720sop) {
                        Intrinsics.checkNotNullParameter(toUser, "toUser");
                        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
                        return false;
                    }

                    @Override // X.AbstractC1642130sj2, X.InterfaceC1642450sjY
                    public final void onDestroy() {
                        super.onDestroy();
                        this.e.clear();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, dataCenter);
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.e = new CompositeDisposable();
                    }

                    /* JADX WARN: Removed duplicated region for block: B:42:0x00c4  */
                    /* JADX WARN: Removed duplicated region for block: B:44:0x00c8  */
                    /* JADX WARN: Removed duplicated region for block: B:47:0x019b  */
                    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean LJIIIZ(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel<?> r30, int r31, int r32, com.bytedance.android.live.base.model.user.IBaseUser r33, boolean r34, java.util.List<? extends com.bytedance.android.live.base.model.user.IBaseUser> r35, boolean r36, X.C1644440sml r37, final X.C1645690som r38, final X.C1645690som r39, com.bytedance.android.livesdk.gift.model.IGiftBuffInfo r40, com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo r41, java.lang.String r42, java.lang.String r43, X.C1645720sop r44) throws java.lang.NumberFormatException {
                        /*
                            Method dump skipped, instructions count: 426
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1646310spm.LJIIIZ(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel, int, int, com.bytedance.android.live.base.model.user.IBaseUser, boolean, java.util.List, boolean, X.0sml, X.0som, X.0som, com.bytedance.android.livesdk.gift.model.IGiftBuffInfo, com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo, java.lang.String, java.lang.String, X.0sop):boolean");
                    }
                };
            }
        };
        Preconditions.checkNotNullFromProvides(interfaceC1647570sro5);
        c185fBuilderWithExpectedSize.LIZIZ(giftPluginType5, interfaceC1647570sro5);
        GiftPluginType giftPluginType6 = GiftPluginType.TYPE_LYNX_BANNER;
        c1647470sre.LJFF.getClass();
        InterfaceC1647570sro interfaceC1647570sro6 = new InterfaceC1647570sro() { // from class: X.0sj9
            @Override // X.InterfaceC1647570sro
            public final InterfaceC1642450sjY LIZ(Context context, DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxBannerGiftPlugin(context, dataCenter);
            }
        };
        Preconditions.checkNotNullFromProvides(interfaceC1647570sro6);
        c185fBuilderWithExpectedSize.LIZIZ(giftPluginType6, interfaceC1647570sro6);
        GiftPluginType giftPluginType7 = GiftPluginType.TYPE_MSGBOARD_GIFT;
        c1647470sre.LJI.getClass();
        InterfaceC1647570sro interfaceC1647570sro7 = new InterfaceC1647570sro() { // from class: X.0sjI
            @Override // X.InterfaceC1647570sro
            public final InterfaceC1642450sjY LIZ(Context context, DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                Intrinsics.checkNotNullParameter(context, "context");
                return new AbstractC1642130sj2(context, dataCenter) { // from class: X.0sjH
                    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
                    public final boolean LJII(AbsPanel<?> absPanel, int i2, int i3, IBaseUser toUser, boolean z, List<? extends IBaseUser> list, C1644440sml showInfo, C1645690som c1645690som, C1645690som c1645690som2, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo, String str, int i4, String str2, C1645720sop c1645720sop) {
                        Intrinsics.checkNotNullParameter(toUser, "toUser");
                        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
                        return false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, dataCenter);
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
                    public final boolean LJIIIZ(AbsPanel<?> absPanel, int i2, int i3, IBaseUser toUser, boolean z, List<? extends IBaseUser> list, boolean z2, C1644440sml showInfo, C1645690som c1645690som, C1645690som c1645690som2, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo, String str, String str2, C1645720sop c1645720sop) {
                        IGift iGift;
                        InterfaceC671010QDo interfaceC671010QDoLLIIZ;
                        C670990QDm c670990QDmLJJIII;
                        Boolean bool;
                        Intrinsics.checkNotNullParameter(toUser, "toUser");
                        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
                        if (absPanel == null || !C1649690svE.LIZJ(absPanel)) {
                            return false;
                        }
                        DataCenter dataCenter2 = this.c;
                        if (dataCenter2 != null && (bool = (Boolean) dataCenter2.get("data_is_portrait", (String) Boolean.TRUE)) != null && !bool.booleanValue()) {
                            RxBus.LIZJ().LIZ(new C1139804Rd(1, "source_for_live_recharge"));
                        }
                        Context context2 = getContext();
                        T t2 = absPanel.LJII;
                        List<Integer> list2 = null;
                        if ((t2 instanceof IGift) && (iGift = (IGift) t2) != null) {
                            String str3 = (String) C1486760ogR.LIZIZ.getValue(null, C1486760ogR.LIZ[0]);
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            if (iGift.getGiftMsgBoard() != null) {
                                linkedHashMap.put("gift_id", String.valueOf(iGift.getId()));
                            }
                            linkedHashMap.put("live_type", ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getLiveTypeForLog());
                            linkedHashMap.put("to_user_id", toUser.getIdString());
                            linkedHashMap.put("function_type", ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getCurrentFunctionType());
                            InterfaceC15980067j.LJJLIL.getClass();
                            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                            if (interfaceC1642330sjM != null && (interfaceC671010QDoLLIIZ = interfaceC1642330sjM.LLIIZ()) != null && (c670990QDmLJJIII = interfaceC671010QDoLLIIZ.LJJIII()) != null) {
                                list2 = c670990QDmLJJIII.LIZ.LIZIZ;
                            }
                            InterfaceC20938116ps interfaceC20938116ps = (InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class);
                            if (list2 != null && interfaceC20938116ps.a90(list2)) {
                                linkedHashMap.put("seat_fit_status", "on");
                            } else {
                                linkedHashMap.put("seat_fit_status", "off");
                            }
                            String strLIZIZ = C1636420sZp.LIZIZ(str3, linkedHashMap);
                            if (context2 != null) {
                                ((InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class)).S(context2, strLIZIZ);
                            }
                        }
                        C1644670sn8.LJFF(new C1644680sn9(0L, 6));
                        return true;
                    }
                };
            }
        };
        Preconditions.checkNotNullFromProvides(interfaceC1647570sro7);
        c185fBuilderWithExpectedSize.LIZIZ(giftPluginType7, interfaceC1647570sro7);
        c185fBuilderWithExpectedSize.LIZIZ(GiftPluginType.TYPE_DEFAULT_BANNER, C1647480srf.LIZJ(c1647470sre.LJII));
        GiftPluginType giftPluginType8 = GiftPluginType.TYPE_PERIOD_CARD;
        c1647470sre.LJIIIIZZ.getClass();
        InterfaceC1647570sro interfaceC1647570sro8 = new InterfaceC1647570sro() { // from class: X.0sjK
            @Override // X.InterfaceC1647570sro
            public final InterfaceC1642450sjY LIZ(Context context, DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                Intrinsics.checkNotNullParameter(context, "context");
                return new AbstractC1642130sj2(context, dataCenter) { // from class: X.0sjJ
                    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
                    public final boolean LJIIIIZZ(AbsPanel<?> absPanel, SelectedStatus selectedStatus, Integer num) {
                        Intrinsics.checkNotNullParameter(selectedStatus, "selectedStatus");
                        return false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, dataCenter);
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        Intrinsics.checkNotNullParameter(context, "context");
                    }
                };
            }
        };
        Preconditions.checkNotNullFromProvides(interfaceC1647570sro8);
        c185fBuilderWithExpectedSize.LIZIZ(giftPluginType8, interfaceC1647570sro8);
        GiftPluginType giftPluginType9 = GiftPluginType.TYPE_PK_PROP;
        c1647470sre.LJIIIZ.getClass();
        InterfaceC1647570sro interfaceC1647570sro9 = new InterfaceC1647570sro() { // from class: X.0srg
            @Override // X.InterfaceC1647570sro
            public final InterfaceC1642450sjY LIZ(final Context context, final DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                Intrinsics.checkNotNullParameter(context, "context");
                return new AbstractC1642130sj2(context, dataCenter) { // from class: X.0srh
                    public final Context e;

                    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
                    public final boolean LJII(AbsPanel<?> absPanel, int i2, int i3, IBaseUser toUser, boolean z, List<? extends IBaseUser> list, C1644440sml showInfo, C1645690som c1645690som, C1645690som c1645690som2, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo, String str, int i4, String str2, C1645720sop c1645720sop) {
                        Intrinsics.checkNotNullParameter(toUser, "toUser");
                        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
                        return false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, dataCenter);
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.e = context;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:21:0x007d  */
                    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean LJIIIZ(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel<?> r15, int r16, int r17, com.bytedance.android.live.base.model.user.IBaseUser r18, boolean r19, java.util.List<? extends com.bytedance.android.live.base.model.user.IBaseUser> r20, boolean r21, X.C1644440sml r22, X.C1645690som r23, X.C1645690som r24, com.bytedance.android.livesdk.gift.model.IGiftBuffInfo r25, com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo r26, java.lang.String r27, java.lang.String r28, X.C1645720sop r29) {
                        /*
                            Method dump skipped, instructions count: 353
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1647500srh.LJIIIZ(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel, int, int, com.bytedance.android.live.base.model.user.IBaseUser, boolean, java.util.List, boolean, X.0sml, X.0som, X.0som, com.bytedance.android.livesdk.gift.model.IGiftBuffInfo, com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo, java.lang.String, java.lang.String, X.0sop):boolean");
                    }
                };
            }
        };
        Preconditions.checkNotNullFromProvides(interfaceC1647570sro9);
        c185fBuilderWithExpectedSize.LIZIZ(giftPluginType9, interfaceC1647570sro9);
        GiftPluginType giftPluginType10 = GiftPluginType.TYPE_POPULAR_BOX;
        c1647470sre.LJIIJ.getClass();
        InterfaceC1647570sro interfaceC1647570sro10 = new InterfaceC1647570sro() { // from class: X.0sps
            @Override // X.InterfaceC1647570sro
            public final InterfaceC1642450sjY LIZ(Context context, DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                Intrinsics.checkNotNullParameter(context, "context");
                return new AbstractC1642130sj2(context, dataCenter) { // from class: X.0spn
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, dataCenter);
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
                    public final boolean LJIIIIZZ(AbsPanel<?> absPanel, SelectedStatus selectedStatus, Integer num) {
                        Object obj;
                        Object obj2;
                        C2521909ni c2521909ni;
                        Intrinsics.checkNotNullParameter(selectedStatus, "selectedStatus");
                        String str = null;
                        if (absPanel != null) {
                            obj = absPanel.LJII;
                        } else {
                            obj = null;
                        }
                        boolean z = false;
                        if (obj instanceof IGift) {
                            if (absPanel != null) {
                                obj2 = absPanel.LJII;
                            } else {
                                obj2 = null;
                            }
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
                            IGift iGift = (IGift) obj2;
                            if (iGift.getBizType() == 2) {
                                GoodsBizItem goodsBizItem = iGift.getGoodsBizItem();
                                if (goodsBizItem != null && (c2521909ni = goodsBizItem.c) != null) {
                                    str = c2521909ni.b;
                                }
                                Context context2 = getContext();
                                if (context2 != null && !StringUtils.isEmpty(str)) {
                                    if (selectedStatus == SelectedStatus.LOCATE) {
                                        z = true;
                                    }
                                    if (str != null && !z) {
                                        ((InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class)).S(context2, str);
                                    }
                                }
                                return true;
                            }
                        }
                        return false;
                    }
                };
            }
        };
        Preconditions.checkNotNullFromProvides(interfaceC1647570sro10);
        c185fBuilderWithExpectedSize.LIZIZ(giftPluginType10, interfaceC1647570sro10);
        GiftPluginType giftPluginType11 = GiftPluginType.TYPE_RECHARGE_COUPON;
        c1647470sre.LJIIJJI.getClass();
        InterfaceC1647570sro interfaceC1647570sro11 = new InterfaceC1647570sro() { // from class: X.0srl
            @Override // X.InterfaceC1647570sro
            public final InterfaceC1642450sjY LIZ(final Context context, final DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                Intrinsics.checkNotNullParameter(context, "context");
                return new AbstractC1642130sj2(context, dataCenter) { // from class: X.0srm
                    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
                    public final boolean LJII(AbsPanel<?> absPanel, int i2, int i3, IBaseUser toUser, boolean z, List<? extends IBaseUser> list, C1644440sml showInfo, C1645690som c1645690som, C1645690som c1645690som2, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo, String str, int i4, String str2, C1645720sop c1645720sop) {
                        Intrinsics.checkNotNullParameter(toUser, "toUser");
                        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
                        return false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, dataCenter);
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
                    public final boolean LJIIIZ(AbsPanel<?> absPanel, int i2, int i3, IBaseUser toUser, boolean z, List<? extends IBaseUser> list, boolean z2, C1644440sml showInfo, C1645690som c1645690som, C1645690som c1645690som2, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo, String str, String str2, C1645720sop c1645720sop) {
                        Intrinsics.checkNotNullParameter(toUser, "toUser");
                        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
                        if (absPanel != null && absPanel.LIZ == 18) {
                            T t2 = absPanel.LJII;
                            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IProp");
                            String refId = ((IProp) t2).getRefId();
                            Context context2 = getContext();
                            if (context2 != null) {
                                ((IRechargeService) C1486800ogV.LIZ(IRechargeService.class)).showRechargeDialogFragment(context2, new C21155217jn(true, "storage_prop", null, 0L, false, 0, 0, null, null, null, null, null, refId, 16380), (InterfaceC21151817jF) null);
                                return true;
                            }
                        }
                        return false;
                    }
                };
            }
        };
        Preconditions.checkNotNullFromProvides(interfaceC1647570sro11);
        c185fBuilderWithExpectedSize.LIZIZ(giftPluginType11, interfaceC1647570sro11);
        GiftPluginType giftPluginType12 = GiftPluginType.TYPE_RED_PACKET;
        c1647470sre.LJIIL.getClass();
        InterfaceC1647570sro interfaceC1647570sro12 = new InterfaceC1647570sro() { // from class: X.0sjE
            @Override // X.InterfaceC1647570sro
            public final InterfaceC1642450sjY LIZ(Context context, DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                Intrinsics.checkNotNullParameter(context, "context");
                return new AbstractC1642130sj2(context, dataCenter) { // from class: X.0sjD
                    @Override // X.AbstractC1642130sj2, X.InterfaceC1642450sjY
                    public final AbsPanel<?> LJIILLIIL(final IGift gift) {
                        Intrinsics.checkNotNullParameter(gift, "gift");
                        if (gift.getType() == 3) {
                            return new C1648840str(gift) { // from class: X.0sjF
                                @Override // X.C1648840str, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel
                                public final String LJFF() {
                                    return LIZ();
                                }
                            };
                        }
                        super.LJIILLIIL(gift);
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, dataCenter);
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
                    public final boolean LJIIIIZZ(AbsPanel<?> absPanel, SelectedStatus selectedStatus, Integer num) {
                        long j;
                        InterfaceC1162204Zt<C1642320sjL> interfaceC1162204ZtWl1;
                        C1642320sjL value;
                        InterfaceC1647770ss8 interfaceC1647770ss8;
                        String idStr;
                        InterfaceC1162704Zy<Bundle> interfaceC1162704ZyNl1;
                        Bundle value2;
                        long forbiddenBeforeEnd;
                        Intrinsics.checkNotNullParameter(selectedStatus, "selectedStatus");
                        if (absPanel == null || absPanel.LIZ != 5) {
                            return false;
                        }
                        if (!GiftUtilsKt.LJIILLIIL() && selectedStatus != SelectedStatus.LOCATE) {
                            Boolean bool = (Boolean) this.c.get("data_is_anchor", (String) Boolean.FALSE);
                            String string = null;
                            IRoom iRoom = (IRoom) this.c.get("data_room", (String) null);
                            InterfaceC1642270sjG interfaceC1642270sjG = (InterfaceC1642270sjG) C658270Pl8.LIZ(InterfaceC1642270sjG.class);
                            if (bool.booleanValue() && interfaceC1642270sjG != null && interfaceC1642270sjG.willNext(iRoom)) {
                                InterfaceC15980067j.LJJLIL.getClass();
                                InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                                if (interfaceC1642330sjM != null) {
                                    forbiddenBeforeEnd = interfaceC1642330sjM.getForbiddenBeforeEnd();
                                } else {
                                    forbiddenBeforeEnd = 300;
                                }
                                C21198317qk.LIZIZ(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a644, Long.valueOf(forbiddenBeforeEnd / 60)), 0);
                            } else {
                                GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                                if (giftContextLIZIZ != null && (interfaceC1162704ZyNl1 = giftContextLIZIZ.nl1()) != null && (value2 = interfaceC1162704ZyNl1.getValue()) != null) {
                                    string = value2.getString("gift_show_from");
                                }
                                if (TextUtils.equals("icon_feed", string) && (interfaceC1647770ss8 = (InterfaceC1647770ss8) C658270Pl8.LIZ(InterfaceC1647770ss8.class)) != null) {
                                    if (iRoom == null || (idStr = iRoom.getIdStr()) == null) {
                                        idStr = "";
                                    }
                                    interfaceC1647770ss8.showInteractionAndEnterRoom(idStr);
                                }
                                RxBus.LIZJ().LIZ(new C1588280rKB(0));
                            }
                        }
                        C1148580fsz c1148580fsz = new C1148580fsz();
                        new C1148680ft9(c1148580fsz.LIZ).LIZ("drawer_page", ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).jk());
                        C20936016pX c20936016pX = new C20936016pX();
                        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                        c20936016pX.LIZIZ(LogCommon.ROOM);
                        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                        ScopeManager.LIZ.getClass();
                        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                        if (objLJFF != null) {
                            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_redpackage_entrance_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                            GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
                            if (giftContextLIZIZ2 != null && (interfaceC1162204ZtWl1 = giftContextLIZIZ2.wl1()) != null && (value = interfaceC1162204ZtWl1.getValue()) != null) {
                                j = value.LIZ;
                            } else {
                                j = 0;
                            }
                            C1644670sn8.LJFF(new C1647740ss5(new LocateGiftInfo(0, j, "寻找礼物失败啦～重新打开礼物栏试试", 0, false, 0, true, false, "", "", -1, "", -1L)));
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                    }
                };
            }
        };
        Preconditions.checkNotNullFromProvides(interfaceC1647570sro12);
        c185fBuilderWithExpectedSize.LIZIZ(giftPluginType12, interfaceC1647570sro12);
        this.f = c185fBuilderWithExpectedSize.LIZ();
        c1647470sre.LJIILIIL.getClass();
        InterfaceC1647560srn interfaceC1647560srn = new InterfaceC1647560srn() { // from class: X.0srx
            @Override // X.InterfaceC1647560srn
            public final VSGiftDialogFragmentNew LIZ(Context outerContext, LocateGiftInfo locateGiftInfo, C1647940ssP c1647940ssP, DataCenter dataCenter) {
                boolean zBooleanValue;
                Boolean bool;
                Intrinsics.checkNotNullParameter(outerContext, "outerContext");
                if (GiftUtilsKt.LJIILLIIL()) {
                    VSGiftDialogFragmentNew vSGiftDialogFragmentNew = new VSGiftDialogFragmentNew();
                    vSGiftDialogFragmentNew.setOuterContext(outerContext);
                    if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    vSGiftDialogFragmentNew.setAnchor(zBooleanValue);
                    vSGiftDialogFragmentNew.setDataCenter(dataCenter);
                    vSGiftDialogFragmentNew.setViewModel(c1647940ssP);
                    vSGiftDialogFragmentNew.setLocateGiftInfo(locateGiftInfo);
                    return vSGiftDialogFragmentNew;
                }
                return null;
            }
        };
        Preconditions.checkNotNullFromProvides(interfaceC1647560srn);
        this.g = interfaceC1647560srn;
        c1647470sre.LJIILIIL.getClass();
        InterfaceC1640670sgg interfaceC1640670sgg = new InterfaceC1640670sgg() { // from class: X.0sgf
            @Override // X.InterfaceC1640670sgg
            public final VSGiftTrayWidget LIZ(DataCenter dataCenter) {
                if (GiftUtilsKt.LJIILL()) {
                    return new VSGiftTrayWidget();
                }
                return null;
            }
        };
        Preconditions.checkNotNullFromProvides(interfaceC1640670sgg);
        this.h = interfaceC1640670sgg;
        ((ArrayList) this.d).clear();
        ((ArrayList) this.e).clear();
        Iterator it = ((LinkedHashMap) this.c).entrySet().iterator();
        while (it.hasNext()) {
            ((InterfaceC1642450sjY) ((Map.Entry) it.next()).getValue()).onDestroy();
        }
        Map<GiftPluginType, InterfaceC1647570sro> map = this.f;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pluginFactoryMap");
            map = null;
        }
        Iterator<T> it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            LJIIIIZZ(((InterfaceC1647570sro) entry.getValue()).LIZ(this.a, this.b), (GiftPluginType) entry.getKey(), this.a);
        }
    }

    @Override // X.InterfaceC1641350shm
    public final InterfaceC1640540sgT LIZLLL(DataCenter dataCenter) {
        InterfaceC1640670sgg interfaceC1640670sgg = this.h;
        if (interfaceC1640670sgg != null) {
            return interfaceC1640670sgg.LIZ(dataCenter);
        }
        return null;
    }

    public C1647460srd(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = context;
        this.b = dataCenter;
        this.c = new LinkedHashMap();
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    public final void LJIIIIZZ(InterfaceC1642450sjY interfaceC1642450sjY, GiftPluginType giftPluginType, Context context) {
        interfaceC1642450sjY.LIZLLL(context);
        this.c.put(giftPluginType, interfaceC1642450sjY);
        interfaceC1642450sjY.LJIILIIL();
        if (interfaceC1642450sjY instanceof InterfaceC1648860stt) {
            ((ArrayList) this.e).add(interfaceC1642450sjY);
        }
    }

    @Override // X.InterfaceC1641350shm
    public final LiveDialogFragment LJFF(Context context, LocateGiftInfo locateGiftInfo, C1647940ssP c1647940ssP, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1647560srn interfaceC1647560srn = this.g;
        if (interfaceC1647560srn != null) {
            return interfaceC1647560srn.LIZ(context, locateGiftInfo, c1647940ssP, dataCenter);
        }
        return null;
    }
}
