package X;

import Y.AConsumerS91S0100000_3;
import android.app.Dialog;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.bl.PlatformMessageHelper;
import com.bytedance.android.livesdk.chatroom.ui.RemindFollowDialog;
import com.bytedance.android.livesdk.chatroom.ui.framework.IComponentAbilityKt;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.config.LIVE_FANS_GROUP_GUIDE_SHARE;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.pluggableinterface.IShareGuideService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05u9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1542605u9 extends MiddlewareRoomWidget implements InterfaceC1546505um, OnMessageListener, InterfaceC1649840svT, InterfaceC1543105uE, Observer<KVData> {
    public InterfaceC1540405tn a;
    public InterfaceC1554905w8 b;
    public boolean c;
    public IMessageManager e;
    public AbstractC1543305uG f;
    public Dialog g;
    public String h;
    public HandlerC1545705ue i;
    public FragmentActivity j;
    public Fragment k;
    public Room l;

    /* renamed from: m, reason: collision with root package name */
    public RemindFollowDialog f1194m;
    public final int d = CameraPositionSearchWaitTime.DEFAULT;
    public final CompositeDisposable n = new CompositeDisposable();
    public final RunnableC1542705uA o = new Runnable() { // from class: X.05uA
        public CallbackRunnable _d_p;

        /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() throws org.json.JSONException {
            /*
                r15 = this;
                X.05u9 r2 = r15.a
                java.lang.String r5 = "enter_from"
                java.lang.String r4 = ""
                com.bytedance.android.livesdkapi.depend.model.live.Room r6 = r2.l
                com.bytedance.android.live.core.tetris.layer.LayerContext r0 = r2.getComponentContext()
                X.05tn r0 = X.C1572805z1.LIZIZ(r0)
                r1 = 1
                if (r0 == 0) goto L1a
                boolean r0 = r0.LP0()
                if (r0 != r1) goto L1a
            L19:
                return
            L1a:
                X.04QB r0 = com.bytedance.android.livesdk.TTLiveSDKContext.getHostService()
                X.0ofK r0 = (X.C1486070ofK) r0
                X.0oe3 r0 = r0.LJIIIIZZ()
                boolean r0 = r0.isLogin()
                if (r0 == 0) goto L19
                if (r6 == 0) goto L45
                boolean r0 = r6.isMediaRoom()
                if (r0 == r1) goto L19
                com.bytedance.android.live.base.model.user.User r0 = r6.getOwner()
                if (r0 == 0) goto L45
                boolean r0 = r0.isFollowing()
                if (r0 != r1) goto L45
            L3e:
                r0 = 120000(0x1d4c0, double:5.9288E-319)
                r2.Ig(r0)
                return
            L45:
                r2.Jg(r1)
                org.json.JSONObject r14 = new org.json.JSONObject
                r14.<init>()
                com.bytedance.android.livesdk.log.ILiveLogger r1 = X.C2359291HGy.LIZLLL()     // Catch: java.lang.Exception -> L94
                java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
                com.bytedance.android.livesdk.log.filter.ILiveLogFilter r1 = r1.getFilter(r0)     // Catch: java.lang.Exception -> L94
                java.util.Map r0 = r1.getMap()     // Catch: java.lang.Exception -> L94
                boolean r0 = r0.containsKey(r5)     // Catch: java.lang.Exception -> L94
                if (r0 == 0) goto L7c
                java.util.Map r0 = r1.getMap()     // Catch: java.lang.Exception -> L94
                java.lang.Object r0 = r0.get(r5)     // Catch: java.lang.Exception -> L94
                if (r0 == 0) goto L7a
                java.lang.String r3 = r0.toString()     // Catch: java.lang.Exception -> L94
            L6f:
                java.lang.String r1 = "request_id"
                if (r6 == 0) goto L7e
                java.lang.String r0 = r6.getRequestId()     // Catch: java.lang.Exception -> L94
                if (r0 != 0) goto L7f
                goto L7e
            L7a:
                r3 = 0
                goto L6f
            L7c:
                r3 = r4
                goto L6f
            L7e:
                r0 = r4
            L7f:
                r14.put(r1, r0)     // Catch: java.lang.Exception -> L94
                java.lang.String r1 = "log_pb"
                if (r6 == 0) goto L8c
                java.lang.String r0 = r6.getLog_pb()     // Catch: java.lang.Exception -> L94
                if (r0 != 0) goto L8d
            L8c:
                r0 = r4
            L8d:
                r14.put(r1, r0)     // Catch: java.lang.Exception -> L94
                r14.put(r5, r3)     // Catch: java.lang.Exception -> L94
                goto La3
            L94:
                r7 = move-exception
                java.lang.String r5 = "java/lang/Exception"
                java.lang.String r3 = "1"
                java.lang.String r1 = "c.b.a.li.ch.ui.fra1.w.PlatformGuideMessageServiceWidget"
                java.lang.String r0 = "pop1folrem2di"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r1, r0, r5, r3)
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r7)
            La3:
                androidx.fragment.app.FragmentActivity r0 = r2.j
                com.bytedance.android.livesdk.log.MobLogger r7 = com.bytedance.android.livesdk.log.MobLogger.with(r0)
                java.lang.String r8 = "live_follow_popup"
                java.lang.String r9 = "show"
                com.bytedance.android.live.base.model.user.UserIdCompat$Companion r1 = com.bytedance.android.live.base.model.user.UserIdCompat.Companion
                if (r6 == 0) goto Lbe
                com.bytedance.android.live.base.model.user.User r0 = r6.getOwner()
                if (r0 == 0) goto Lbe
                java.lang.String r0 = r0.getIdStr()
                if (r0 == 0) goto Lbe
                r4 = r0
            Lbe:
                long r10 = r1.toAwemeUserId(r4)
                com.bytedance.android.live.core.setting.SettingKey<java.lang.Integer> r0 = X.InterfaceC1448280ngN.LIZIZ
                java.lang.Object r0 = r0.getValue()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                long r12 = (long) r0
                r7.send(r8, r9, r10, r12, r14)
                goto L3e
            */
            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1542705uA.run():void");
        }
    };

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC1649840svT
    public final void dismissGuideDialog() {
        Dialog dialog = this.g;
        if (dialog != null && dialog.isShowing()) {
            Dialog dialog2 = this.g;
            if (dialog2 != null) {
                dialog2.dismiss();
            }
            this.g = null;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        IMessageManager iMessageManager;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        PlatformMessageHelper.INSTANCE.stop();
        LayerContext componentContext = getComponentContext();
        if (componentContext != null) {
            C1572805z1.LJIILL(componentContext, InterfaceC1543105uE.class);
        }
        IMessageManager iMessageManager2 = this.e;
        if (iMessageManager2 != null) {
            iMessageManager2.removeMessageListener(this);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && (iMessageManager = (IMessageManager) dataCenter2.get("data_message_manager", (String) null)) != null) {
            iMessageManager.removeMessageListener(this);
        }
        if (!this.n.isDisposed()) {
            this.n.dispose();
        }
        AbstractC1543305uG abstractC1543305uG = this.f;
        if (abstractC1543305uG != null) {
            abstractC1543305uG.detachView();
        }
        HandlerC1545705ue handlerC1545705ue = this.i;
        if (handlerC1545705ue != null) {
            QmiHandler.removeCallbacksAndMessages2(handlerC1545705ue, null);
        }
        this.i = null;
        Jg(false);
        this.a = null;
        this.b = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        FragmentActivity fragmentActivityIi;
        Fragment fragment;
        Room room;
        String string;
        PropertyOwner loadState;
        Disposable disposableLJFF;
        Bundle bundleD70;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.a = C1572805z1.LIZIZ(getComponentContext());
        this.b = C1572805z1.LIZ(getComponentContext());
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        MiddlewareRoomContext middlewareRoomContext = null;
        if (interfaceC1540405tn != null) {
            fragmentActivityIi = interfaceC1540405tn.ii();
        } else {
            fragmentActivityIi = null;
        }
        this.j = fragmentActivityIi;
        InterfaceC1540405tn interfaceC1540405tn2 = this.a;
        if (interfaceC1540405tn2 != null) {
            fragment = interfaceC1540405tn2.getFragment();
        } else {
            fragment = null;
        }
        this.k = fragment;
        InterfaceC1540405tn interfaceC1540405tn3 = this.a;
        if (interfaceC1540405tn3 != null) {
            room = interfaceC1540405tn3.getRoom();
        } else {
            room = null;
        }
        this.l = room;
        InterfaceC1540405tn interfaceC1540405tn4 = this.a;
        if (interfaceC1540405tn4 != null && (bundleD70 = interfaceC1540405tn4.D70()) != null) {
            string = bundleD70.getString("live.intent.extra.ENTER_LIVE_SOURCE", "");
        } else {
            string = null;
        }
        this.h = string;
        PlatformMessageHelper.INSTANCE.start(this);
        LayerContext componentContext = getComponentContext();
        if (componentContext != null) {
            C1572805z1.LJIILJJIL(componentContext, InterfaceC1543105uE.class, this);
        }
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.05ue
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == this.r.d) {
                        RxBus.LIZJ().LIZ(new C1525705rQ(true, 2));
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "PlatformGuideMessageServiceWidget_observeFollowDialogEvent");
        this.i = (HandlerC1545705ue) transmitHandler;
        C1627510sLS c1627510sLS = this.dataContext;
        if (c1627510sLS instanceof RoomContext) {
            middlewareRoomContext = (MiddlewareRoomContext) c1627510sLS;
        }
        IMessageManager iMessageManagerLIZLLL = C1461740o25.LIZLLL(middlewareRoomContext);
        this.e = iMessageManagerLIZLLL;
        if (iMessageManagerLIZLLL != null) {
            iMessageManagerLIZLLL.addMessageListener(MessageType.FOLLOW_GUIDE.getWsMethod(), this);
        }
        IMessageManager iMessageManager = this.e;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.COMMON_GUIDE.getWsMethod(), this);
        }
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1132504Oi.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3(this, 311));
        InterfaceC1554905w8 interfaceC1554905w8LIZ = C1572805z1.LIZ(getComponentContext());
        if (interfaceC1554905w8LIZ != null && (loadState = interfaceC1554905w8LIZ.getLoadState()) != null && (disposableLJFF = IComponentAbilityKt.LJFF(loadState, new ALambdaS834S0100000_3(this, 230))) != null) {
            RxUtilKt.LIZIZ(disposableLJFF, this.n);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_effect_start", this);
        }
    }

    public final void Ig(long j) {
        HandlerC1545705ue handlerC1545705ue;
        RxBus.LIZJ().LIZ(new C1525705rQ(false, 2));
        HandlerC1545705ue handlerC1545705ue2 = this.i;
        if (handlerC1545705ue2 != null && QmiHandler.hasMessages2(handlerC1545705ue2, this.d) && (handlerC1545705ue = this.i) != null) {
            QmiHandler.removeMessages2(handlerC1545705ue, this.d);
        }
        HandlerC1545705ue handlerC1545705ue3 = this.i;
        if (handlerC1545705ue3 != null) {
            handlerC1545705ue3.sendEmptyMessageDelayed(this.d, j);
        }
    }

    public final void onEvent(C1132504Oi c1132504Oi) {
        if (c1132504Oi == null) {
            return;
        }
        if (!this.c) {
            InterfaceC1554905w8 interfaceC1554905w8 = this.b;
            if (interfaceC1554905w8 != null) {
                ElementType elementType = C15909064q.LIZ;
                interfaceC1554905w8.nB(C15909064q.LJJLIIIJILLIZJL);
            }
            this.c = true;
        }
        Room room = this.l;
        if (room != null) {
            PlatformMessageHelper.INSTANCE.addFollowGuideMessage(room, c1132504Oi.LIZ);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        InterfaceC1540405tn interfaceC1540405tn;
        KVData kVData = (KVData) obj;
        InterfaceC1540405tn interfaceC1540405tn2 = this.a;
        if (interfaceC1540405tn2 != null && interfaceC1540405tn2.Qj0()) {
            User owner = null;
            if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 949872409 && key.equals("cmd_effect_start") && (interfaceC1540405tn = this.a) != null && interfaceC1540405tn.LP0()) {
                Room room = this.l;
                if (room != null) {
                    owner = room.getOwner();
                }
                IShareGuideService iShareGuideService = (IShareGuideService) C1713006gX.LIZLLL().LIZIZ().LIZ(IShareGuideService.class);
                if (LIVE_FANS_GROUP_GUIDE_SHARE.INSTANCE.getValue().booleanValue() && owner != null && iShareGuideService != null) {
                    String idStr = owner.getIdStr();
                    Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
                    iShareGuideService.notifyEffect(idStr, room.getId(), this);
                }
            }
        }
    }

    public final void Jg(boolean z) {
        RemindFollowDialog remindFollowDialog;
        Window window;
        InterfaceC1540405tn interfaceC1540405tnLIZIZ;
        boolean z2;
        MiddlewareRoomContext middlewareRoomContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        InterfaceC1708806fr value;
        if (z) {
            C1709906g2.k.getClass();
            C1709906g2 c1709906g2LIZ = C1709406fx.LIZ();
            if (isViewValid()) {
                RemindFollowDialog remindFollowDialog2 = this.f1194m;
                if (remindFollowDialog2 != null && remindFollowDialog2.isShowing()) {
                    return;
                }
                if (c1709906g2LIZ != null && c1709906g2LIZ.al1().getValue() != null && (value = c1709906g2LIZ.al1().getValue()) != null && value.J3()) {
                    return;
                }
                String str = C1534205sn.LIZ;
                C1627510sLS c1627510sLS = this.dataContext;
                if (c1627510sLS != null && (c1627510sLS instanceof RoomContext) && (middlewareRoomContext = (MiddlewareRoomContext) c1627510sLS) != null && (interfaceC1162204ZtQl1 = middlewareRoomContext.Ql1()) != null && interfaceC1162204ZtQl1.getValue().booleanValue()) {
                    ALogger.i("follow_guide", "intercept remind follow since hasShownLinkFollowGuide");
                    return;
                }
                if (this.f1194m == null) {
                    InterfaceC1540405tn interfaceC1540405tnLIZIZ2 = C1572805z1.LIZIZ(getComponentContext());
                    if ((interfaceC1540405tnLIZIZ2 != null && interfaceC1540405tnLIZIZ2.LP0()) || ((interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(getComponentContext())) != null && interfaceC1540405tnLIZIZ.isAudiencePortrait())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.f1194m = new RemindFollowDialog(this.j, z2, this.l, this.h);
                }
                RemindFollowDialog remindFollowDialog3 = this.f1194m;
                if (remindFollowDialog3 != null) {
                    remindFollowDialog3.setDataCenter(this.dataCenter);
                }
                RemindFollowDialog remindFollowDialog4 = this.f1194m;
                if (remindFollowDialog4 != null && remindFollowDialog4.getWindow() != null && LiveFlavorUtils.isDouyin && (remindFollowDialog = this.f1194m) != null && (window = remindFollowDialog.getWindow()) != null) {
                    window.setDimAmount(0.0f);
                }
                if (!C1531805sP.LIZIZ()) {
                    RemindFollowDialog remindFollowDialog5 = this.f1194m;
                    if (remindFollowDialog5 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(remindFollowDialog5);
                    }
                    C2359291HGy.LIZLLL().sendLog("livesdk_follow_popup_show", C274780Aj3.class, Room.class);
                    return;
                }
                return;
            }
            return;
        }
        RemindFollowDialog remindFollowDialog6 = this.f1194m;
        if (remindFollowDialog6 != null && remindFollowDialog6.isShowing()) {
            RemindFollowDialog remindFollowDialog7 = this.f1194m;
            if (remindFollowDialog7 != null) {
                remindFollowDialog7.dismiss();
            }
            this.dataCenter.lambda$put$1("cmd_start_count_authorization", Boolean.TRUE);
        }
        this.f1194m = null;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        String messageMethod;
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        InterfaceC1542805uB interfaceC1542805uB;
        AbstractC1602990rhu abstractC1602990rhu;
        if (iMessage == null || (messageMethod = iMessage.getMessageMethod()) == null) {
            messageMethod = "";
        }
        MessageType messageType = MessageType.COMMON_GUIDE;
        C2536209q1 c2536209q1 = null;
        AbstractC1602990rhu abstractC1602990rhu2 = null;
        if (Intrinsics.areEqual(messageMethod, messageType.getWsMethod())) {
            PlatformMessageHelper platformMessageHelper = PlatformMessageHelper.INSTANCE;
            if (iMessage instanceof BaseLiveMessage) {
                abstractC1602990rhu2 = (AbstractC1602990rhu) iMessage;
            }
            platformMessageHelper.add(abstractC1602990rhu2);
            return;
        }
        if (Intrinsics.areEqual(messageMethod, MessageType.FOLLOW_GUIDE.getWsMethod())) {
            if (!this.c) {
                InterfaceC1554905w8 interfaceC1554905w8 = this.b;
                if (interfaceC1554905w8 != null) {
                    ElementType elementType = C15909064q.LIZ;
                    interfaceC1554905w8.nB(C15909064q.LJJLIIIJILLIZJL);
                }
                this.c = true;
            }
            Room room = this.l;
            if (room != null) {
                PlatformMessageHelper platformMessageHelper2 = PlatformMessageHelper.INSTANCE;
                if (iMessage instanceof BaseLiveMessage) {
                    abstractC1602990rhu = (AbstractC1602990rhu) iMessage;
                } else {
                    abstractC1602990rhu = null;
                }
                platformMessageHelper2.addFollowGuideMessage(room, abstractC1602990rhu);
            }
            LayerContext componentContext = getComponentContext();
            if (componentContext == null || (interfaceC1572905z2LIZ = componentContext.LIZ()) == null || (interfaceC1542805uB = (InterfaceC1542805uB) interfaceC1572905z2LIZ.getAbility(InterfaceC1542805uB.class)) == null) {
                return;
            }
            Room room2 = this.l;
            if (iMessage instanceof C2536209q1) {
                c2536209q1 = (C2536209q1) iMessage;
            }
            interfaceC1542805uB.DI(room2, c2536209q1, this.dataCenter);
            return;
        }
        if (!Intrinsics.areEqual(messageMethod, MessageType.COMMON_TOAST.getWsMethod()) && !Intrinsics.areEqual(messageMethod, MessageType.GUIDE_MESSAGE.getWsMethod()) && !Intrinsics.areEqual(messageMethod, messageType.getWsMethod())) {
            return;
        }
        PlatformMessageHelper platformMessageHelper3 = PlatformMessageHelper.INSTANCE;
        Intrinsics.checkNotNull(iMessage, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.BaseLiveMessage");
        platformMessageHelper3.add((AbstractC1602990rhu) iMessage);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00a5  */
    @Override // X.InterfaceC1546505um
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPlatformMessage(X.AbstractC1602990rhu r7) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1542605u9.onPlatformMessage(X.0rhu):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d7, code lost:
    
        if (r0 != false) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0067  */
    @Override // X.InterfaceC1649840svT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean showGuideDialog(X.InterfaceC1529905s6 r22, long r23, java.lang.String r25, long r26) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1542605u9.showGuideDialog(X.05s6, long, java.lang.String, long):boolean");
    }
}
