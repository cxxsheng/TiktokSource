package X;

import Y.ARunnableS76S0300000_3;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.commerce.DouPlusEntry;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.config.setting.ToolbarDynamicConfig;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.AnchorMainPostOptUtils;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.live.room.api.IReportService;
import com.bytedance.android.live.room.api.userinfo.event.ReportConstant$BusinessSource;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.castscreen.views.bytecast.CastFeedBackBehavior;
import com.bytedance.android.livesdk.castscreen.views.bytecast.CastRefreshBehavior;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.ui.PlaySettingDialog;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.GuardBoxBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarAudioCommentBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarGroupPurchaseAudienceBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarGroupPurchaseWidgetBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarLiteCommerceBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarTransformWidgetBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarVrModeBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.welfare.ToolbarAudienceWelfareBehavior;
import com.bytedance.android.livesdk.config.LIVE_LINK_GUEST_CLEAN_SCREEN_OPTIMIZE;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.selectedmessage.SelectedMsgABHelper;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.ReportPkParamLog;
import com.bytedance.android.livesdk.message.model.TempStateAreaReachMessage;
import com.bytedance.android.livesdk.model.DislikeConfigUtils;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import com.bytedance.android.livesdk.utils.landscape.LandscapeNewStyleUtils;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.model.ReportConfig;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.077E, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C077E implements InterfaceC1795706ts {
    @Override // X.InterfaceC1795706ts
    public final /* synthetic */ void LIZJ() {
    }

    public static void LJI(List list) {
        Integer value = LiveInfraSettingKeys.LIVE_TOOLBAR_ORDER_STYLE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        int iIntValue = value.intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                LJII(ToolbarButton.MORE, list);
                LJIIIIZZ(ToolbarButton.GIFT, list);
                return;
            }
            return;
        }
        LJII(ToolbarButton.GIFT, list);
        LJIIIIZZ(ToolbarButton.MORE, list);
        if (1 > list.size() - 1) {
            return;
        }
        Collections.reverse(list.subList(1, list.size() - 1));
    }

    public static boolean LJIIJ(DataCenter dataCenter) {
        Room room;
        if (dataCenter == null || !((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin() || (room = (Room) dataCenter.get("data_room")) == null || room.getOwner() == null || room.getOwner().getSecret() == 1) {
            return false;
        }
        if (room.getRoomAuthStatus() != null && !room.getRoomAuthStatus().isEnableDouPlus()) {
            return false;
        }
        return true;
    }

    public static void LJII(ToolbarButton toolbarButton, List list) {
        if (list.remove(toolbarButton)) {
            list.add(0, toolbarButton);
        }
    }

    public static void LJIIIIZZ(ToolbarButton toolbarButton, List list) {
        if (list.remove(toolbarButton)) {
            list.add(list.size(), toolbarButton);
        }
    }

    public static boolean LJIIIZ(Room room, DataCenter dataCenter) {
        if (room == null || dataCenter == null) {
            return false;
        }
        Boolean bool = Boolean.FALSE;
        if (((Boolean) dataCenter.get("cmd_commerce_ad_show", (String) bool)).booleanValue()) {
            return true;
        }
        if ((!room.hasCommerceGoods() && (room.getOwner() == null || !room.getOwner().isWithCommercePermission())) || !((Boolean) dataCenter.get("DATA_COMMERCE_COMPAT_AUDIENCE_BTN_ATTACH", (String) bool)).booleanValue() || C917970Zt2.LJ.getValue().intValue() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1795706ts
    public final void LJ(List<ExtendedToolbarButton> list, boolean z) {
        if (AnonymousClass0799.LIZ.getValue().booleanValue() && z) {
            if (C917970Zt2.LJ.getValue().intValue() == 2) {
                ExtendedToolbarButton extendedToolbarButtonExtended = ToolbarButton.INTERACTION_MORE.extended();
                extendedToolbarButtonExtended.c = TempStateAreaReachMessage.ELEM_TYPE.INTERACTION_MORE.type;
                ((ArrayList) list).add(extendedToolbarButtonExtended);
            }
            ExtendedToolbarButton extendedToolbarButtonExtended2 = ToolbarButton.KTV_GROUP.extended();
            extendedToolbarButtonExtended2.c = TempStateAreaReachMessage.ELEM_TYPE.KTV_GROUP.type;
            ((ArrayList) list).add(extendedToolbarButtonExtended2);
        }
    }

    @Override // X.InterfaceC1795706ts
    public final void LIZ(DataCenter dataCenter, List list) {
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(ToolbarButton.CAST_REFRESH);
        arrayList.add(ToolbarButton.CAST_FEED_BACK);
        arrayList.add(ToolbarButton.CHAT_CHANNEL_LANDSCAPE);
        arrayList.add(ToolbarButton.ROOM_CHANNEL_LANDSCAPE);
        arrayList.add(ToolbarButton.SWITCH_VIDEO_QUALITY);
        if (!LandscapeNewStyleUtils.LIZIZ()) {
            arrayList.add(ToolbarButton.BLOCK);
        }
        arrayList.add(ToolbarButton.RECORD_LANDSCAPE);
        arrayList.add(ToolbarButton.RECORD_COMBINE);
        Room room = (Room) dataCenter.get("data_room");
        if (!LandscapeNewStyleUtils.LIZIZ() && room != null && room.isMediaRoom()) {
            arrayList.add(ToolbarButton.BLOCK_MEDIA);
        }
        if (C06DG.LIZ.LIZ()) {
            Boolean value = C1616606En.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (value.booleanValue()) {
                arrayList.add(ToolbarButton.PAD_AND_PC_PLAY_LANDSCAPE);
            } else if (!VrUtils.LIZJ(dataCenter)) {
                arrayList.add(ToolbarButton.GAME_CAST_SCREEN);
            }
            if (C1646206Px.LIZ(room)) {
                ToolbarButton toolbarButton = ToolbarButton.SHARE;
                if (!arrayList.contains(toolbarButton)) {
                    arrayList.add(toolbarButton);
                }
            }
        } else {
            if (C1646206Px.LIZ(room)) {
                ToolbarButton toolbarButton2 = ToolbarButton.SHARE;
                if (!arrayList.contains(toolbarButton2)) {
                    arrayList.add(toolbarButton2);
                }
            }
            Boolean value2 = C1616606En.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            if (value2.booleanValue()) {
                arrayList.add(ToolbarButton.PAD_AND_PC_PLAY_LANDSCAPE);
            } else if (!VrUtils.LIZJ(dataCenter)) {
                arrayList.add(ToolbarButton.GAME_CAST_SCREEN);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        LJFF(dataCenter, arrayList2);
        if (arrayList2.size() > 0) {
            arrayList.add(ToolbarButton.MORE);
        } else {
            arrayList.add(ToolbarButton.AUDIENCE_RECORD);
        }
        if (!LandscapeNewStyleUtils.LIZIZ() && !LandscapeNewStyleUtils.isNewLandscapeInMedia(dataCenter)) {
            arrayList.add(ToolbarButton.SWITCH_SCREEN_ORIENTATION);
        }
    }

    @Override // X.InterfaceC1795706ts
    public final List LIZIZ(final Context context, final DataCenter dataCenter) {
        C078W c078w;
        AnonymousClass0784 anonymousClass0784Yd;
        IHostCommerceServiceLive iHostCommerceServiceLiveLIZJ;
        ArrayList arrayList = new ArrayList();
        final boolean zBooleanValue = ((Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue();
        final boolean zIsNeedDouPlusEntry = ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).isNeedDouPlusEntry();
        final Room room = (Room) dataCenter.get("data_room", (String) null);
        new SSettingKey<C1646570sqC>() { // from class: X.0sqB
            {
                new C1646570sqC().LIZ();
                new C1646570sqC().LIZ();
            }
        }.getValue();
        C078V c078vLJFF = C1673506aA.LJFF();
        if (zBooleanValue) {
            ToolbarButton toolbarButton = ToolbarButton.BROADCAST_EFFECT;
            c078vLJFF.LIZJ(C1800806uh.LIZ(toolbarButton), toolbarButton);
        }
        if (WidgetFrameworkOptHelper.LIZ()) {
            if (room != null && !ToolbarDynamicConfig.isV1Open()) {
                arrayList.add(new ARunnableS76S0300000_3(context, c078vLJFF, dataCenter, 2));
            }
            if (!NewCommonSlotOpt.LIZIZ()) {
                arrayList.add(new ARunnableS76S0300000_3(this, context, c078vLJFF, 3));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Runnable runnable = (Runnable) it.next();
                if (WidgetFrameworkOptHelper.LIZIZ()) {
                    GlobalHandler.LIZLLL(runnable);
                } else {
                    GlobalHandler.post(CMCIdentifyGen.genRoomIdentify(dataCenter), runnable);
                }
            }
        } else {
            if (room != null && !ToolbarDynamicConfig.isV1Open()) {
                c078vLJFF.LIZJ(new C1862007Ax(context, dataCenter), ToolbarButton.MORE);
            }
            if (!NewCommonSlotOpt.LIZIZ()) {
                c078vLJFF.LIZJ(new ToolbarGroupPurchaseAudienceBehavior(context), ToolbarButton.GROUP_PURCHASE_AUDIENCE);
            }
        }
        if (!zBooleanValue || !C06HC.LIZ.getValue().booleanValue()) {
            c078vLJFF.LIZJ(new C06P1(), ToolbarButton.CLOSE_ROOM);
        }
        final LiveMode liveMode = (LiveMode) dataCenter.get("data_live_mode");
        if (!NewCommonSlotOpt.LIZIZ()) {
            if (C277080Aml.LJIIIIZZ(liveMode)) {
                c078vLJFF.LIZJ(new ToolbarTransformWidgetBehavior(context, dataCenter, false), ToolbarButton.TRANSFORM_WIDGET);
            }
            if (AnonymousClass0786.LIZ(liveMode)) {
                c078vLJFF.LIZIZ(ToolbarButton.GROUP_PURCHASE.extended(), new ToolbarGroupPurchaseWidgetBehavior(false));
            }
        }
        if (!NewCommonSlotOpt.LIZIZ() && ServiceManager.getService(InterfaceC18559078o.class) != null) {
            c078vLJFF.LIZJ(((InterfaceC18559078o) ServiceManager.getService(InterfaceC18559078o.class)).toolbarBehaviorProvider().LIZ(context, dataCenter), ToolbarButton.TICKET_SALE);
        }
        if (LiveFlavorUtils.isDylite && ((iHostCommerceServiceLiveLIZJ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZJ()) == null || !iHostCommerceServiceLiveLIZJ.enableFullLiveCommerce())) {
            c078vLJFF.LIZJ(new ToolbarLiteCommerceBehavior(), ToolbarButton.COMMERCE);
        }
        if (C06TQ.LIZ().booleanValue() && !zBooleanValue && !NewCommonSlotOpt.LIZIZ()) {
            c078vLJFF.LIZIZ(ToolbarButton.WELFARE.extended(), new ToolbarAudienceWelfareBehavior());
        }
        AnchorMainPostOptUtils.post("InteractGameBehavior", new ARunnableS76S0300000_3(context, c078vLJFF, dataCenter, 4));
        c078vLJFF.LIZIZ(ToolbarButton.GAME_EXIT.extended(), new C1644706Pi(dataCenter));
        c078vLJFF.LIZJ(new C06PN(), ToolbarButton.DOUYIN_CLOSE);
        c078vLJFF.LIZJ(new C078W() { // from class: X.06P6
            public boolean a = true;
            public View b;

            @Override // X.C078W
            public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
            }

            @Override // X.C078W
            public final void j0(View view, DataCenter dataCenter2) {
            }

            @Override // X.C078W
            public final /* synthetic */ void onDialogClose() {
                IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
            }

            @Override // X.C078W
            public final /* synthetic */ void onHide(boolean z) {
                IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
            }

            @Override // X.C078W
            public final /* synthetic */ RedDot q() {
                return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
            }

            @Override // X.C078W
            public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
                IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
            }

            @Override // X.C078W
            public final /* synthetic */ void ry(ToolbarButton toolbarButton2) {
                IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton2);
            }

            @Override // X.C078W
            public final /* synthetic */ void setAlpha(float f) {
                IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
            }

            @Override // X.C078W
            public final /* synthetic */ boolean showRedDot() {
                return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C06P6.class.getName());
                    LIZ(this, view);
                }
            }

            @Override // X.C078W
            public final void LLLLLLIL(View view, DataCenter dataCenter2) {
                int i;
                boolean zBooleanValue2 = LivePluginProperties.OFFICIAL_GIFT_ENABLE.LIZ().booleanValue();
                this.a = zBooleanValue2;
                this.b = view;
                if (zBooleanValue2) {
                    view.setBackgroundResource(R.drawable.__res_0x7f0866f0);
                } else {
                    view.setBackgroundResource(R.drawable.__res_0x7f0866ef);
                }
                RxBus rxBusLIZJ = RxBus.LIZJ();
                if (this.a) {
                    i = 4;
                } else {
                    i = 3;
                }
                rxBusLIZJ.LIZ(new C1139804Rd(i));
            }

            public static void LIZ(C06P6 c06p6, View view) {
                int i;
                String simpleName;
                boolean z = !c06p6.a;
                c06p6.a = z;
                if (z) {
                    c06p6.b.setBackgroundResource(R.drawable.__res_0x7f0866f0);
                    ToastUtil.centerToast(R.string.__res_0x7f119942);
                } else {
                    c06p6.b.setBackgroundResource(R.drawable.__res_0x7f0866ef);
                    ToastUtil.centerToast(R.string.__res_0x7f119941);
                }
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.OFFICIAL_GIFT_ENABLE;
                Boolean boolValueOf = Boolean.valueOf(c06p6.a);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, boolValueOf);
                RxBus rxBusLIZJ = RxBus.LIZJ();
                if (c06p6.a) {
                    i = 4;
                } else {
                    i = 3;
                }
                rxBusLIZJ.LIZ(new C1139804Rd(i));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c06p6.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarDouyinEffectBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarDouyinEffectBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }, ToolbarButton.DOUYIN_OFFICIAL_EFFECT);
        c078vLJFF.LIZJ(new C1804406vH(false), ToolbarButton.MANAGE_UNFOLD);
        ((Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue();
        RoomContext roomContextXo1 = RoomContext.xo1(dataCenter);
        final C06RT c06rtLIZJ = C1673506aA.LIZJ();
        if (WidgetFrameworkOptHelper.LIZ()) {
            Runnable runnable2 = new Runnable() { // from class: X.077H
                @Override // java.lang.Runnable
                public final void run() {
                    C078W c078w2;
                    boolean z = zBooleanValue;
                    C06RT c06rt = c06rtLIZJ;
                    if (ServiceManager.getService(IInteractGameService.class) != null && !z && (c078w2 = (C078W) ((IInteractGameService) ServiceManager.getService(IInteractGameService.class)).createOpenToolbarEntBehavior()) != null) {
                        c06rt.LIZIZ(ToolbarButton.OPEN_PLATFORM_LYNX_GAME.extended(), c078w2);
                    }
                }
            };
            arrayList.add(runnable2);
            if (WidgetFrameworkOptHelper.LIZIZ()) {
                GlobalHandler.LIZLLL(runnable2);
            } else {
                GlobalHandler.post(CMCIdentifyGen.genRoomIdentify(dataCenter), runnable2);
            }
        } else if (ServiceManager.getService(IInteractGameService.class) != null && !zBooleanValue && (c078w = (C078W) ((IInteractGameService) ServiceManager.getService(IInteractGameService.class)).createOpenToolbarEntBehavior()) != null) {
            c06rtLIZJ.LIZIZ(ToolbarButton.OPEN_PLATFORM_LYNX_GAME.extended(), c078w);
        }
        new Runnable() { // from class: X.06uf
            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                String secUid;
                C077E c077e = this.a;
                C06RT c06rt = c06rtLIZJ;
                Context context2 = context;
                boolean z2 = zBooleanValue;
                Room room2 = room;
                DataCenter dataCenter2 = dataCenter;
                boolean z3 = zIsNeedDouPlusEntry;
                LiveMode liveMode2 = liveMode;
                c077e.getClass();
                C1673506aA.LIZLLL().LIZJ(new CastFeedBackBehavior(), ToolbarButton.CAST_FEED_BACK);
                C1673506aA.LIZLLL().LIZJ(new CastRefreshBehavior(), ToolbarButton.CAST_REFRESH);
                c06rt.LIZJ(new C1803606v9(), ToolbarButton.COMMENT);
                c06rt.LIZJ(new ToolbarAudioCommentBehavior(context2), ToolbarButton.AUDIO_COMMENT);
                if (z2) {
                    ToolbarButton toolbarButton2 = ToolbarButton.VIDEO_PLAY;
                    c06rt.LIZJ(C1800806uh.LIZ(toolbarButton2), toolbarButton2);
                }
                c06rt.LIZJ(new C1804406vH(true), ToolbarButton.MANAGE);
                if (z2) {
                    if (!room2.isMediaRoom()) {
                        c06rt.LIZJ(new GuardBoxBehavior(context2), ToolbarButton.GUARD_BOX);
                    }
                    c06rt.LIZJ(new C078W() { // from class: X.06PK
                        @Override // X.C078W
                        public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void LLLLLLIL(View view, DataCenter dataCenter3) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter3);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void j0(View view, DataCenter dataCenter3) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter3);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void onDialogClose() {
                            IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void onHide(boolean z4) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z4);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ RedDot q() {
                            return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void ry(ToolbarButton toolbarButton3) {
                            IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton3);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void setAlpha(float f) {
                            IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
                        }

                        @Override // X.C078W
                        public final boolean showRedDot() {
                            Boolean previewToolbarDotInfo = ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).getPreviewToolbarDotInfo("SHOW_QUALIFICATION", 2);
                            Intrinsics.checkNotNullExpressionValue(previewToolbarDotInfo, "getPreviewToolbarDotInfo(...)");
                            return previewToolbarDotInfo.booleanValue();
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, C06PK.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(C06PK c06pk, View v) {
                            c06pk.getClass();
                            Intrinsics.checkNotNullParameter(v, "v");
                            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
                            if (iBaseLiveActionHandler != null) {
                                iBaseLiveActionHandler.handle(v.getContext(), new SSettingKey<String>() { // from class: X.06PL
                                }.getValue());
                            }
                            ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).markDotClicked("SHOW_QUALIFICATION");
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c06pk.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarLicenseInfoAnchorBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarLicenseInfoAnchorBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }, ToolbarButton.LICENSE_INFO);
                }
                c06rt.LIZJ(new C078W() { // from class: X.06m8
                    public DataCenter a;

                    @Override // X.C078W
                    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void j0(View view, DataCenter dataCenter3) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter3);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void onDialogClose() {
                        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void onHide(boolean z4) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z4);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ RedDot q() {
                        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void ry(ToolbarButton toolbarButton3) {
                        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton3);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void setAlpha(float f) {
                        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ boolean showRedDot() {
                        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws JSONException {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C1747706m8.class.getName());
                            LIZ(this, view);
                        }
                    }

                    @Override // X.C078W
                    public final void LLLLLLIL(View view, DataCenter dataCenter3) {
                        Object obj;
                        String str;
                        String str2;
                        this.a = dataCenter3;
                        dataCenter3.get("data_room", (String) null);
                        HashMap map = new HashMap();
                        DataCenter dataCenter4 = this.a;
                        if (dataCenter4 != null) {
                            Room room3 = (Room) dataCenter4.get("data_room");
                            IUser currentUser = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser();
                            if (room3 != null && room3.getOwner() != null && currentUser != null) {
                                map.put("report_type", "report_anchor");
                                map.put("show_type", "more");
                                map.put("to_user_id", room3.getOwner().getSecUid());
                                boolean zIsVcdContentAuthorized = currentUser.isVcdContentAuthorized();
                                String str3 = ProfileManager.VERSION;
                                if (!zIsVcdContentAuthorized) {
                                    obj = "0";
                                } else {
                                    obj = ProfileManager.VERSION;
                                }
                                map.put("is_reporting_user_authorized", obj);
                                if (!room3.getOwner().isVcdContentAuthorized()) {
                                    str3 = "0";
                                }
                                map.put("is_reported_user_authorized", str3);
                                if (room3.getRoomLayout() == 1) {
                                    str = "media";
                                } else {
                                    str = LiveAudienceAvatarConfig.DEFAULT;
                                }
                                map.put("room_layout", str);
                                int i = C04PP.LIZ[room3.getStreamType().ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        str2 = "video_live";
                                    } else {
                                        str2 = "third_party";
                                    }
                                } else {
                                    str2 = "voice_live";
                                }
                                map.put("live_type", str2);
                                C2359291HGy.LIZLLL().sendLog("livesdk_live_report_icon_show", map, Room.class, new C274780Aj3());
                            }
                        }
                    }

                    public static void LIZ(C1747706m8 c1747706m8, View view) throws JSONException {
                        String simpleName;
                        String secUid2;
                        Object obj;
                        String str;
                        String str2;
                        Map<String, String> mapLJ;
                        DataCenter dataCenter3 = c1747706m8.a;
                        if (dataCenter3 != null && dataCenter3.get("data_room") != null) {
                            Room room3 = (Room) c1747706m8.a.get("data_room");
                            if (room3.getOwner() != null) {
                                secUid2 = room3.getOwner().getSecUid();
                            } else {
                                secUid2 = "";
                            }
                            C1954907eS c1954907eS = new C1954907eS(secUid2, room3.getId(), ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getSecUid());
                            c1954907eS.setReportType("report_anchor");
                            c1954907eS.setRequestPage("more");
                            c1954907eS.LJIIIZ = room3.getId();
                            ((IReportService) ServiceManager.getService(IReportService.class)).reportWithReportAnchorEvent(ReportConstant$BusinessSource.MorePanelReportButton, c1954907eS, room3);
                            HashMap map = new HashMap();
                            DataCenter dataCenter4 = c1747706m8.a;
                            if (dataCenter4 != null) {
                                Room room4 = (Room) dataCenter4.get("data_room");
                                IUser currentUser = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser();
                                if (room4 != null && room4.getOwner() != null && currentUser != null) {
                                    map.put("report_type", "report_anchor");
                                    map.put("show_type", "more");
                                    map.put("request_page", "more");
                                    map.put("to_user_id", room4.getOwner().getIdStr());
                                    boolean zIsVcdContentAuthorized = currentUser.isVcdContentAuthorized();
                                    String str3 = "0";
                                    if (!zIsVcdContentAuthorized) {
                                        obj = "0";
                                    } else {
                                        obj = ProfileManager.VERSION;
                                    }
                                    map.put("is_reporting_user_authorized", obj);
                                    if (room4.getOwner().isVcdContentAuthorized()) {
                                        str3 = ProfileManager.VERSION;
                                    }
                                    map.put("is_reported_user_authorized", str3);
                                    if (room4.getRoomLayout() == 1) {
                                        str = "media";
                                    } else {
                                        str = LiveAudienceAvatarConfig.DEFAULT;
                                    }
                                    map.put("room_layout", str);
                                    int i = C04PP.LIZ[room4.getStreamType().ordinal()];
                                    if (i != 1) {
                                        if (i != 2) {
                                            str2 = "video_live";
                                        } else {
                                            str2 = "third_party";
                                        }
                                    } else {
                                        str2 = "voice_live";
                                    }
                                    map.put("live_type", str2);
                                    map.put("is_vr_machine", VrUtils.LJIIJJI(c1747706m8.a));
                                    C2359291HGy.LIZLLL().sendLog("livesdk_live_user_report", map, C274780Aj3.class, Room.class, LiveAdLog.inst(), ReportPkParamLog.generateFromCompat(((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getMultiDataHolderExternal().d0()));
                                    if (DouPlusUtil.LIZJ(c1747706m8.a) || DouPlusUtil.LIZLLL(c1747706m8.a)) {
                                        JSONObject jSONObject = new JSONObject();
                                        try {
                                            jSONObject.put("room_id", String.valueOf(room4.getId()));
                                            jSONObject.put("anchor_id", room4.author().getIdString());
                                            jSONObject.put("is_dou_plus_ad", DouPlusUtil.LIZJ(c1747706m8.a));
                                            C18452074l.LJFF(jSONObject);
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.too39", "lforcl", "java/lang/Exception", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                        }
                                        ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                                        if (DouPlusUtil.LIZLLL(c1747706m8.a)) {
                                            mapLJ = DouPlusUtil.LJFF(c1747706m8.a);
                                        } else {
                                            mapLJ = DouPlusUtil.LJ(c1747706m8.a);
                                        }
                                        Mob.Extra extraObtain = Mob.Extra.obtain();
                                        extraObtain.putAdExtra(jSONObject);
                                        extraObtain.putAll(mapLJ);
                                        extraObtain.put("refer", "report_sharebutton");
                                        iLiveDouPlusService.logEvent(true, "live_ad", "otherclick", extraObtain.map());
                                    }
                                }
                            }
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c1747706m8.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.vie2.too.too39", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarReportBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }, ToolbarButton.REPORT);
                if (CleanScreenABUtils.enableCleanScreen(Boolean.valueOf(z2))) {
                    c06rt.LIZJ(new C078W(z2) { // from class: X.06Oz
                        public final boolean a;
                        public DataCenter b;
                        public final C15883063q c = new InterfaceC1698806eF() { // from class: X.063q
                            @Override // X.InterfaceC1698806eF
                            public final void onChanged(Object obj) {
                                Integer num = (Integer) obj;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("called link state observer from ToolbarClearScreenBehavior. state: ");
                                sb.append(num);
                                ALogger.w("ClearScreenWaterTetris", StringBuilderCache.release(sb));
                                if (num != null && num.intValue() == 2) {
                                    getClass();
                                }
                            }
                        };

                        @Override // X.C078W
                        public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void onDialogClose() {
                            IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void onHide(boolean z4) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z4);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void ry(ToolbarButton toolbarButton3) {
                            IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton3);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void setAlpha(float f) {
                            IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
                        }

                        @Override // X.C078W
                        public final boolean showRedDot() {
                            return true;
                        }

                        @Override // X.C078W
                        public final RedDot q() {
                            return C1770006pj.LJIILL;
                        }

                        /* JADX WARN: Type inference failed for: r0v0, types: [X.063q] */
                        {
                            this.a = z2;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, C1643806Oz.class.getName());
                                LIZ(this, view);
                            }
                        }

                        @Override // X.C078W
                        public final void j0(View view, DataCenter dataCenter3) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(dataCenter3, "dataCenter");
                            C0C7H.LJIIJ().LJIIIZ(this.c);
                            IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter3);
                        }

                        @Override // X.C078W
                        public final void LLLLLLIL(View view, DataCenter dataCenter3) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(dataCenter3, "dataCenter");
                            IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter3);
                            if (CleanScreenABUtils.enableNewClear(Boolean.valueOf(this.a)) && LIVE_LINK_GUEST_CLEAN_SCREEN_OPTIMIZE.INSTANCE.getValue().booleanValue()) {
                                C0C7H.LJIIJ().LJI(this.c);
                            }
                            this.b = dataCenter3;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
                        /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
                        /* JADX WARN: Removed duplicated region for block: B:28:0x0084  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public static void LIZ(X.C1643806Oz r6, android.view.View r7) {
                            /*
                                Method dump skipped, instructions count: 276
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1643806Oz.LIZ(X.06Oz, android.view.View):void");
                        }
                    }, ToolbarButton.CLEAR_SCREEN);
                }
                if (z2) {
                    final ToolbarButton button = ToolbarButton.ACTIVITY_ZONE;
                    Intrinsics.checkNotNullParameter(button, "button");
                    final List args = CollectionsKt__CollectionsKt.emptyList();
                    Intrinsics.checkNotNullParameter(args, "args");
                    LivePluginSPIManager.LJFF.getClass();
                    C2320511Fle c2320511Fle = (C2320511Fle) LivePluginSPIManager.LIZ();
                    c2320511Fle.LJ(new InterfaceC2320531Flg() { // from class: X.06ug
                        @Override // X.InterfaceC2320531Flg
                        public final void onSuccess(String track) {
                            Intrinsics.checkNotNullParameter(track, "track");
                            Object objLIZIZ = C1800806uh.LIZIZ(button, args);
                            if (objLIZIZ instanceof C06RS) {
                                C1673506aA.LIZJ().LJJIJIIJIL((C06RS) objLIZIZ);
                            }
                        }
                    });
                    c2320511Fle.LIZ();
                    c2320511Fle.LIZIZ();
                    c2320511Fle.LIZJ();
                }
                if (!VrUtils.LJIJI(dataCenter2)) {
                    c06rt.LIZJ(new C078W(context2) { // from class: X.06Pn
                        public final Context a;

                        @Override // X.C078W
                        public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void j0(View view, DataCenter dataCenter3) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter3);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void onDialogClose() {
                            IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void onHide(boolean z4) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z4);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void ry(ToolbarButton toolbarButton3) {
                            IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton3);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void setAlpha(float f) {
                            IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
                        }

                        @Override // X.C078W
                        public final RedDot q() {
                            RedDot redDot = C1770006pj.LIZ;
                            return C1770006pj.LJII;
                        }

                        @Override // X.C078W
                        public final boolean showRedDot() {
                            if (!LivePluginProperties.LIVE_PLAY_SETTING_GUIDE.LIZ().booleanValue()) {
                                if (C940140aSn.LIZIZ() || C940140aSn.LIZLLL()) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }

                        {
                            Intrinsics.checkNotNullParameter(context2, "context");
                            this.a = context2;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, C1645206Pn.class.getName());
                                LIZ(this, view);
                            }
                        }

                        @Override // X.C078W
                        public final void LLLLLLIL(View view, DataCenter dataCenter3) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(dataCenter3, "dataCenter");
                            IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter3);
                        }

                        public static void LIZ(C1645206Pn c1645206Pn, View view) {
                            String simpleName;
                            c1645206Pn.getClass();
                            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PLAY_SETTING_GUIDE;
                            if (!pluginProperty.LIZ().booleanValue() && (C940140aSn.LIZIZ() || C940140aSn.LIZLLL())) {
                                C289910BHu.LJ(pluginProperty, Boolean.TRUE);
                                C1673506aA.LJFF().LIZLLL(ToolbarButton.MORE, new C07BA(false));
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PlaySettingDialog(c1645206Pn.a));
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(c1645206Pn.toString());
                                    sb.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarPlaySettingBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarPlaySettingBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }, ToolbarButton.PLAY_SETTING);
                }
                if (C1801206ul.LIZ.getValue().booleanValue() && z2) {
                    ToolbarButton toolbarButton3 = ToolbarButton.BROADCAST_TASK;
                    c06rt.LIZJ(C1800806uh.LIZ(toolbarButton3), toolbarButton3);
                }
                DouPlusEntry douPlusEntryLIZIZ = DouPlusUtil.LIZIZ(dataCenter2);
                if ((room2 == null || !room2.isDouPlusPromotion) && !douPlusEntryLIZIZ.hasDouPlusEntry) {
                    z = false;
                } else {
                    z = true;
                }
                String secUid2 = "";
                if (z) {
                    douPlusEntryLIZIZ.hasDouPlusEntry = true;
                    DouPlusUtil.LJIIJ(douPlusEntryLIZIZ, room2, dataCenter2);
                    ToolbarButton toolbarButton4 = ToolbarButton.DOU_PLUS_PROMOTE;
                    if (room2 == null || room2.author() == null) {
                        secUid = "";
                    } else {
                        secUid = room2.author().getSecUid();
                    }
                    c06rt.LIZJ(new C1867007Cv(secUid, dataCenter2), toolbarButton4);
                }
                if (C077E.LJIIJ(dataCenter2) && z3) {
                    ToolbarButton toolbarButton5 = ToolbarButton.DOU_PLUS_PROMOTE_AUDIENCE;
                    if (room2 != null && room2.author() != null) {
                        secUid2 = room2.author().getSecUid();
                    }
                    c06rt.LIZJ(new C1867007Cv(secUid2, dataCenter2), toolbarButton5);
                }
                if (z2) {
                    ToolbarButton toolbarButton6 = ToolbarButton.HASH_TAG;
                    c06rt.LIZJ(C1800806uh.LIZ(toolbarButton6), toolbarButton6);
                    ToolbarButton toolbarButton7 = ToolbarButton.BROADCAST_PAUSE;
                    c06rt.LIZJ(C1800806uh.LIZ(toolbarButton7), toolbarButton7);
                    ToolbarButton toolbarButton8 = ToolbarButton.ADVANCE_ANNOUNCEMENT;
                    c06rt.LIZJ(C1800806uh.LIZ(toolbarButton8), toolbarButton8);
                    if (C1433340nIH.LIZ(liveMode2) || C1433340nIH.LIZIZ(liveMode2)) {
                        ToolbarButton toolbarButton9 = ToolbarButton.BROADCAST_RESTART;
                        c06rt.LIZJ(C1800806uh.LIZ(toolbarButton9), toolbarButton9);
                    }
                }
                c06rt.LIZJ(new C078W(context2) { // from class: X.06bw
                    public Long a;
                    public final Map<String, String> b;
                    public String c;

                    @Override // X.C078W
                    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void j0(View view, DataCenter dataCenter3) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter3);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void onDialogClose() {
                        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void onHide(boolean z4) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z4);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ RedDot q() {
                        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void ry(ToolbarButton toolbarButton10) {
                        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton10);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void setAlpha(float f) {
                        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ boolean showRedDot() {
                        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
                    }

                    {
                        Intrinsics.checkNotNullParameter(context2, "mContext");
                        this.a = 0L;
                        this.b = new HashMap();
                        if (LiveFlavorUtils.isDouyin) {
                            this.c = "https://webcast.amemv.com/falcon/webcast_douyin/page/live_help/common_qa/index.html";
                        }
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C1684506bw.class.getName());
                            LIZ(this, view);
                        }
                    }

                    @Override // X.C078W
                    public final void LLLLLLIL(View view, DataCenter dataCenter3) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(dataCenter3, "dataCenter");
                        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter3);
                        this.a = (Long) dataCenter3.get("data_room_id");
                    }

                    public static void LIZ(C1684506bw c1684506bw, View view) {
                        String simpleName = null;
                        if (view == null) {
                            c1684506bw.getClass();
                        } else {
                            ((HashMap) c1684506bw.b).put("room_id", String.valueOf(c1684506bw.a));
                            ((HashMap) c1684506bw.b).put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
                            ((HashMap) c1684506bw.b).put("entrance_type", "tool_panel");
                            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_common_question_click", c1684506bw.b, new Object[0]);
                            C1684606bx c1684606bx = new SSettingKey<String>() { // from class: X.06bx
                            };
                            if (C274870AjC.LIZJ(c1684606bx.getValue())) {
                                String value = c1684606bx.getValue();
                                IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
                                if (iBaseLiveActionHandler != null) {
                                    iBaseLiveActionHandler.handle(view.getContext(), value);
                                }
                            } else {
                                IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
                                Context context3 = view.getContext();
                                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                String str = c1684506bw.c;
                                if (str == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("url");
                                    str = null;
                                }
                                iBaseBrowserService.buildFullScreenWebPage(context3, str).setHideNavBar(true).jump();
                            }
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c1684506bw.toString());
                                sb.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarCommonQuestionBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarCommonQuestionBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }, ToolbarButton.QUESTION_AND_ANSWER);
                c06rt.LIZJ(new C078W() { // from class: X.06Pl
                    public DataCenter a;
                    public boolean b;

                    @Override // X.C078W
                    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void onDialogClose() {
                        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void onHide(boolean z4) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z4);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ RedDot q() {
                        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void ry(ToolbarButton toolbarButton10) {
                        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton10);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void setAlpha(float f) {
                        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
                    }

                    @Override // X.C078W
                    public final boolean showRedDot() {
                        Boolean boolLIZ = LivePluginProperties.LIVE_PUBLIC_SCREEN_SELECTED_MESSAGE_TOOLBAR_GUIDE.LIZ();
                        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
                        return boolLIZ.booleanValue();
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C1645006Pl.class.getName());
                            LIZ(this, view);
                        }
                    }

                    @Override // X.C078W
                    public final void j0(View view, DataCenter dataCenter3) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(dataCenter3, "dataCenter");
                        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter3);
                        this.a = null;
                        this.b = false;
                    }

                    @Override // X.C078W
                    public final void LLLLLLIL(View view, DataCenter dataCenter3) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(dataCenter3, "dataCenter");
                        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter3);
                        this.a = dataCenter3;
                        if (!this.b) {
                            C2359291HGy.LIZLLL().sendLog("livesdk_selected_comment_icon_show", MapsKt__MapsKt.emptyMap(), Room.class);
                            this.b = true;
                        }
                    }

                    public static void LIZ(C1645006Pl c1645006Pl, View view) {
                        Context context3;
                        String simpleName = null;
                        if (view != null) {
                            c1645006Pl.getClass();
                            context3 = view.getContext();
                        } else {
                            context3 = null;
                        }
                        SelectedMsgABHelper.LJI(context3, c1645006Pl.a, "function_panel", null);
                        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PUBLIC_SCREEN_SELECTED_MESSAGE_TOOLBAR_GUIDE;
                        Boolean bool = Boolean.FALSE;
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, bool);
                        C2359291HGy.LIZLLL().sendLog("livesdk_selected_comment_icon_click", MapsKt__MapsKt.emptyMap(), Room.class);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c1645006Pl.toString());
                                sb.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.PSSelectedMessageBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_PSSelectedMessageBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }, ToolbarButton.PUBLIC_SCREEN_SELECTED_MESSAGE);
                c06rt.LIZJ(new C078W() { // from class: X.06PE
                    @Override // X.C078W
                    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void LLLLLLIL(View view, DataCenter dataCenter3) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter3);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void j0(View view, DataCenter dataCenter3) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter3);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void onDialogClose() {
                        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void onHide(boolean z4) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z4);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ RedDot q() {
                        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void ry(ToolbarButton toolbarButton10) {
                        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton10);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void setAlpha(float f) {
                        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
                    }

                    @Override // X.C078W
                    public final boolean showRedDot() {
                        if (PublicScreenStyleHelper.LJIILJJIL && PublicScreenStyleHelper.LJIIIIZZ.LIZ().booleanValue()) {
                            return true;
                        }
                        return false;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C06PE.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(C06PE c06pe, View view) {
                        String simpleName;
                        c06pe.getClass();
                        RxBus.LIZJ().LIZ(new C15791060c("live_more_panel"));
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c06pe.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.AnchorPublicScreenConfigBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_AnchorPublicScreenConfigBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }, ToolbarButton.PUBLIC_SCREEN_CONFIG);
                if (z2) {
                    ToolbarButton toolbarButton10 = ToolbarButton.LIVE_CONTENT;
                    c06rt.LIZJ(C1800806uh.LIZ(toolbarButton10), toolbarButton10);
                }
                c06rt.LIZJ(new C078W(room2) { // from class: X.06Rf
                    public final Room a;

                    @Override // X.C078W
                    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void LLLLLLIL(View view, DataCenter dataCenter3) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter3);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void j0(View view, DataCenter dataCenter3) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter3);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void onDialogClose() {
                        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void onHide(boolean z4) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z4);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ RedDot q() {
                        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void ry(ToolbarButton toolbarButton11) {
                        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton11);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void setAlpha(float f) {
                        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
                    }

                    @Override // X.C078W
                    public final boolean showRedDot() {
                        return false;
                    }

                    {
                        this.a = room2;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C1649606Rf.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(C1649606Rf c1649606Rf, View view) {
                        String ownerUserIdString;
                        String ownerUserIdString2;
                        c1649606Rf.getClass();
                        RxBus.LIZJ().LIZ(new LiveEvent(37, c1649606Rf.a));
                        PluginProperty<Boolean> pluginProperty = LivePluginProperties.RED_DOT_HAS_SHOWN_DISLIKE;
                        Boolean bool = Boolean.TRUE;
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, bool);
                        Room room3 = c1649606Rf.a;
                        HashMap map = new HashMap();
                        map.put("request_page", "more");
                        String simpleName = null;
                        if (room3 != null) {
                            ownerUserIdString = room3.getOwnerUserIdString();
                        } else {
                            ownerUserIdString = null;
                        }
                        map.put("to_user_id", String.valueOf(ownerUserIdString));
                        C2359291HGy.LIZLLL().sendLog("livesdk_dislike", map, C274780Aj3.class, Room.class, LiveAdLog.inst(), ReportPkParamLog.Companion.generateFromCompat(((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolderExternal().d0()));
                        HashMap map2 = new HashMap();
                        map2.put("event_page", "live_detail");
                        map2.put("request_page", "click");
                        if (room3 != null) {
                            ownerUserIdString2 = room3.getOwnerUserIdString();
                        } else {
                            ownerUserIdString2 = null;
                        }
                        map2.put("to_user_id", String.valueOf(ownerUserIdString2));
                        C2359291HGy.LIZLLL().sendLog("live_dislike", map2, C274780Aj3.class, Room.class, LiveAdLog.inst());
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c1649606Rf.toString());
                                sb.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarDislikeBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarDislikeBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }, ToolbarButton.DISLIKE);
                c06rt.LIZJ(new C078W() { // from class: X.06uw
                    public DataCenter a;
                    public View b;
                    public Context c;
                    public final HashMap<String, String> d = new HashMap<>();

                    @Override // X.C078W
                    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void j0(View view, DataCenter dataCenter3) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter3);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void onDialogClose() {
                        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void onHide(boolean z4) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z4);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void ry(ToolbarButton toolbarButton11) {
                        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton11);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void setAlpha(float f) {
                        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
                    }

                    @Override // X.C078W
                    public final RedDot q() {
                        return C1770006pj.LJIJI;
                    }

                    @Override // X.C078W
                    public final boolean showRedDot() {
                        return DislikeConfigUtils.isFeedbackInMore();
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C1802306uw.class.getName());
                            LIZ(this, view);
                        }
                    }

                    @Override // X.C078W
                    public final void LLLLLLIL(View view, DataCenter dataCenter3) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(dataCenter3, "dataCenter");
                        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter3);
                        this.a = dataCenter3;
                        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot);
                        this.c = view.getContext();
                    }

                    /* JADX WARN: Removed duplicated region for block: B:61:0x0176  */
                    /* JADX WARN: Removed duplicated region for block: B:64:0x0180  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public static void LIZ(X.C1802306uw r18, android.view.View r19) {
                        /*
                            Method dump skipped, instructions count: 622
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1802306uw.LIZ(X.06uw, android.view.View):void");
                    }
                }, ToolbarButton.LIKE_FEEDBACK);
                if (C077Q.LIZJ(dataCenter2) && ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
                    c06rt.LIZJ(new C1803106v4(context2, dataCenter2), ToolbarButton.REN_QI_BAO);
                }
                if (!C18581079k.LIZ(z2)) {
                    c06rt.LJJIJIIJIL(new C06RM());
                    c06rt.LJJIJIIJIL(new C06RJ());
                }
                if (room2 != null && room2.isMediaRoom() && z2) {
                    c06rt.LIZJ(new C1804006vD(), ToolbarButton.BROADCAST_ADMIN);
                }
                if (C1800906ui.LIZ.getValue().booleanValue() && z2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(context2);
                    ToolbarButton toolbarButton11 = ToolbarButton.ANCHOR_SHOW;
                    c06rt.LIZJ(C1800806uh.LIZIZ(toolbarButton11, arrayList2), toolbarButton11);
                }
            }
        }.run();
        if (VrUtils.LIZJ(dataCenter) && VrUtils.LJIL(dataCenter) && !ToolbarDynamicConfig.isV1Open()) {
            c078vLJFF.LIZJ(new ToolbarVrModeBehavior(dataCenter), ToolbarButton.VR_MODE);
        }
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(roomContextXo1);
        if (interfaceC1579000r5DLIZIZ != null && (anonymousClass0784Yd = interfaceC1579000r5DLIZIZ.Yd()) != null && anonymousClass0784Yd.LIZJ()) {
            anonymousClass0784Yd.LIZIZ();
        }
        return arrayList;
    }

    @Override // X.InterfaceC1795706ts
    public final void LJFF(DataCenter dataCenter, List<ToolbarButton> list) {
        EnumSet enumSetNoneOf;
        RoomAuthStatus roomAuthStatus;
        boolean z;
        boolean z2;
        RoomAuthStatus roomAuthStatus2;
        list.clear();
        Room room = (Room) dataCenter.get("data_room");
        Boolean bool = Boolean.FALSE;
        if (((Boolean) dataCenter.get("data_is_anchor", (String) bool)).booleanValue()) {
            LiveMode liveMode = (LiveMode) dataCenter.get("data_live_mode");
            Room room2 = (Room) dataCenter.get("data_room");
            enumSetNoneOf = EnumSet.noneOf(ToolbarButton.class);
            LiveMode liveMode2 = LiveMode.AUDIO;
            if (liveMode == liveMode2) {
                enumSetNoneOf.add(ToolbarButton.CLEAR_SCREEN);
            }
            enumSetNoneOf.add(ToolbarButton.DECORATION);
            enumSetNoneOf.add(ToolbarButton.MANAGE);
            if (liveMode != liveMode2) {
                if (liveMode != null && liveMode.isUsingCamera) {
                    enumSetNoneOf.add(ToolbarButton.BEAUTY);
                    enumSetNoneOf.add(ToolbarButton.FILTER);
                    enumSetNoneOf.add(ToolbarButton.STICKER_NEW);
                    enumSetNoneOf.add(ToolbarButton.GESTURE_MAGIC);
                    enumSetNoneOf.add(ToolbarButton.REVERSE_CAMERA);
                    enumSetNoneOf.add(ToolbarButton.REVERSE_MIRROR);
                }
                if (liveMode == LiveMode.THIRD_PARTY) {
                    enumSetNoneOf.add(ToolbarButton.PUSH_URL);
                }
                if (liveMode == LiveMode.SCREEN_RECORD) {
                    enumSetNoneOf.add(ToolbarButton.MESSAGE_PUSH);
                }
            }
            boolean zBooleanValue = ((Boolean) dataCenter.get("data_is_portrait")).booleanValue();
            LiveMode liveMode3 = LiveMode.VIDEO;
            if ((liveMode == liveMode3 || liveMode == LiveMode.THIRD_PARTY) && zBooleanValue) {
                z = true;
            } else {
                z = false;
            }
            if (liveMode == liveMode2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z || z2) {
                enumSetNoneOf.add(ToolbarButton.RECORD);
                enumSetNoneOf.add(ToolbarButton.RECORD_COMBINE);
            }
            ReportConfig value = C18558078n.LIZ.getValue();
            if (value == null || value.enableMore) {
                enumSetNoneOf.add(ToolbarButton.REPORT);
            }
            if (C1773706qK.LIZJ()) {
                enumSetNoneOf.add(ToolbarButton.ANCHOR_BACKTRACK);
            }
            if (SelectedMsgABHelper.LIZ(true, room2, liveMode) && !SelectedMsgABHelper.LIZJ(room2)) {
                enumSetNoneOf.add(ToolbarButton.PUBLIC_SCREEN_SELECTED_MESSAGE);
            }
            if ((room2 != null && room2.isDouPlusPromotion) || DouPlusUtil.LIZIZ(dataCenter).hasDouPlusEntry) {
                enumSetNoneOf.add(ToolbarButton.DOU_PLUS_PROMOTE);
            }
            if (C077Q.LIZ(dataCenter)) {
                enumSetNoneOf.add(ToolbarButton.REN_QI_BAO);
            }
            if (C1801206ul.LIZ.getValue().booleanValue()) {
                enumSetNoneOf.add(ToolbarButton.BROADCAST_TASK);
            }
            C0B3E c0b3e = C0B3E.LIZ;
            if (c0b3e.getValue() != null && c0b3e.getValue().LIZ) {
                enumSetNoneOf.add(ToolbarButton.HASH_TAG);
            }
            InterfaceC1485280oe3 interfaceC1485280oe3 = (InterfaceC1485280oe3) dataCenter.get("data_user_center", (String) null);
            if (interfaceC1485280oe3 != null) {
                IUser currentUser = interfaceC1485280oe3.getCurrentUser();
                if ((currentUser instanceof User) && (roomAuthStatus2 = room2.getRoomAuthStatus()) != null && roomAuthStatus2.isEnablePoi() && currentUser.getPoiInfo() != null && currentUser.getPoiInfo().isPoiPermission() && currentUser.getSecret() != 1 && liveMode == liveMode3) {
                    enumSetNoneOf.add(ToolbarButton.POI);
                }
            }
            enumSetNoneOf.add(ToolbarButton.BROADCAST_PAUSE);
            if (C1433340nIH.LIZ(liveMode) || C1433340nIH.LIZIZ(liveMode)) {
                enumSetNoneOf.add(ToolbarButton.BROADCAST_RESTART);
            }
            if (liveMode == LiveMode.SCREEN_RECORD) {
                enumSetNoneOf.add(ToolbarButton.QUESTION_AND_ANSWER);
            }
            if (liveMode == liveMode3 && LiveFlavorUtils.isDouyin) {
                enumSetNoneOf.add(ToolbarButton.ADVANCE_ANNOUNCEMENT);
            }
        } else {
            Room room3 = (Room) dataCenter.get("data_room");
            Object obj = dataCenter.get("data_live_mode");
            enumSetNoneOf = EnumSet.noneOf(ToolbarButton.class);
            boolean zBooleanValue2 = ((Boolean) dataCenter.get("data_is_portrait", (String) bool)).booleanValue();
            boolean zIsNeedDouPlusEntry = ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).isNeedDouPlusEntry();
            if (zBooleanValue2) {
                if (!C18581079k.LIZ(false) && !VrUtils.LIZJ(dataCenter)) {
                    enumSetNoneOf.add(ToolbarButton.CAST_SCREEN);
                }
                ToolbarButton toolbarButton = ToolbarButton.GIFT_EFFECT;
                enumSetNoneOf.add(toolbarButton);
                enumSetNoneOf.add(toolbarButton);
                enumSetNoneOf.add(ToolbarButton.CLEAR_SCREEN);
                enumSetNoneOf.add(ToolbarButton.GAME_PROMOTE_AUDIENCE_MORE);
                if (C1952607e5.LJFF(room3, false)) {
                    enumSetNoneOf.add(ToolbarButton.RECORD);
                    enumSetNoneOf.add(ToolbarButton.RECORD_COMBINE);
                }
                if (C1952607e5.LJ(room3)) {
                    enumSetNoneOf.add(ToolbarButton.AUDIENCE_RECORD);
                }
                if (LJIIJ(dataCenter) && zIsNeedDouPlusEntry) {
                    enumSetNoneOf.add(ToolbarButton.DOU_PLUS_PROMOTE_AUDIENCE);
                }
                if (C077Q.LIZIZ(dataCenter) && ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
                    enumSetNoneOf.add(ToolbarButton.REN_QI_BAO);
                }
                if (C07M8.LIZIZ(room3)) {
                    enumSetNoneOf.add(ToolbarButton.PREDICTOR_GUESS);
                }
                ReportConfig value2 = C18558078n.LIZ.getValue();
                if (value2 == null || value2.enableMore) {
                    enumSetNoneOf.add(ToolbarButton.REPORT);
                }
                if (C1416905Zs.LIZ.getValue().booleanValue() && room3 != null && (roomAuthStatus = room3.mRoomAuthStatus) != null && roomAuthStatus.enableGift) {
                    enumSetNoneOf.add(ToolbarButton.PLAY_SETTING);
                }
                if (C917970Zt2.LJ.getValue().intValue() == 2 && !AnonymousClass0799.LIZ.getValue().booleanValue()) {
                    enumSetNoneOf.add(ToolbarButton.INTERACTION_MORE);
                }
                enumSetNoneOf.add(ToolbarButton.AUDIENCE_RESOLUTION);
                enumSetNoneOf.add(ToolbarButton.IN_ROOM_RESOLUTION);
                if (!C18581079k.LIZ(false)) {
                    enumSetNoneOf.add(ToolbarButton.VIP_IM);
                    if (LiveMode.OFFICIAL_ACTIVITY != obj) {
                        enumSetNoneOf.add(ToolbarButton.DISLIKE);
                    }
                }
                if (DislikeConfigUtils.isFeedbackInMore()) {
                    enumSetNoneOf.add(ToolbarButton.LIKE_FEEDBACK);
                }
            } else {
                if (C1952607e5.LJ(room3) && !C1769206pb.LIZ.LJ(room3, zBooleanValue2)) {
                    enumSetNoneOf.add(ToolbarButton.AUDIENCE_RECORD);
                }
                if (C07M8.LIZIZ(room3)) {
                    enumSetNoneOf.add(ToolbarButton.PREDICTOR_GUESS);
                }
                if (C077K.LIZ.getValue().booleanValue() && !VrUtils.LJIILLIIL(dataCenter, false)) {
                    enumSetNoneOf.add(ToolbarButton.LIVE_PICTURE_TYPE);
                }
            }
        }
        if (room == null || room.getOwner() == null || (room.getOwner().getSecret() != 1 && (room.getRoomAuthStatus() == null || room.getRoomAuthStatus().showShare != 2))) {
            enumSetNoneOf.add(ToolbarButton.SHARE);
        }
        if (C077L.LIZ.getValue().booleanValue() && room != null && !room.isMediaRoom()) {
            enumSetNoneOf.add(ToolbarButton.BARRAGE_SETTING);
        }
        enumSetNoneOf.add(ToolbarButton.VS_INTERACTIVE);
        list.addAll(enumSetNoneOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01aa  */
    @Override // X.InterfaceC1795706ts
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedance.ies.sdk.widgets.DataCenter r11, java.util.List<com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton> r12) {
        /*
            Method dump skipped, instructions count: 1066
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C077E.LIZLLL(com.bytedance.ies.sdk.widgets.DataCenter, java.util.List):void");
    }
}
