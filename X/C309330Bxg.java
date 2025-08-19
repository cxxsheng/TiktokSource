package X;

import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.animator.AnimatorBuilder;
import com.bytedance.android.live.liveinteract.animator.LiveAnimator;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.config.RoomBattleOptionalSwitch;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.reddot.RedDot;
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
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS182S1100000_6;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bxg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309330Bxg implements C078W, Observer<KVData>, OnMessageListener {
    public View a;
    public Context b;
    public IRoom c;
    public DataCenter d;
    public View e;
    public final CompositeDisposable f = new CompositeDisposable();
    public ImageView g;
    public LiveAnimator h;
    public Function0<Unit> i;
    public IMessageManager j;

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
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    @Override // X.C078W
    public final void setAlpha(float f) {
        View view = this.a;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C309330Bxg.class.getName());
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

    public static void LIZIZ(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        TalkRoomLogUtils.LLFF(linkedHashMap);
        linkedHashMap.put("request_page", "interact_panel");
        linkedHashMap.put("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType());
        linkedHashMap.put("action_type", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_chatroom_link_room_icon", linkedHashMap, IRoom.class);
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
            ImageView imageView = this.g;
            if (imageView != null) {
                UtilityKotlinExtentionsKt.LJIJI(imageView);
            }
            LiveAnimator liveAnimator = this.h;
            if (liveAnimator != null) {
                liveAnimator.cancel();
            }
            this.h = null;
            this.i = null;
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
                if (this.h == null) {
                    ALogger.e("ToolbarMultiSceneGamePlayBehavior", "playRingAnimation.星球播放等待动画");
                    ImageView imageView = this.g;
                    if (imageView != null) {
                        UtilityKotlinExtentionsKt.LJIL(imageView);
                    }
                    AnimatorBuilder animatorBuilderLIZ = LiveAnimator.LIZ(this.g);
                    animatorBuilderLIZ.LIZ.LIZIZ = 1000L;
                    animatorBuilderLIZ.rotation(0.0f, 360.0f);
                    animatorBuilderLIZ.repeatMode(1);
                    animatorBuilderLIZ.repeatCount(-1);
                    LiveAnimator liveAnimatorBuild = animatorBuilderLIZ.build();
                    this.h = liveAnimatorBuild;
                    if (liveAnimatorBuild != null) {
                        liveAnimatorBuild.interpolator(new PathInterpolator(0.53f, 0.15f, 0.48f, 0.81f));
                    }
                    LiveAnimator liveAnimator = this.h;
                    if (liveAnimator != null) {
                        liveAnimator.start();
                    }
                    this.i = new ALambdaS182S1100000_6(str, this, 8);
                    return;
                }
                return;
            }
            if (this.h == null) {
                return;
            }
            this.i = null;
            ALogger.e("ToolbarMultiSceneGamePlayBehavior", "cancelRingAnimation.星球结束等待动画");
            ImageView imageView2 = this.g;
            if (imageView2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(imageView2);
            }
            LiveAnimator liveAnimator2 = this.h;
            if (liveAnimator2 != null) {
                liveAnimator2.cancel();
            }
            this.h = null;
            this.i = null;
            return;
        }
        if (kVData != null) {
            key2 = kVData.getKey();
        }
        if (!Intrinsics.areEqual(key2, "cmd_show_self_bubble_on_room_link") || (iconBubbleCommand = (IconBubbleCommand) kVData.getData()) == null || (view = this.a) == null || (interfaceC1702406epLIZIZ = C309360Bxj.LJIILLIIL(this.d).LIZIZ()) == null || (value = interfaceC1702406epLIZIZ.getValue()) == null) {
            return;
        }
        int i = iconBubbleCommand.LJIIIZ;
        Context context = this.b;
        Intrinsics.checkNotNull(context);
        value.ZN0(iconBubbleCommand, i, value.M4(context, view), new ALambdaS528S0200000_3(iconBubbleCommand, view, 7));
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        IMessageManager iMessageManager = this.j;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.f.clear();
        dataCenter.removeObserver("cmd_show_self_waiting_behavior", this);
        dataCenter.removeObserver("cmd_show_self_bubble_on_room_link", this);
        dataCenter.lambda$put$1("cmd_multi_room_link_behavior_shown", Boolean.FALSE);
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.a = view;
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l3x);
        this.b = view.getContext();
        DataCenterMiddlewareExKt.middlewareCommon(dataCenter).isAnchor();
        this.c = DataCenterMiddlewareExKt.middlewareRoom(dataCenter);
        this.d = dataCenter;
        dataCenter.observe("cmd_show_self_waiting_behavior", this);
        dataCenter.observe("cmd_show_self_bubble_on_room_link", this);
        dataCenter.lambda$put$1("cmd_multi_room_link_behavior_shown", Boolean.TRUE);
        IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        this.j = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINKER.getKey(), this);
        }
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4p__res_0x7f0ac739);
        LIZIZ("show");
    }

    public static void LIZ(C309330Bxg c309330Bxg, View view) {
        Function0<Unit> function0;
        c309330Bxg.getClass();
        String simpleName = null;
        if (((RoomBattleOptionalSwitch) C0Q6W.LLJJLIIIJLLLLLLLZ.getValue(null, C0Q6W.LIZ[148])).getInterceptEntrClick() && (function0 = c309330Bxg.i) != null) {
            function0.invoke();
        } else {
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).clickLinkRoomFightIcon(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("request_page", "link_room_icon")));
            LIZIZ("click");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c309330Bxg.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.to.ToolbarRoomBattleBehavior", "com_bytedance_android_live_liveinteract_voicechat_toolbar_ToolbarRoomBattleBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
