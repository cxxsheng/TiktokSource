package com.bytedance.android.live.broadcast.toolbar;

import X.AbstractC1128204Mr;
import X.AbstractC1443570nYm;
import X.AbstractC1799506uU;
import X.C04YG;
import X.C06BI;
import X.C06RT;
import X.C078W;
import X.C07AX;
import X.C07BQ;
import X.C07BU;
import X.C1438100nPx;
import X.C1484910odS;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1673506aA;
import X.C1713006gX;
import X.C1770006pj;
import X.C18521077c;
import X.C19845312e0;
import X.C2359291HGy;
import X.C289910BHu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1419010mvA;
import X.InterfaceC1443380nYT;
import X.InterfaceC1473450oKy;
import X.InterfaceC1702406ep;
import X.InterfaceC18593079w;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS269S0200000_3;
import Y.AConsumerS91S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.broadcast.api.BubblePosition;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarMoreDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubble;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.message.model.AnchorCommonBubbleMessage;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ItemBubbleInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ToolbarBroadcastEffectBehavior extends AbstractC1799506uU implements OnMessageListener {
    public C1438100nPx b;
    public Context c;
    public DataCenter d;
    public IMessageManager f;
    public View h;
    public boolean j;
    public Sticker k;
    public final ArrayList<ToolbarButton> e = new ArrayList<>();
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 10));
    public final CompositeDisposable i = new CompositeDisposable();

    @Override // X.AbstractC1799506uU
    public final int LJ() {
        return R.id._4p__res_0x7f0ac739;
    }

    @Override // X.AbstractC1799506uU, X.C078W
    public final RedDot q() {
        if (LiveEffectSettings.LIVE_EFFECT_BEAUTY_PANEL_UPGRADE_CONFIG.getValue().LIZ()) {
            return null;
        }
        RedDot redDot = C1770006pj.LIZ;
        return C1770006pj.LJJIFFI;
    }

    @Override // X.AbstractC1799506uU, X.C078W
    public final boolean showRedDot() {
        InterfaceC1443380nYT broadcastDotManager;
        boolean zAreEqual;
        if (!C06BI.LIZ.getValue().booleanValue()) {
            return false;
        }
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        View view = null;
        if (iBroadcastService != null) {
            broadcastDotManager = iBroadcastService.getBroadcastDotManager();
        } else {
            broadcastDotManager = null;
        }
        if (broadcastDotManager != null) {
            zAreEqual = Intrinsics.areEqual(broadcastDotManager.LIZIZ("room_toolbar_anchor", "40", new WeakReference<>(this)), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            View view2 = this.h;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                view = view2;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4p__res_0x7f0ac739);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            if (broadcastDotManager != null) {
                broadcastDotManager.LIZLLL("room_toolbar_anchor", "40");
            }
        } else {
            View view3 = this.h;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                view = view3;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4p__res_0x7f0ac739);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(4);
                return zAreEqual;
            }
        }
        return zAreEqual;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJFF(view, this);
        } else {
            OperateMonitor.onClick(view, ToolbarBroadcastEffectBehavior.class.getName());
            LJFF(view, this);
        }
    }

    public final void onEvent(C07BQ c07bq) {
        if (c07bq != null) {
            View view = this.h;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view = null;
            }
            view.performClick();
            ((LiveToolbarMoreDialog) this.g.getValue()).setHighLight(c07bq.LIZ);
        }
    }

    public final void onEvent(C07BU c07bu) {
        if (c07bu != null) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_SOUND_EFFECT_SHOW_GUIDE_POPUP;
            if (pluginProperty.LIZ().booleanValue()) {
                C289910BHu.LJ(pluginProperty, Boolean.FALSE);
                View view = this.h;
                View view2 = null;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view = null;
                }
                View viewInflate = LayoutInflater.from(view.getContext()).inflate(R.layout.__res_0x7f0d4213, (ViewGroup) null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS41S0100000_3(this, 26));
                View view3 = this.h;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view3 = null;
                }
                C1438100nPx c1438100nPx = new C1438100nPx(view3.getContext());
                c1438100nPx.d = viewInflate;
                c1438100nPx.e = 0;
                c1438100nPx.l = true;
                c1438100nPx.n = true;
                c1438100nPx.f6901m = 5L;
                c1438100nPx.LIZ();
                this.b = c1438100nPx;
                View view4 = this.h;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                } else {
                    view2 = view4;
                }
                c1438100nPx.LJIIIIZZ(view2, 1, 1, C1621630sBy.LIZJ(42.0f), C1621630sBy.LIZJ(-4.0f));
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        Integer numValueOf;
        AnchorCommonBubbleMessage anchorCommonBubbleMessage;
        ItemBubbleInfo itemBubbleInfo;
        IBroadcastService iBroadcastService;
        InterfaceC18593079w broadcastBubbleManager;
        View view = null;
        if (iMessage != null) {
            numValueOf = Integer.valueOf(iMessage.getIntType());
        } else {
            numValueOf = null;
        }
        int intType = MessageType.ANCHOR_COMMON_BUBBLE_MESSAGE.getIntType();
        if (numValueOf != null && numValueOf.intValue() == intType && (iMessage instanceof AnchorCommonBubbleMessage) && (anchorCommonBubbleMessage = (AnchorCommonBubbleMessage) iMessage) != null && (itemBubbleInfo = anchorCommonBubbleMessage.b) != null && Intrinsics.areEqual(itemBubbleInfo.getShowItemId(), "40") && (iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null && (broadcastBubbleManager = iBroadcastService.getBroadcastBubbleManager()) != null) {
            Context context = this.c;
            View view2 = this.h;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                view = view2;
            }
            broadcastBubbleManager.LIZ(context, view, itemBubbleInfo, "room_toolbar_anchor", BubblePosition.Top);
        }
    }

    @Override // X.AbstractC1799506uU, X.C078W
    public final void qd(AbstractC1128204Mr command) {
        InterfaceC1702406ep<InterfaceC1473450oKy<IconBubbleCommand>> interfaceC1702406epBn1;
        InterfaceC1473450oKy<IconBubbleCommand> value;
        Intrinsics.checkNotNullParameter(command, "command");
        Context context = this.c;
        if (context != null && (command instanceof IconBubbleCommand)) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.d;
            View view = null;
            if (dataCenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter = null;
            }
            c04yg.getClass();
            RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
            if (roomContextLIZ != null && (interfaceC1702406epBn1 = roomContextLIZ.bn1()) != null && (value = interfaceC1702406epBn1.getValue()) != null) {
                int i = ((IconBubbleCommand) command).LJIIIZ;
                View view2 = this.h;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                } else {
                    view = view2;
                }
                value.cf0(command, i, new ToolbarBubble(context, view), AFLambdaS299S0000000_3.get$arr$(199));
            }
        }
    }

    public final void LJI(Sticker sticker) {
        IImageModel iImageModelLJ;
        C1484910odS icon;
        this.k = sticker;
        View view = null;
        if (sticker != null && (icon = sticker.getIcon()) != null) {
            iImageModelLJ = icon.LJ();
        } else {
            iImageModelLJ = null;
        }
        if (iImageModelLJ == null) {
            View view2 = this.h;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view2 = null;
            }
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ete);
            if (imageView != null) {
                imageView.setImageDrawable(null);
                imageView.setBackgroundResource(R.drawable.__res_0x7f086953);
            }
            this.j = false;
            return;
        }
        View view3 = this.h;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            view = view3;
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ete);
        if (imageView2 != null) {
            imageView2.setBackgroundResource(0);
            ImageUtil.LJ(imageView2, iImageModelLJ, 0);
        }
        this.j = true;
        HashMap map = new HashMap();
        map.put("event_page", "live_take_detail");
        map.put("sticker_type", sticker.getStickerType().getTypeName());
        map.put("sticker_id", String.valueOf(sticker.getId()));
        C2359291HGy.LIZLLL().sendLog("livesdk_live_sticker_prior_disclosure_icon_show", map, Room.class);
    }

    @Override // X.AbstractC1799506uU, X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (((Dialog) this.g.getValue()).isShowing()) {
            ((LiveToolbarMoreDialog) this.g.getValue()).dismiss();
        }
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        this.i.dispose();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(android.view.View r7, com.bytedance.android.live.broadcast.toolbar.ToolbarBroadcastEffectBehavior r8) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.toolbar.ToolbarBroadcastEffectBehavior.LJFF(android.view.View, com.bytedance.android.live.broadcast.toolbar.ToolbarBroadcastEffectBehavior):void");
    }

    @Override // X.AbstractC1799506uU, X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        boolean zAreEqual;
        Sticker value;
        InterfaceC1162704Zy<Sticker> interfaceC1162704ZyWn1;
        Observable<AbstractC1443570nYm<Sticker>> observableOnValueChanged;
        InterfaceC1162704Zy<Sticker> interfaceC1162704ZyWn12;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        super.LLLLLLIL(view, dataCenter);
        view.setId(R.id._09s_res_0x7f0ab118);
        SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.android.live.broadcast.toolbar.ToolbarBroadcastEffectBehavior.onLoad()");
        this.d = dataCenter;
        this.h = view;
        this.c = view.getContext();
        this.e.clear();
        ArrayList<ToolbarButton> arrayList = this.e;
        C1713006gX.LIZLLL().getClass();
        arrayList.addAll(((C07AX) C19845312e0.LIZIZ(C07AX.class)).LIZLLL(dataCenter));
        if (C18521077c.LIZ.getValue().booleanValue()) {
            ArrayList<ToolbarButton> arrayList2 = this.e;
            ToolbarButton toolbarButton = ToolbarButton.AUDIO;
            if (arrayList2.contains(toolbarButton)) {
                C06RT c06rtLIZJ = C1673506aA.LIZJ();
                ExtendedToolbarButton extendedToolbarButtonExtended = toolbarButton.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended, "extended(...)");
                c06rtLIZJ.LIZIZ(extendedToolbarButtonExtended, new C078W() { // from class: X.06PG
                    @Override // X.C078W
                    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void LLLLLLIL(View view2, DataCenter dataCenter2) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view2, dataCenter2);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void j0(View view2, DataCenter dataCenter2) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view2, dataCenter2);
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
                    public final void onClick(View view2) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, C06PG.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(C06PG c06pg, View view2) {
                        String simpleName;
                        c06pg.getClass();
                        RxBus.LIZJ().LIZ(new C06PH());
                        HashMap map = new HashMap();
                        map.put("event_page", "live_take_detail");
                        C2359291HGy.LIZLLL().sendLog("livesdk_live_take_sound_click", map, Room.class);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c06pg.toString());
                                sb.append(',');
                                if (view2 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ref1.ToolbarGameAudioBehavior", "com_bytedance_android_live_broadcast_refactoring_ToolbarGameAudioBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
        InterfaceC1443380nYT broadcastDotManager = null;
        if (LiveEffectSettings.LIVE_EFFECT_ENABLE_PERMEATE_STICKER_STRATEGY_UPGRADE.getValue().booleanValue()) {
            RoomContext.R9.getClass();
            RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
            if (roomContextLIZ != null && (interfaceC1162704ZyWn12 = roomContextLIZ.Wn1()) != null) {
                value = interfaceC1162704ZyWn12.getValue();
            } else {
                value = null;
            }
            this.k = value;
            if (value != null) {
                LJI(value);
            }
            if (roomContextLIZ != null && (interfaceC1162704ZyWn1 = roomContextLIZ.Wn1()) != null && (observableOnValueChanged = interfaceC1162704ZyWn1.onValueChanged()) != null) {
                observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 20), 14));
            }
        }
        this.i.add(RxBus.LIZJ().LIZIZ(C07BQ.class).subscribe(new AConsumerS91S0100000_3(this, 12)));
        this.i.add(RxBus.LIZJ().LIZIZ(C07BU.class).subscribe(new AConsumerS91S0100000_3(this, 13)));
        this.i.add(((InterfaceC1419010mvA) Single.timer(3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ((FragmentActivity) this.c))).LIZ(new AConsumerS269S0200000_3(view, this, 1)));
        IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        this.f = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.ANCHOR_COMMON_BUBBLE_MESSAGE.getIntType(), this);
        }
        if (C06BI.LIZ.getValue().booleanValue()) {
            showRedDot();
            return;
        }
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null) {
            broadcastDotManager = iBroadcastService.getBroadcastDotManager();
        }
        if (broadcastDotManager != null) {
            zAreEqual = Intrinsics.areEqual(broadcastDotManager.LIZIZ("room_toolbar_anchor", "40", new WeakReference<>(this)), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4p__res_0x7f0ac739);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            broadcastDotManager.LIZLLL("room_toolbar_anchor", "40");
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4p__res_0x7f0ac739);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(4);
    }
}
