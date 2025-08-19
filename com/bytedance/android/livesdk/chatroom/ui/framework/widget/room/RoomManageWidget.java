package com.bytedance.android.livesdk.chatroom.ui.framework.widget.room;

import O.O;
import X.AbstractC1554105w0;
import X.C060I;
import X.C1456850nuC;
import X.C1456860nuD;
import X.C1481430oXq;
import X.C1486070ofK;
import X.C1536305t8;
import X.C1551605vb;
import X.C1553705vw;
import X.C1554605w5;
import X.C1559005wn;
import X.C1566205xx;
import X.C1572805z1;
import X.C1596160rWt;
import X.C1621630sBy;
import X.C1621690sC4;
import X.C1630906Ka;
import X.C1631206Kd;
import X.C1633706Lc;
import X.C2359291HGy;
import X.C2537109qA;
import X.C2575609wN;
import X.C289910BHu;
import X.InterfaceC1162204Zt;
import X.InterfaceC1409230mfO;
import X.InterfaceC1519505qQ;
import X.InterfaceC1525505rO;
import X.InterfaceC1537605tL;
import X.InterfaceC1540405tn;
import X.InterfaceC1551405vZ;
import X.InterfaceC1558805wl;
import X.InterfaceC1570205yb;
import X.InterfaceC1572905z2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.scope.BroadcastGlobalScope;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.ApmTraceEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.ui.EnterRoomAuthCompactManager;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.common.AnchorPauseTipsView;
import com.bytedance.android.livesdk.config.setting.NewBroadcastSharedConfig;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.TextMessageTracer;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.message.model.ControlMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.jsb.IExternalBrowserService;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public class RoomManageWidget extends MiddlewareRoomWidget implements InterfaceC1570205yb, InterfaceC1551405vZ, Observer<KVData>, OnMessageListener {
    public InterfaceC1540405tn a;
    public InterfaceC1558805wl b;
    public AnchorPauseTipsView c;
    public View d;
    public InterfaceC1525505rO e;
    public boolean f;
    public boolean g;
    public C1559005wn h;
    public EnterRoomAuthCompactManager i;
    public InterfaceC1519505qQ j;
    public final CompositeDisposable k = new CompositeDisposable();

    public void Bh() {
    }

    public void Ch() {
    }

    public void Dh() {
    }

    public void Kg(C1481430oXq remindMessage) {
        Intrinsics.checkNotNullParameter(remindMessage, "remindMessage");
    }

    public void Lg() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    public void stopLive() {
    }

    public void uh(ControlMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public void vh(ControlMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public void wh(String str) {
    }

    public void xh(String str, int i, String str2) {
    }

    public void zh() {
    }

    public final AbstractC1554105w0 Jg() {
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null) {
            AbstractC1554105w0 abstractC1554105w0Tk0 = interfaceC1540405tn.tk0();
            if (abstractC1554105w0Tk0 instanceof AbstractC1554105w0) {
                return abstractC1554105w0Tk0;
            }
            return null;
        }
        return null;
    }

    public final Room getRoom() {
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null) {
            return interfaceC1540405tn.getRoom();
        }
        return null;
    }

    public final boolean isPortraitView() {
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.LP0()) {
            return true;
        }
        InterfaceC1540405tn interfaceC1540405tn2 = this.a;
        if (interfaceC1540405tn2 != null && interfaceC1540405tn2.isAudiencePortrait()) {
            return true;
        }
        return false;
    }

    public final InterfaceC1519505qQ Ig() {
        Fragment fragment;
        Room room;
        if (this.j == null) {
            InterfaceC1540405tn interfaceC1540405tn = this.a;
            InterfaceC1519505qQ interfaceC1519505qQCreateCoverController = null;
            if (interfaceC1540405tn == null || (fragment = interfaceC1540405tn.getFragment()) == null || (room = getRoom()) == null) {
                return null;
            }
            if (NewBroadcastSharedConfig.LIZ()) {
                ScopeManager scopeManager = ScopeManager.LIZ;
                BroadcastGlobalScope.Companion companion = BroadcastGlobalScope.Companion;
                scopeManager.getClass();
                InterfaceC1409230mfO interfaceC1409230mfO = (InterfaceC1409230mfO) ScopeManager.LJFF(companion, InterfaceC1409230mfO.class);
                if (interfaceC1409230mfO != null) {
                    interfaceC1519505qQCreateCoverController = interfaceC1409230mfO.LIZ(fragment, room);
                }
                this.j = interfaceC1519505qQCreateCoverController;
            } else {
                IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
                if (iBroadcastService != null) {
                    interfaceC1519505qQCreateCoverController = iBroadcastService.createCoverController(fragment, room);
                }
                this.j = interfaceC1519505qQCreateCoverController;
            }
        }
        return this.j;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        IMessageManager iMessageManager;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        zh();
        stopLive();
        this.k.dispose();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            iMessageManager.removeMessageListener(this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.removeObserver(this);
        }
        C1559005wn c1559005wn = this.h;
        if (c1559005wn != null) {
            IMessageManager iMessageManager2 = c1559005wn.c;
            if (iMessageManager2 != null) {
                iMessageManager2.removeMessageListener(c1559005wn);
            }
            c1559005wn.a = null;
        }
        this.h = null;
        this.i = null;
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null) {
            interfaceC1572905z2LIZ.LIZIZ(InterfaceC1570205yb.class);
        }
        this.a = null;
        this.b = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        LiveMode liveMode;
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        IMessageManager iMessageManager;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.a = C1572805z1.LIZIZ(getComponentContext());
        this.b = C1572805z1.LJI(getComponentContext());
        th();
        runWithRoomEntered(new ALambdaS887S0100000_3(this, 532));
        MiddlewareRoomContext middlewareRoomContext = getMiddlewareRoomContext();
        if ((middlewareRoomContext instanceof RoomContext) && middlewareRoomContext != null && middlewareRoomContext.cm1().getValue().intValue() == 4) {
            middlewareRoomContext.cm1().setValue(5);
        }
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null) {
            liveMode = interfaceC1540405tn.getLiveMode();
        } else {
            liveMode = null;
        }
        Room room = getRoom();
        if (liveMode != LiveMode.AUDIO) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GEN_PLAY_OPEN;
            boolean z = true;
            if (room == null || (!room.replay && !room.highlight)) {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, boolValueOf);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observeForever("cmd_widget_loaded", this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observe("live_render_view_params", this);
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null && (iMessageManager = (IMessageManager) dataCenter3.get("data_message_manager", (String) null)) != null) {
            iMessageManager.addMessageListener(MessageType.REMIND.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.COVER_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.MEMBER.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.ROOM_CHALLENGE_MESSAGE.getIntType(), this);
        }
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null) {
            interfaceC1572905z2LIZ.LIZ(InterfaceC1570205yb.class, this);
        }
    }

    public void th() {
        AnchorPauseTipsView anchorPauseTipsViewLr0;
        InterfaceC1525505rO liveStatusErrorView;
        View view;
        DataCenter dataCenter;
        VideoViewParams videoViewParams;
        InterfaceC1525505rO interfaceC1525505rO;
        FrameLayout frameLayoutIy0;
        InterfaceC1558805wl interfaceC1558805wl = this.b;
        if (interfaceC1558805wl != null) {
            anchorPauseTipsViewLr0 = interfaceC1558805wl.lr0();
        } else {
            anchorPauseTipsViewLr0 = null;
        }
        this.c = anchorPauseTipsViewLr0;
        if (anchorPauseTipsViewLr0 != null) {
            int iDip2Px = (int) UIUtils.dip2Px(anchorPauseTipsViewLr0.getContext(), 96.0f);
            anchorPauseTipsViewLr0.updateIconSize(iDip2Px, iDip2Px);
            anchorPauseTipsViewLr0.H1(0.0f, R.drawable.__res_0x7f086ce7, false);
        }
        IPullStreamService iPullStreamService = (IPullStreamService) ServiceManager.getService(IPullStreamService.class);
        if (iPullStreamService != null) {
            Context context = getContext();
            LivePlayerScene.LIZ.getClass();
            liveStatusErrorView = iPullStreamService.getLiveStatusErrorView(context, LivePlayerScene.LIZIZ);
        } else {
            liveStatusErrorView = null;
        }
        this.e = liveStatusErrorView;
        if (liveStatusErrorView != null) {
            view = liveStatusErrorView.getView();
        } else {
            view = null;
        }
        this.d = view;
        if (view != null) {
            InterfaceC1558805wl interfaceC1558805wl2 = this.b;
            if (interfaceC1558805wl2 != null) {
                frameLayoutIy0 = interfaceC1558805wl2.Iy0();
            } else {
                frameLayoutIy0 = null;
            }
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (frameLayoutIy0 != null) {
                frameLayoutIy0.addView(view, layoutParams);
            }
        }
        if (isPortraitView() && this.e != null && (dataCenter = this.dataCenter) != null && (videoViewParams = (VideoViewParams) dataCenter.get("live_render_view_params", (String) null)) != null && (interfaceC1525505rO = this.e) != null) {
            interfaceC1525505rO.ya(videoViewParams.a, videoViewParams.b, videoViewParams.c);
        }
        UIUtils.setViewVisibility(this.d, 8);
    }

    public static void Eh(ControlMessage controlMessage) {
        if (controlMessage == null) {
            return;
        }
        RxBus rxBusLIZJ = RxBus.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msg's action is ");
        sb.append(controlMessage.getAction());
        sb.append(", time is ");
        sb.append(System.currentTimeMillis());
        sb.append(", id is ");
        sb.append(controlMessage.getMessageId());
        rxBusLIZJ.LIZ(new ApmTraceEvent("roomStatus", StringBuilderCache.release(sb)));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        InterfaceC1525505rO interfaceC1525505rO;
        KVData kVData = (KVData) obj;
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.Qj0() && kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
            if (iHashCode != -1882223254) {
                if (iHashCode == -1836833765 && key.equals("cmd_widget_loaded") && C1536305t8.LIZ(kVData)) {
                    if (!this.g) {
                        C1559005wn c1559005wn = new C1559005wn(this.dataCenter);
                        this.h = c1559005wn;
                        c1559005wn.LIZ(this);
                        this.g = true;
                    }
                    Bh();
                    Ch();
                    Dh();
                    return;
                }
                return;
            }
            if (!key.equals("live_render_view_params")) {
                return;
            }
            VideoViewParams videoViewParams = (VideoViewParams) kVData.getData();
            if (!isPortraitView() || videoViewParams == null || (interfaceC1525505rO = this.e) == null) {
                return;
            }
            interfaceC1525505rO.ya(videoViewParams.a, videoViewParams.b, videoViewParams.c);
        }
    }

    @Override // X.InterfaceC1551405vZ
    public final void onControlMessage(ControlMessage message) {
        Room room;
        boolean z;
        InterfaceC1540405tn interfaceC1540405tn;
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC1540405tn interfaceC1540405tn2 = this.a;
        if (interfaceC1540405tn2 == null || !interfaceC1540405tn2.Qj0() || (room = getRoom()) == null) {
            return;
        }
        long action = message.getAction();
        if (3 == action) {
            wh("control_message_action_end");
            Eh(message);
            LiveEvent liveEvent = new LiveEvent(7);
            liveEvent.setRoom(room);
            liveEvent.setMessage(message);
            RxBus.LIZJ().LIZ(liveEvent);
        } else if (4 == action) {
            LiveEvent liveEvent2 = new LiveEvent(7);
            liveEvent2.setRoom(room);
            liveEvent2.setMessage(message);
            RxBus.LIZJ().LIZ(liveEvent2);
            if (room.isMediaRoom() && ((interfaceC1540405tn = this.a) == null || !interfaceC1540405tn.LP0())) {
                z = true;
            } else {
                z = false;
            }
            if (!StringUtils.isEmpty(message.getTips()) && !z) {
                ToastUtil.centerToast(message.getTips(), 1);
            }
            xh("control_message_room_banned", 0, message.getTips());
        } else if (1 == action) {
            uh(message);
            Eh(message);
        } else if (2 == action) {
            vh(message);
            Eh(message);
        }
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebcastControlMessage: ");
        sb.append(message.getMessageId());
        TextMessageTracer.LJJIFFI(StringBuilderCache.release(sb));
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        Room room;
        DataCenter dataCenter;
        InterfaceC1540405tn interfaceC1540405tn;
        LayerContext componentContext;
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        InterfaceC1537605tL interfaceC1537605tL;
        MiddlewareRoomContext middlewareRoomContext;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtCm1;
        long id = 0;
        String idStr = null;
        if (iMessage instanceof C1481430oXq) {
            C1481430oXq c1481430oXq = (C1481430oXq) iMessage;
            InterfaceC1540405tn interfaceC1540405tn2 = this.a;
            if (interfaceC1540405tn2 != null && interfaceC1540405tn2.Qj0() && (room = getRoom()) != null && (dataCenter = this.dataCenter) != null && (interfaceC1540405tn = this.a) != null) {
                C1551605vb c1551605vb = C1551605vb.LIZ;
                if (c1551605vb.getValue().LJ()) {
                    C1554605w5.LIZ(c1481430oXq);
                }
                int i = c1481430oXq.b;
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                if (i != 15) {
                                    if (i != 16) {
                                        if (8 - i == 0 && (middlewareRoomContext = getMiddlewareRoomContext()) != null && (interfaceC1162204ZtCm1 = middlewareRoomContext.cm1()) != null) {
                                            interfaceC1162204ZtCm1.setValue(6);
                                            return;
                                        }
                                        return;
                                    }
                                }
                            } else {
                                InterfaceC1519505qQ interfaceC1519505qQIg = Ig();
                                if (interfaceC1519505qQIg == null) {
                                    return;
                                }
                                interfaceC1519505qQIg.LIZIZ(c1481430oXq, interfaceC1540405tn.getLiveMode());
                                return;
                            }
                        } else {
                            if (c1481430oXq.n == null) {
                                return;
                            }
                            if (C1553705vw.LIZ(getRoom(), getMiddlewareRoomContext()) && (componentContext = getComponentContext()) != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null && (interfaceC1537605tL = (InterfaceC1537605tL) interfaceC1572905z2LIZ.getAbility(InterfaceC1537605tL.class)) != null && interfaceC1537605tL.Dz(Jg(), c1481430oXq)) {
                                return;
                            }
                            try {
                                if (c1551605vb.getValue().LIZLLL() && c1481430oXq.c >= 2 && !TextUtils.isEmpty(c1481430oXq.d)) {
                                    Uri.Builder builderBuildUpon = Uri.parse(c1481430oXq.d).buildUpon();
                                    if (!TextUtils.isEmpty(c1481430oXq.e)) {
                                        builderBuildUpon.appendQueryParameter("mega_object", c1481430oXq.e);
                                    }
                                    ILiveActionHandler iLiveActionHandler = (ILiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
                                    if (iLiveActionHandler == null) {
                                        return;
                                    }
                                    iLiveActionHandler.handle(getContext(), builderBuildUpon.build().toString());
                                    return;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.fra1.w.r.RoomManageWidget", "showRemindNoticeDialog", "java/lang/Exception", ProfileManager.VERSION);
                                ALogger.e("RoomManageWidget", O.C("handleLimitTimeShied: ", e.getMessage()));
                            }
                            C1456850nuC c1456850nuC = new C1456850nuC(getContext(), 1);
                            c1456850nuC.LIZ.LIZJ = R.layout.__res_0x7f0d3a8f;
                            c1456850nuC.LJII(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086aa4));
                            c1456850nuC.LIZ.LJFF = C1596160rWt.LJII(c1481430oXq.f3393m, "", false).toString();
                            String string = C1596160rWt.LJII(c1481430oXq.n, "", false).toString();
                            C1456860nuD c1456860nuD = c1456850nuC.LIZ;
                            c1456860nuD.LJI = string;
                            c1456860nuD.LJIJI = false;
                            c1456860nuD.LJIJJ = false;
                            c1456850nuC.LJIIIIZZ(C1621630sBy.LJJIII(R.string.__res_0x7f11b8ef), new DialogInterface.OnClickListener() { // from class: X.05tM
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialog, int i2) {
                                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                                    dialog.dismiss();
                                }
                            });
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c1456850nuC.LIZ());
                            C2359291HGy.LIZLLL().sendLog("livesdk_feedback_alert_show");
                            return;
                        }
                    }
                    if (!this.f) {
                        if (room.isLiveTypeAudio()) {
                            UIUtils.setViewVisibility(this.c, 8);
                        } else {
                            InterfaceC1525505rO interfaceC1525505rO = this.e;
                            if (interfaceC1525505rO != null) {
                                interfaceC1525505rO.setIllegalStatus(false);
                            }
                            UIUtils.setViewVisibility(this.d, 8);
                        }
                        Ah(false, "live illegal deblock from RemindMessage.");
                    }
                    C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(dataCenter.hashCode()));
                    if (c1631206KdLIZ != null) {
                        c1631206KdLIZ.LIZIZ(new C060I(c1481430oXq));
                    }
                    room.setMosaicStatus(0);
                    IRoomOthersData roomOthers = room.getRoomOthers();
                    if (roomOthers != null) {
                        roomOthers.setMV(0L);
                    }
                    AbstractC1554105w0 abstractC1554105w0Jg = Jg();
                    if (abstractC1554105w0Jg != null) {
                        abstractC1554105w0Jg.LIZ(c1481430oXq);
                    }
                    ((IExternalBrowserService) ServiceManager.LJIIJ(IExternalBrowserService.class)).enqueueEvent("illegal_live_deblock", new JSONObject());
                    return;
                }
                Kg(c1481430oXq);
                C1631206Kd c1631206KdLIZ2 = C1630906Ka.LIZ(Integer.valueOf(dataCenter.hashCode()));
                if (c1631206KdLIZ2 == null) {
                    return;
                }
                c1631206KdLIZ2.LIZIZ(new C060I(c1481430oXq));
                return;
            }
            return;
        }
        if (iMessage instanceof C2537109qA) {
            C2537109qA c2537109qA = (C2537109qA) iMessage;
            InterfaceC1519505qQ interfaceC1519505qQIg2 = Ig();
            if (interfaceC1519505qQIg2 == null) {
                return;
            }
            interfaceC1519505qQIg2.LIZ(c2537109qA);
            return;
        }
        if (iMessage instanceof C1621690sC4) {
            C1621690sC4 c1621690sC4 = (C1621690sC4) iMessage;
            Room room2 = getRoom();
            if (room2 != null) {
                id = room2.getId();
            }
            if (!c1621690sC4.isCurrentRoom(id)) {
                return;
            }
            this.dataCenter.lambda$put$1("data_member_message", c1621690sC4);
            if (c1621690sC4.getUser() == null) {
                return;
            }
            UserIdCompat.Companion companion = UserIdCompat.Companion;
            User user = c1621690sC4.getUser();
            if (user != null) {
                idStr = user.getIdStr();
            }
            if (!companion.compareEqual(idStr, ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).getCurrentUserIdStr())) {
                return;
            }
            long action = c1621690sC4.getAction();
            if (7 == action) {
                RxBus.LIZJ().LIZ(new LiveEvent(11));
                return;
            } else {
                if (11 != action) {
                    return;
                }
                Lg();
                return;
            }
        }
        if (!(iMessage instanceof C2575609wN)) {
            return;
        }
        C2575609wN c2575609wN = (C2575609wN) iMessage;
        Room room3 = getRoom();
        if (room3 == null) {
            return;
        }
        room3.setLiveHashTagInfo(c2575609wN.getLiveHashTagJsonStr());
    }

    public final void Ah(boolean z, String str) {
        String str2;
        HashMap map = new HashMap();
        map.put("event_name", "anchor_pause_tips_status");
        if (z) {
            str2 = "show";
        } else {
            str2 = "hide";
        }
        map.put("view_status", str2);
        map.put(MiPushCommandMessage.KEY_REASON, str);
        LiveTraceLogger.inst().LIZIZ("ttlive_room", map);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        InterfaceC1519505qQ interfaceC1519505qQ = this.j;
        if (interfaceC1519505qQ != null) {
            interfaceC1519505qQ.onActivityResult(i, i2, intent);
        }
    }
}
