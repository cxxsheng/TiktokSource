package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import X.AbstractC1128204Mr;
import X.C04YG;
import X.C078W;
import X.C0XNL;
import X.C1460160nzX;
import X.C1460190nza;
import X.C1634230sWI;
import X.C1673506aA;
import X.C1817306xM;
import X.C18485075s;
import X.C1888507Lc;
import X.C1923907Ys;
import X.C2359291HGy;
import X.C289910BHu;
import X.InterfaceC1162204Zt;
import X.InterfaceC1460250nzg;
import X.InterfaceC1460300nzl;
import X.InterfaceC1473450oKy;
import X.InterfaceC1673906aE;
import X.InterfaceC1702406ep;
import X.InterfaceC918970Zue;
import Y.AConsumerS117S0100000_30;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBroadcastFunction;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubble;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.BottomToolbarViewModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.config.LOCAL_LIFE_CARD_SHOW_TOAST_MAX_FREQ_CONTROL;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.message.model.ToolBarControlMessage;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ToolbarGroupPurchaseWidgetBehavior implements C078W, OnMessageListener, Observer<KVData> {
    public static final /* synthetic */ int l = 0;
    public final boolean a;
    public View b;
    public View c;
    public DataCenter d;
    public RoomContext e;
    public IMessageManager f;
    public Room g;
    public Disposable h;
    public boolean i;
    public boolean j;
    public final Map<String, String> k = new HashMap();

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
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final boolean showRedDot() {
        return Intrinsics.areEqual(LivePluginProperties.LIVE_STARTING_GROUP_PURCHASE_DOT_FOLD_SHOW.LIZ(), Boolean.TRUE);
    }

    public final void LIZJ() {
        ActivityUtil.LIZ.getClass();
        Activity activityLIZLLL = ActivityUtil.LIZLLL();
        if (activityLIZLLL instanceof FragmentActivity) {
            String strLIZIZ = C1923907Ys.LIZIZ();
            if (!TextUtils.isEmpty(strLIZIZ)) {
                IHostLiveLocalLife iHostLiveLocalLife = (IHostLiveLocalLife) ServiceManager.LJIIJ(IHostLiveLocalLife.class);
                Intrinsics.checkNotNull(strLIZIZ);
                iHostLiveLocalLife.openUrlByBullet(activityLIZLLL, strLIZIZ);
                return;
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_local_life_no_response", this.k, new Object[0]);
            return;
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_local_life_no_response", this.k, new Object[0]);
    }

    public ToolbarGroupPurchaseWidgetBehavior(boolean z) {
        this.a = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarGroupPurchaseWidgetBehavior.class.getName());
            LIZ(this, view);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        C1460190nza c1460190nza;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 919040494 && key.equals("data_live_mini_app_commerce_status") && (c1460190nza = (C1460190nza) kVData.getData()) != null && DataCenterExtensionsKt.isAnchor(this.d, false)) {
            LIZIZ(c1460190nza);
        }
    }

    public final void LIZIZ(C1460190nza c1460190nza) {
        if (NewCommonSlotOpt.LIZIZ()) {
            return;
        }
        if (!c1460190nza.LJFF) {
            LIZLLL(8);
            return;
        }
        if (this.a) {
            if (LiveFlavorUtils.isDouyinOrHuoshan && c1460190nza.LIZLLL() == 0) {
                LIZLLL(0);
                View view = this.b;
                if (view != null) {
                    view.setAlpha(1.0f);
                    return;
                }
                return;
            }
            LIZLLL(8);
            return;
        }
        if (c1460190nza.LIZLLL() == 1) {
            LIZLLL(0);
            View view2 = this.b;
            if (view2 == null) {
                return;
            }
            view2.setAlpha(1.0f);
            return;
        }
        LIZLLL(8);
    }

    public final void LIZLLL(int i) {
        InterfaceC1673906aE interfaceC1673906aELJFF;
        ToolbarButton toolbarButton;
        InterfaceC1673906aE interfaceC1673906aELJFF2;
        ToolbarButton toolbarButton2;
        String str = "folded(...)";
        if (i != 0) {
            if (i == 8) {
                if (this.a) {
                    interfaceC1673906aELJFF2 = C1673506aA.LIZJ();
                } else {
                    interfaceC1673906aELJFF2 = C1673506aA.LJFF();
                    str = "unfolded(...)";
                }
                Intrinsics.checkNotNullExpressionValue(interfaceC1673906aELJFF2, str);
                if (this.a) {
                    toolbarButton2 = ToolbarButton.GROUP_PURCHASE_MORE;
                } else {
                    toolbarButton2 = ToolbarButton.GROUP_PURCHASE;
                }
                interfaceC1673906aELJFF2.LJ(toolbarButton2.extended());
                return;
            }
            return;
        }
        if (this.a) {
            interfaceC1673906aELJFF = C1673506aA.LIZJ();
        } else {
            interfaceC1673906aELJFF = C1673506aA.LJFF();
            str = "unfolded(...)";
        }
        Intrinsics.checkNotNullExpressionValue(interfaceC1673906aELJFF, str);
        if (this.a) {
            toolbarButton = ToolbarButton.GROUP_PURCHASE_MORE;
        } else {
            toolbarButton = ToolbarButton.GROUP_PURCHASE;
        }
        interfaceC1673906aELJFF.LIZ(toolbarButton.extended());
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        ToolBarControlMessage toolBarControlMessage;
        if (iMessage != null) {
            if (DataCenterExtensionsKt.isAnchor(this.d, false) && iMessage.getIntType() == MessageType.TOOLBAR_CONTROL_MESSAGE.getIntType() && (iMessage instanceof ToolBarControlMessage) && (iMessage instanceof ToolBarControlMessage) && (toolBarControlMessage = (ToolBarControlMessage) iMessage) != null && toolBarControlMessage.componentType == 7) {
                int i = toolBarControlMessage.eventType;
                if (i == 1) {
                    if (toolBarControlMessage.opType == 0) {
                        C1460190nza c1460190nzaLIZ = C1460160nzX.LIZ(this.d);
                        c1460190nzaLIZ.LJFF = true;
                        c1460190nzaLIZ.LJIILJJIL = true;
                        DataCenter dataCenter = this.d;
                        if (dataCenter != null) {
                            dataCenter.lambda$put$1("data_live_mini_app_commerce_status", c1460190nzaLIZ);
                        }
                    }
                    if (toolBarControlMessage.opType == 1) {
                    }
                } else if (i != 1) {
                    if (i == 2 || i == 1) {
                    }
                } else if (toolBarControlMessage.opType == 1) {
                }
                C1460190nza c1460190nzaLIZ2 = C1460160nzX.LIZ(this.d);
                c1460190nzaLIZ2.LJFF = true;
                c1460190nzaLIZ2.LJIILJJIL = false;
                DataCenter dataCenter2 = this.d;
                if (dataCenter2 != null) {
                    dataCenter2.lambda$put$1("data_live_mini_app_commerce_status", c1460190nzaLIZ2);
                }
            }
            if (DataCenterExtensionsKt.isAnchor(this.d, false) && 3001 == iMessage.getIntType() && (iMessage instanceof InterfaceC1460250nzg)) {
                try {
                    Integer numValueOf = Integer.valueOf(iMessage.getClass().getField("type").getInt(iMessage));
                    if (numValueOf != null && 8 == numValueOf.intValue()) {
                        ((InterfaceC1460250nzg) iMessage).getUpdateType();
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vie2.too.too42", "gmety", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }

    @Override // X.C078W
    public final void qd(AbstractC1128204Mr command) {
        InterfaceC1473450oKy<IconBubbleCommand> value;
        InterfaceC1702406ep<InterfaceC1473450oKy<IconBubbleCommand>> interfaceC1702406epBn1;
        Intrinsics.checkNotNullParameter(command, "command");
        if (!(command instanceof IconBubbleCommand) || this.i) {
            return;
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_promotion_guide_bubble_show", this.k, new Object[0]);
        RoomContext roomContext = this.e;
        Context context = null;
        if (roomContext != null && (interfaceC1702406epBn1 = roomContext.bn1()) != null) {
            value = interfaceC1702406epBn1.getValue();
        } else {
            value = null;
        }
        View view = this.b;
        if (view != null) {
            context = view.getContext();
        }
        View view2 = this.b;
        if (context != null && value != null && view2 != null) {
            value.ZN0(command, ((IconBubbleCommand) command).LJIIIZ, new ToolbarBubble(context, view2), new ALambdaS555S0200000_30(this, view2, 98));
        }
        String str = SimpleDateFormat.getDateInstance().format(new Date(System.currentTimeMillis()));
        PluginProperty<String> pluginProperty = LivePluginProperties.LIVE_LOCAL_LIFE_CARD_BUBBLE_GUIDE_LAST_SHOW_DAY;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, str);
        PluginProperty<Integer> pluginProperty2 = LivePluginProperties.LIVE_LOCAL_LIFE_CARD_BUBBLE_GUIDE_LAST_SHOWN_TIMES;
        C289910BHu.LJ(pluginProperty2, Integer.valueOf(pluginProperty2.LIZ().intValue() + 1));
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        IMessageManager iMessageManager = this.f;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        Disposable disposable2 = this.h;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.h) != null) {
            disposable.dispose();
        }
    }

    public static void LIZ(final ToolbarGroupPurchaseWidgetBehavior toolbarGroupPurchaseWidgetBehavior, View v) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        ToolbarBroadcastFunction toolbarBroadcastFunction;
        toolbarGroupPurchaseWidgetBehavior.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (toolbarGroupPurchaseWidgetBehavior.a) {
            RoomContext roomContext = toolbarGroupPurchaseWidgetBehavior.e;
            if (roomContext != null && (room = roomContext.getRoom()) != null && (value = room.getValue()) != null) {
                long roomId = value.getRoomId();
                Context context = v.getContext();
                if (context != null) {
                    ToolbarBroadcastFunction toolbarBroadcastFunction2 = ToolbarBroadcastFunction.GROUP_PURCHASE;
                    if (NewCommonSlotOpt.LIZIZ()) {
                        BottomToolbarViewModel bottomToolbarViewModelLIZ = C1817306xM.LIZ(toolbarGroupPurchaseWidgetBehavior.d);
                        if (bottomToolbarViewModelLIZ != null) {
                            bottomToolbarViewModelLIZ.Zk1(context, roomId, toolbarBroadcastFunction2, new InterfaceC1460300nzl() { // from class: X.0nzf
                                @Override // X.InterfaceC1460300nzl
                                public final /* synthetic */ void LIZ() {
                                }

                                @Override // X.InterfaceC1460300nzl
                                public final /* synthetic */ void onCancelClick() {
                                }

                                @Override // X.InterfaceC1460300nzl
                                public final /* synthetic */ void onConfirmClick() {
                                }

                                @Override // X.InterfaceC1460300nzl
                                public final void LIZIZ(C1888507Lc from, C1888507Lc to, boolean z) {
                                    Intrinsics.checkNotNullParameter(from, "from");
                                    Intrinsics.checkNotNullParameter(to, "to");
                                    if (z) {
                                        this.LIZ.LIZJ();
                                    }
                                }
                            });
                        }
                    } else {
                        C1460190nza c1460190nzaLIZ = C1460160nzX.LIZ(toolbarGroupPurchaseWidgetBehavior.d);
                        if (c1460190nzaLIZ.LJII() == 1) {
                            toolbarBroadcastFunction = ToolbarBroadcastFunction.TRANSFORM_WIDGET;
                        } else if (c1460190nzaLIZ.LJFF() == 1) {
                            toolbarBroadcastFunction = ToolbarBroadcastFunction.MINI_APP;
                        } else if (c1460190nzaLIZ.LIZIZ() == 1) {
                            toolbarBroadcastFunction = ToolbarBroadcastFunction.COMMERCE;
                        } else if (c1460190nzaLIZ.LIZJ() == 1) {
                            toolbarBroadcastFunction = ToolbarBroadcastFunction.GAME_PROMOTE;
                        } else if (c1460190nzaLIZ.LJIIIZ() == 1) {
                            toolbarBroadcastFunction = ToolbarBroadcastFunction.WELFARE;
                        } else if (c1460190nzaLIZ.LIZLLL() != 1) {
                            if (c1460190nzaLIZ.LJ() == 1) {
                                toolbarBroadcastFunction = ToolbarBroadcastFunction.MIX_MINI_APP;
                            } else if (c1460190nzaLIZ.LJI() == 1) {
                                toolbarBroadcastFunction = ToolbarBroadcastFunction.MINI_GAME;
                            } else {
                                boolean z = LiveFlavorUtils.isDouyin;
                                toolbarBroadcastFunction = toolbarBroadcastFunction2;
                            }
                        } else {
                            toolbarBroadcastFunction = toolbarBroadcastFunction2;
                        }
                        C1460160nzX.LIZLLL(context, c1460190nzaLIZ, roomId, toolbarBroadcastFunction, toolbarBroadcastFunction2, new ALambdaS861S0100000_30(toolbarGroupPurchaseWidgetBehavior, 674), new ALambdaS503S0200000_30(toolbarGroupPurchaseWidgetBehavior, toolbarBroadcastFunction2, 131), AFLambdaS328S0000000_30.get$arr$(385));
                    }
                }
            }
        } else {
            if (!toolbarGroupPurchaseWidgetBehavior.j) {
                C2359291HGy.LIZLLL().sendLog("livesdk_life_groupbuy_icon_click", toolbarGroupPurchaseWidgetBehavior.k, new Object[0]);
            }
            toolbarGroupPurchaseWidgetBehavior.j = false;
            toolbarGroupPurchaseWidgetBehavior.LIZJ();
        }
        if (toolbarGroupPurchaseWidgetBehavior.a) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_STARTING_GROUP_PURCHASE_DOT_FOLD_SHOW;
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        } else {
            View view = toolbarGroupPurchaseWidgetBehavior.c;
            if (view != null) {
                view.setVisibility(8);
            }
            PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_STARTING_GROUP_PURCHASE_DOT_UNFOLD_SHOW;
            Boolean bool2 = Boolean.FALSE;
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, bool2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + toolbarGroupPurchaseWidgetBehavior.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.too42", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarGroupPurchaseWidgetBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Long lValueOf;
        String ownerUserIdString;
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.d = dataCenter;
        this.e = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        dataCenter.observe("data_live_mini_app_commerce_status", this, true);
        LifecycleOwner lifecycleOwner = null;
        IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        this.f = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.TOOLBAR_CONTROL_MESSAGE.getIntType(), this);
        }
        IMessageManager iMessageManager2 = this.f;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(3001, this);
        }
        Room room = DataCenterExtensionsKt.room(dataCenter);
        this.g = room;
        Map<String, String> map = this.k;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        ((HashMap) map).put("room_id", String.valueOf(lValueOf));
        Map<String, String> map2 = this.k;
        Room room2 = this.g;
        if (room2 != null) {
            ownerUserIdString = room2.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        ((HashMap) map2).put("anchor_id", String.valueOf(ownerUserIdString));
        Observable<C18485075s> observableObserveOn = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerJsEventSubscriber("local_life.live.anchor.explanation_card").observeOn(AndroidSchedulers.mainThread());
        DataCenter dataCenter2 = this.d;
        if (dataCenter2 != null) {
            lifecycleOwner = dataCenter2.lifecycleOwner;
        }
        ((InterfaceC918970Zue) observableObserveOn.as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1083), 482));
        this.b = view;
        if (!this.a) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4p__res_0x7f0ac739);
            this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                if (Intrinsics.areEqual(LivePluginProperties.LIVE_STARTING_GROUP_PURCHASE_DOT_UNFOLD_SHOW.LIZ(), Boolean.TRUE)) {
                    i = 0;
                } else {
                    i = 8;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
            }
        }
        LIZIZ(C1460160nzX.LIZ(this.d));
        Integer value = new SSettingKey<Integer>() { // from class: X.04VQ
        }.getValue();
        if (value == null || value.intValue() != 0) {
            String str = SimpleDateFormat.getDateInstance().format(new Date(System.currentTimeMillis()));
            String strLIZ = LivePluginProperties.LIVE_LOCAL_LIFE_CARD_BUBBLE_GUIDE_LAST_SHOW_DAY.LIZ();
            Integer numLIZ = LivePluginProperties.LIVE_LOCAL_LIFE_CARD_BUBBLE_GUIDE_LAST_SHOWN_TIMES.LIZ();
            if (!Intrinsics.areEqual(str, strLIZ) && numLIZ.intValue() < LOCAL_LIFE_CARD_SHOW_TOAST_MAX_FREQ_CONTROL.INSTANCE.getValue().intValue()) {
                this.h = Observable.timer(120L, TimeUnit.SECONDS).subscribe(new AConsumerS117S0100000_30(this, 484), RxUtil.LIZIZ);
            }
        }
        if (!this.a) {
            C2359291HGy.LIZLLL().sendLog("livesdk_life_groupbuy_icon_show", this.k, new Object[0]);
        }
    }
}
