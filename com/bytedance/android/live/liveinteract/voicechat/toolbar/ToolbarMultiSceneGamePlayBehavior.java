package com.bytedance.android.live.liveinteract.voicechat.toolbar;

import X.AbstractC1128204Mr;
import X.C078W;
import X.C078Z;
import X.C0Q6W;
import X.C0XNL;
import X.C12M5;
import X.C1637570sbg;
import X.C1888507Lc;
import X.C289910BHu;
import X.C309360Bxj;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1473450oKy;
import X.InterfaceC1702406ep;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.net.Uri;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.animator.AnimatorBuilder;
import com.bytedance.android.live.liveinteract.animator.LiveAnimator;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IGetLatestInteractResponse;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.config.RoomBattleOptionalSwitch;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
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
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS182S1100000_6;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ToolbarMultiSceneGamePlayBehavior implements C078W, Observer<KVData>, OnMessageListener {
    public View a;
    public Context b;
    public IRoom c;
    public DataCenter d;
    public View e;
    public final CompositeDisposable f = new CompositeDisposable();
    public Map<Long, Boolean> g;
    public ImageView h;
    public LiveAnimator i;
    public Function0<Unit> j;
    public IMessageManager k;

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
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarMultiSceneGamePlayBehavior.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void qd(AbstractC1128204Mr command) {
        Intrinsics.checkNotNullParameter(command, "command");
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, command);
        if ((command instanceof C078Z) && ((C078Z) command).LIZ == 0) {
            ALogger.w("ToolbarMultiSceneGamePlayBehavior", "ToolbarMultiSceneGamePlayBehavior VISIBLE");
            TalkRoomLogUtils.LJJIJ();
        }
    }

    public final void LIZIZ(long j) {
        Single<C12M5<IGetLatestInteractResponse>> latestInteract = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).getLatestInteract(j);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.f.add(latestInteract.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 68), 211), new AConsumerS94S0100000_6((Function1) AFLambdaS357S0000000_5.get$arr$(28), 211)));
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        Integer numValueOf;
        if (iMessage != null) {
            numValueOf = Integer.valueOf(iMessage.getIntType());
        } else {
            numValueOf = null;
        }
        int intType = MessageType.LINKER.getIntType();
        if (numValueOf != null && numValueOf.intValue() == intType && (iMessage instanceof ILinkerMessageBridge) && ((ILinkerMessageBridge) iMessage).getMType() == 2) {
            ALogger.e("ToolbarMultiSceneGamePlayBehavior", "cancelRingAnimation.星球结束等待动画");
            ImageView imageView = this.h;
            if (imageView != null) {
                UtilityKotlinExtentionsKt.LJIJI(imageView);
            }
            LiveAnimator liveAnimator = this.i;
            if (liveAnimator != null) {
                liveAnimator.cancel();
            }
            this.i = null;
            this.j = null;
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        IconBubbleCommand iconBubbleCommand;
        View view;
        InterfaceC1702406ep<InterfaceC1473450oKy<IconBubbleCommand>> interfaceC1702406epLIZIZ;
        InterfaceC1473450oKy<IconBubbleCommand> value;
        Object obj2;
        String str;
        Object obj3;
        KVData kVData = (KVData) obj;
        String key2 = null;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "cmd_show_self_waiting_behavior")) {
            if (!C309360Bxj.LIZLLL()) {
                Map map = (Map) kVData.getData();
                if (map != null) {
                    obj2 = map.get("play_mode");
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof String) {
                    str = (String) obj2;
                } else {
                    str = null;
                }
                if (map != null) {
                    obj3 = map.get("ringing");
                } else {
                    obj3 = null;
                }
                if (!(obj3 instanceof Boolean)) {
                    obj3 = null;
                }
                if (Intrinsics.areEqual(obj3, Boolean.TRUE)) {
                    if (this.i == null) {
                        ALogger.e("ToolbarMultiSceneGamePlayBehavior", "playRingAnimation.星球播放等待动画");
                        ImageView imageView = this.h;
                        if (imageView != null) {
                            UtilityKotlinExtentionsKt.LJIL(imageView);
                        }
                        AnimatorBuilder animatorBuilderLIZ = LiveAnimator.LIZ(this.h);
                        animatorBuilderLIZ.LIZ.LIZIZ = 1000L;
                        animatorBuilderLIZ.rotation(0.0f, 360.0f);
                        animatorBuilderLIZ.repeatMode(1);
                        animatorBuilderLIZ.repeatCount(-1);
                        LiveAnimator liveAnimatorBuild = animatorBuilderLIZ.build();
                        this.i = liveAnimatorBuild;
                        if (liveAnimatorBuild != null) {
                            liveAnimatorBuild.interpolator(new PathInterpolator(0.53f, 0.15f, 0.48f, 0.81f));
                        }
                        LiveAnimator liveAnimator = this.i;
                        if (liveAnimator != null) {
                            liveAnimator.start();
                        }
                        this.j = new ALambdaS182S1100000_6(str, this, 7);
                        return;
                    }
                    return;
                }
                if (this.i == null) {
                    return;
                }
                this.j = null;
                ALogger.e("ToolbarMultiSceneGamePlayBehavior", "cancelRingAnimation.星球结束等待动画");
                ImageView imageView2 = this.h;
                if (imageView2 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(imageView2);
                }
                LiveAnimator liveAnimator2 = this.i;
                if (liveAnimator2 != null) {
                    liveAnimator2.cancel();
                }
                this.i = null;
                this.j = null;
                return;
            }
            return;
        }
        if (kVData != null) {
            key2 = kVData.getKey();
        }
        if (!Intrinsics.areEqual(key2, "cmd_show_self_bubble_on_scene_game") || (iconBubbleCommand = (IconBubbleCommand) kVData.getData()) == null || (view = this.a) == null || (interfaceC1702406epLIZIZ = C309360Bxj.LJIILLIIL(this.d).LIZIZ()) == null || (value = interfaceC1702406epLIZIZ.getValue()) == null) {
            return;
        }
        int i = iconBubbleCommand.LJIIIZ;
        Context context = this.b;
        Intrinsics.checkNotNull(context);
        value.ZN0(iconBubbleCommand, i, value.M4(context, view), new ALambdaS528S0200000_3(iconBubbleCommand, view, 6));
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        IMessageManager iMessageManager = this.k;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.f.clear();
        dataCenter.removeObserver("cmd_show_self_waiting_behavior", this);
        dataCenter.removeObserver("cmd_show_self_bubble_on_scene_game", this);
        dataCenter.lambda$put$1("cmd_multi_scene_game_behavior_shown", Boolean.FALSE);
        ALogger.e("ToolbarMultiSceneGamePlayBehavior", "onUnload.星球icon卸载");
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.a = view;
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l3x);
        this.b = view.getContext();
        DataCenterMiddlewareExKt.middlewareCommon(dataCenter).isAnchor();
        this.c = DataCenterMiddlewareExKt.middlewareRoom(dataCenter);
        this.d = dataCenter;
        dataCenter.observe("cmd_show_self_waiting_behavior", this);
        dataCenter.observe("cmd_show_self_bubble_on_scene_game", this);
        dataCenter.lambda$put$1("cmd_multi_scene_game_behavior_shown", Boolean.TRUE);
        dataCenter.observe("cmd_show_self_bubble_on_openplatform_behavior", this);
        IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        this.k = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINKER.getKey(), this);
        }
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4p__res_0x7f0ac739);
        if (LiveInfraPluginProperties.LIVE_MULTI_SCENE_GAMEPLAY_TOOLBAR_RED_DOT.LIZ().booleanValue()) {
            View view2 = this.e;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        } else {
            View view3 = this.e;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        }
        ALogger.e("ToolbarMultiSceneGamePlayBehavior", "onLoad.星球icon可见");
    }

    public static void LIZ(ToolbarMultiSceneGamePlayBehavior toolbarMultiSceneGamePlayBehavior, View view) {
        long roomId;
        Object ownerUserIdString;
        IRoom value;
        IRoom value2;
        Function0<Unit> function0;
        toolbarMultiSceneGamePlayBehavior.getClass();
        String simpleName = null;
        if (((RoomBattleOptionalSwitch) C0Q6W.LLJJLIIIJLLLLLLLZ.getValue(null, C0Q6W.LIZ[148])).getInterceptEntrClick() && (function0 = toolbarMultiSceneGamePlayBehavior.j) != null) {
            function0.invoke();
        } else {
            String string = Uri.parse(C0Q6W.LJJJJL().getLynxScheme()).buildUpon().appendQueryParameter("url", C0Q6W.LJJJJL().getLynxUrl()).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(toolbarMultiSceneGamePlayBehavior.b, string);
            if (LiveInfraPluginProperties.LIVE_MULTI_SCENE_GAMEPLAY_TOOLBAR_RED_DOT.LIZ().booleanValue()) {
                Map<Long, Boolean> map = toolbarMultiSceneGamePlayBehavior.g;
                if (map != null) {
                    for (Map.Entry<Long, Boolean> entry : map.entrySet()) {
                        PluginProperty<SparseArray<Boolean>> pluginProperty = LiveInfraPluginProperties.LIVE_MULTI_SCENE_GAMEPLAY_TOOLBAR_RED_DOT_MAP;
                        SparseArray<Boolean> sparseArrayLIZ = pluginProperty.LIZ();
                        sparseArrayLIZ.put((int) entry.getKey().longValue(), Boolean.FALSE);
                        C289910BHu.LJ(pluginProperty, sparseArrayLIZ);
                    }
                }
                PluginProperty<Boolean> pluginProperty2 = LiveInfraPluginProperties.LIVE_MULTI_SCENE_GAMEPLAY_TOOLBAR_RED_DOT;
                Boolean bool = Boolean.FALSE;
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, bool);
                View view2 = toolbarMultiSceneGamePlayBehavior.e;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            ALogger.w("ToolbarMultiSceneGamePlayBehavior", "ToolbarMultiSceneGamePlayBehavior onClick");
            TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null && (value2 = room.getValue()) != null) {
                roomId = value2.getRoomId();
            } else {
                roomId = 0;
            }
            InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJ().getRoom();
            if (room2 == null || (value = room2.getValue()) == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
                ownerUserIdString = 0L;
            }
            TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
            linkedHashMap.put("room_id", String.valueOf(roomId));
            linkedHashMap.put("anchor_id", ownerUserIdString.toString());
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_connection_playmode_entry_click", linkedHashMap, IRoom.class);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(toolbarMultiSceneGamePlayBehavior.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.to.ToolbarMultiSceneGamePlayBehavior", "com_bytedance_android_live_liveinteract_voicechat_toolbar_ToolbarMultiSceneGamePlayBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
