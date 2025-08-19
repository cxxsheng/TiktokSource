package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.carnival;

import X.AbstractC1579410r5s;
import X.AbstractC1599470rcE;
import X.C1552605vl;
import X.C1577850r3M;
import X.C1577860r3N;
import X.C1589730rMW;
import X.C1599360rc3;
import X.C1599390rc6;
import X.C1599410rc8;
import X.C1760806oF;
import X.C270180Abd;
import X.C914650Zng;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1579420r5t;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1597590rZC;
import X.InterfaceC1597720rZP;
import X.InterfaceC1599330rc0;
import X.InterfaceC1599400rc7;
import X.InterfaceC1602420rgz;
import X.InterfaceC915640ZpH;
import Y.ACListenerS35S0200000_22;
import Y.AConsumerS119S0100000_32;
import android.os.Handler;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.AnchorFaceConfig;
import com.bytedance.android.live.base.model.message.IRoomAppConfigMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.ChatCarnivalMessage;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.GeneralCarnivalMessage;
import com.bytedance.android.livesdk.interactivity.barrage.carnival.DanmakuCarnivalManager;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.carnival.ui.ChatCarnivalView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS110S0400000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DanmakuCarnivalTrayManager implements InterfaceC1597720rZP, OnMessageListener, Observer<KVData> {
    public InterfaceC1597590rZC a;
    public boolean b;
    public boolean c;
    public long d;
    public InterfaceC1599400rc7 h;
    public InterfaceC1583400rCJ i;
    public InterfaceC1599330rc0 o;
    public final C1599410rc8 q;
    public final CompositeDisposable e = new CompositeDisposable();
    public final CompositeDisposable f = new CompositeDisposable();
    public final Lazy g = LazyKt__LazyJVMKt.lazy((DanmakuCarnivalTrayManager$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.carnival.DanmakuCarnivalTrayManager$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "DanmakuCarnivalTrayManager$mainHandler$2_invoke");
            return transmitHandler;
        }
    });
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 326));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 321));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 322));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy<ChatCarnivalView> f6653m = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 323));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 324));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 325));
    public final String r = "DanmakuCarnivalViewManager";

    @Override // X.InterfaceC1597720rZP
    public final String getId() {
        return this.r;
    }

    public final C1599390rc6 LJIIIIZZ() {
        return (C1599390rc6) this.n.getValue();
    }

    public final ChatCarnivalView LJIIJ() {
        return this.f6653m.getValue();
    }

    public final String LJII() {
        InterfaceC915640ZpH currentMsg = LJIIJ().getCurrentMsg();
        if (currentMsg != null && currentMsg.LIZ()) {
            return "trade";
        }
        return UGCMonitor.EVENT_COMMENT;
    }

    public final Map<String, String> LJIIIZ() {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1597590rZC interfaceC1597590rZC = this.a;
        if (interfaceC1597590rZC != null && C1589730rMW.LIZ(interfaceC1597590rZC.getDataCenter())) {
            linkedHashMap.put("show_area", "public_screen_emphasize");
        } else {
            linkedHashMap.put("show_area", "public_screen_normal");
        }
        if (this.b) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_anchor", str);
        return linkedHashMap;
    }

    @Override // X.InterfaceC1597720rZP
    public final void onUnload() {
        LJIIJJI("onDestroyChatCarnival");
        InterfaceC1599330rc0 interfaceC1599330rc0 = this.o;
        if (interfaceC1599330rc0 != null) {
            interfaceC1599330rc0.LJFF(null);
            this.o = null;
        }
        LJIIIIZZ().LIZ();
        if (this.f6653m.isInitialized()) {
            LJIIJ().e.clear();
        }
        this.e.clear();
        this.f.clear();
    }

    public final class DanmakuCarnivalListener implements InterfaceC1602420rgz {
        public Disposable LIZ;
        public GeneralCarnivalMessage LIZIZ;
        public boolean LIZJ;

        public final void LJIIIIZZ() {
            InterfaceC1599400rc7 interfaceC1599400rc7;
            InterfaceC1162204Zt<C1552605vl> interfaceC1162204ZtNu;
            C1552605vl value;
            Disposable disposable = this.LIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LIZ = null;
            ((ManyAnimator.Controller) DanmakuCarnivalTrayManager.this.k.getValue()).LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(DanmakuCarnivalTrayManager.this.LJIIJ(), null);
            ChatCarnivalView chatCarnivalViewLJIIJ = DanmakuCarnivalTrayManager.this.LJIIJ();
            DanmakuCarnivalTrayManager danmakuCarnivalTrayManager = DanmakuCarnivalTrayManager.this;
            chatCarnivalViewLJIIJ.clearAnimation();
            ((ManyAnimator.Controller) danmakuCarnivalTrayManager.l.getValue()).LIZJ();
            InterfaceC1599400rc7 interfaceC1599400rc72 = danmakuCarnivalTrayManager.h;
            if (interfaceC1599400rc72 != null && !interfaceC1599400rc72.k30() && (interfaceC1599400rc7 = danmakuCarnivalTrayManager.h) != null && (interfaceC1162204ZtNu = interfaceC1599400rc7.Nu()) != null && (value = interfaceC1162204ZtNu.getValue()) != null) {
                value.LIZ = null;
            }
            DanmakuCarnivalTrayManager.LJIIJJI("close contour algorithm");
            danmakuCarnivalTrayManager.LJIIIIZZ().LIZ();
            danmakuCarnivalTrayManager.f.clear();
        }

        public DanmakuCarnivalListener() {
        }

        public final void LJII(GeneralCarnivalMessage generalCarnivalMessage) {
            if (generalCarnivalMessage.q && generalCarnivalMessage.r != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(DanmakuCarnivalTrayManager.this.LJIIJ(), new ACListenerS35S0200000_22(generalCarnivalMessage, DanmakuCarnivalTrayManager.this, 12));
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(DanmakuCarnivalTrayManager.this.LJIIJ(), null);
            }
        }

        @Override // X.InterfaceC1602420rgz
        public final void LJ(DanmakuCarnivalManager manager, InterfaceC915640ZpH msg) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            Intrinsics.checkNotNullParameter(msg, "msg");
            DanmakuCarnivalTrayManager.this.getClass();
            DanmakuCarnivalTrayManager.LJIIJJI("onCarnivalEnd");
            LJIIIIZZ();
        }

        @Override // X.InterfaceC1602420rgz
        public final void LIZ(DanmakuCarnivalManager manager, InterfaceC915640ZpH msg) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            Intrinsics.checkNotNullParameter(msg, "msg");
            DanmakuCarnivalTrayManager.this.getClass();
            DanmakuCarnivalTrayManager.LJIIJJI("onCarnivalStop");
            if (new SettingKey<Boolean>() { // from class: X.081p
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                LJIIIIZZ();
                return;
            }
            Disposable disposable = this.LIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LIZ = null;
        }

        @Override // X.InterfaceC1602420rgz
        public final void LIZIZ(DanmakuCarnivalManager manager, GeneralCarnivalMessage msg) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            Intrinsics.checkNotNullParameter(msg, "msg");
            DanmakuCarnivalTrayManager danmakuCarnivalTrayManager = DanmakuCarnivalTrayManager.this;
            danmakuCarnivalTrayManager.LJIIJ().setCurrentMsg(msg);
            this.LIZIZ = msg;
            if (!this.LIZJ) {
                if (danmakuCarnivalTrayManager.c) {
                    danmakuCarnivalTrayManager.LJIIJ().getChatCarnivalContent().setText(msg.f6575m);
                }
                LJII(msg);
            }
        }

        @Override // X.InterfaceC1602420rgz
        public final void LJFF(InterfaceC1599330rc0 manager, InterfaceC915640ZpH msg) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            Intrinsics.checkNotNullParameter(msg, "msg");
            DanmakuCarnivalTrayManager.this.getClass();
            DanmakuCarnivalTrayManager.LJIIJJI("onWarmup");
            UtilityKotlinExtentionsKt.LJIL(DanmakuCarnivalTrayManager.this.LJIIJ());
            ((ManyAnimator.Controller) DanmakuCarnivalTrayManager.this.j.getValue()).LIZJ();
            DanmakuCarnivalTrayManager.this.d = System.currentTimeMillis();
            DanmakuCarnivalTrayManager.this.c = false;
            this.LIZJ = false;
        }

        @Override // X.InterfaceC1602420rgz
        public final void LIZLLL(InterfaceC1599330rc0 manager, InterfaceC915640ZpH msg) {
            Long lValueOf;
            GeneralCarnivalMessage generalCarnivalMessage;
            Intrinsics.checkNotNullParameter(manager, "manager");
            Intrinsics.checkNotNullParameter(msg, "msg");
            DanmakuCarnivalTrayManager.this.getClass();
            DanmakuCarnivalTrayManager.LJIIJJI("in carnival");
            ((ManyAnimator.Controller) DanmakuCarnivalTrayManager.this.j.getValue()).LIZ();
            ChatCarnivalView chatCarnivalViewLJIIJ = DanmakuCarnivalTrayManager.this.LJIIJ();
            DanmakuCarnivalTrayManager danmakuCarnivalTrayManager = DanmakuCarnivalTrayManager.this;
            UtilityKotlinExtentionsKt.LJIL(chatCarnivalViewLJIIJ);
            chatCarnivalViewLJIIJ.setClickable(true);
            chatCarnivalViewLJIIJ.LIZ();
            boolean z = msg instanceof GeneralCarnivalMessage;
            GeneralCarnivalMessage generalCarnivalMessage2 = null;
            if (z && (generalCarnivalMessage = (GeneralCarnivalMessage) msg) != null) {
                LJII(generalCarnivalMessage);
            }
            ((ManyAnimator.Controller) danmakuCarnivalTrayManager.k.getValue()).LIZJ();
            C914650Zng.LIZIZ(chatCarnivalViewLJIIJ.getCurrentMsg(), danmakuCarnivalTrayManager.LJII(), danmakuCarnivalTrayManager.LJIIIZ());
            long jCurrentTimeMillis = 0;
            if (danmakuCarnivalTrayManager.d > 0) {
                jCurrentTimeMillis = System.currentTimeMillis() - danmakuCarnivalTrayManager.d;
            }
            InterfaceC915640ZpH currentMsg = chatCarnivalViewLJIIJ.getCurrentMsg();
            if (currentMsg != null) {
                lValueOf = Long.valueOf(currentMsg.LJ());
            } else {
                lValueOf = null;
            }
            C914650Zng.LIZ(lValueOf, Long.valueOf(jCurrentTimeMillis));
            danmakuCarnivalTrayManager.c = true;
            if (manager.LIZ()) {
                if (z) {
                    generalCarnivalMessage2 = (GeneralCarnivalMessage) msg;
                }
                this.LIZIZ = generalCarnivalMessage2;
                this.LIZ = RxBus.LIZJ().LIZIZ(C1760806oF.class).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS110S0400000_32(danmakuCarnivalTrayManager, chatCarnivalViewLJIIJ, msg, this, 7), 381));
            }
        }

        @Override // X.InterfaceC1602420rgz
        public final void LIZJ(DanmakuCarnivalManager manager, InterfaceC915640ZpH msg, boolean z) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            Intrinsics.checkNotNullParameter(msg, "msg");
            DanmakuCarnivalTrayManager.this.getClass();
            DanmakuCarnivalTrayManager.LJIIJJI("in countdown");
            Disposable disposable = this.LIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            Long lValueOf = null;
            this.LIZ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(DanmakuCarnivalTrayManager.this.LJIIJ(), null);
            if (z) {
                ((ManyAnimator.Controller) DanmakuCarnivalTrayManager.this.j.getValue()).LIZ();
                ChatCarnivalView chatCarnivalViewLJIIJ = DanmakuCarnivalTrayManager.this.LJIIJ();
                DanmakuCarnivalTrayManager danmakuCarnivalTrayManager = DanmakuCarnivalTrayManager.this;
                UtilityKotlinExtentionsKt.LJIL(chatCarnivalViewLJIIJ);
                chatCarnivalViewLJIIJ.LIZIZ(true);
                chatCarnivalViewLJIIJ.clearAnimation();
                ((ManyAnimator.Controller) danmakuCarnivalTrayManager.k.getValue()).LIZJ();
                C914650Zng.LIZIZ(chatCarnivalViewLJIIJ.getCurrentMsg(), danmakuCarnivalTrayManager.LJII(), danmakuCarnivalTrayManager.LJIIIZ());
                long jCurrentTimeMillis = 0;
                if (danmakuCarnivalTrayManager.d > 0) {
                    jCurrentTimeMillis = System.currentTimeMillis() - danmakuCarnivalTrayManager.d;
                }
                InterfaceC915640ZpH currentMsg = chatCarnivalViewLJIIJ.getCurrentMsg();
                if (currentMsg != null) {
                    lValueOf = Long.valueOf(currentMsg.LJ());
                }
                C914650Zng.LIZ(lValueOf, Long.valueOf(jCurrentTimeMillis));
            } else {
                DanmakuCarnivalTrayManager.this.LJIIJ().LIZIZ(false);
            }
            DanmakuCarnivalTrayManager.this.c = false;
            this.LIZJ = false;
        }

        @Override // X.InterfaceC1602420rgz
        public final void LJI(InterfaceC1599330rc0 manager, InterfaceC915640ZpH msg, boolean z) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            Intrinsics.checkNotNullParameter(msg, "msg");
            DanmakuCarnivalTrayManager.this.getClass();
            DanmakuCarnivalTrayManager.LJIIJJI("onCarnivalStart");
            ((ManyAnimator.Controller) DanmakuCarnivalTrayManager.this.l.getValue()).LIZ();
            if (C1599360rc3.LIZJ() && msg.LJIIIIZZ()) {
                DanmakuCarnivalTrayManager.this.getClass();
                DanmakuCarnivalTrayManager.LJIIJJI("receive a carnival message,open contour");
                DanmakuCarnivalTrayManager.this.LJIIIIZZ().LIZIZ();
            }
            if (DanmakuCarnivalTrayManager.this.LJIIJ().getParent() == null) {
                manager.LIZLLL(DanmakuCarnivalTrayManager.this.LJIIJ(), new ViewGroup.LayoutParams(-1, -1));
            }
            DanmakuCarnivalTrayManager.this.LJIIJ().setCurrentMsg(msg);
            DanmakuCarnivalTrayManager.this.LJIIJ().LIZJ(DanmakuCarnivalTrayManager.this.h);
            DanmakuCarnivalTrayManager.this.LJIIJ().setClickable(false);
            if (!z) {
                DanmakuCarnivalTrayManager.this.getClass();
                DanmakuCarnivalTrayManager.LJIIJJI("skip warmup");
                UtilityKotlinExtentionsKt.LJIJJ(DanmakuCarnivalTrayManager.this.LJIIJ());
                DanmakuCarnivalTrayManager.this.d = -1L;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.0rc8] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0rcA] */
    public DanmakuCarnivalTrayManager() {
        final ?? r1 = new InterfaceC1579420r5t<AbstractC1599470rcE>() { // from class: X.0rcA
            @Override // X.InterfaceC1579420r5t
            public final void LIZ(Boolean bool, Object obj) {
                UtilityKotlinExtentionsKt.LJIL(this.LIZ.LJIIJ());
            }

            @Override // X.InterfaceC1579420r5t
            public final void LIZIZ(Boolean bool, Object obj) {
                UtilityKotlinExtentionsKt.LJIJI(this.LIZ.LJIIJ());
            }
        };
        this.q = new AbstractC1579410r5s<AbstractC1599470rcE>(r1) { // from class: X.0rc8
            public final Set<AbstractC1599470rcE> LJFF = SetsKt__SetsKt.emptySet();
            public final Set<AbstractC1599470rcE> LJI = SetsKt__SetsJVMKt.setOf(new AbstractC1599470rcE() { // from class: X.0rcF
                public static final String LIZJ = "PublicScreenStretch";

                @Override // X.AbstractC1579430r5u
                public final String LIZIZ() {
                    return LIZJ;
                }
            });

            @Override // X.AbstractC1579410r5s
            public final Set<AbstractC1599470rcE> LIZIZ() {
                return this.LJI;
            }

            @Override // X.AbstractC1579410r5s
            public final Set<AbstractC1599470rcE> LIZJ() {
                return this.LJFF;
            }
        };
    }

    public static void LJIIJJI(String str) {
        ALogger.i("CARNIVAL_MESSAGE", str);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        AnchorFaceConfig anchorFaceConfig;
        if ((iMessage instanceof IRoomAppConfigMessage) && (anchorFaceConfig = ((IRoomAppConfigMessage) iMessage).getAnchorFaceConfig()) != null) {
            if (!anchorFaceConfig.contourEnable) {
                LJIIIIZZ().LIZ();
                C1599360rc3.LIZIZ = true;
            } else {
                C1599360rc3.LIZIZ = false;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00e3  */
    @Override // X.InterfaceC1597720rZP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.InterfaceC1597590rZC r9) {
        /*
            r8 = this;
            java.lang.String r6 = "container"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r6)
            r8.a = r9
            java.lang.Class<com.bytedance.android.livesdk.chatroom.IRoomContextService> r0 = com.bytedance.android.livesdk.chatroom.IRoomContextService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.chatroom.IRoomContextService r1 = (com.bytedance.android.livesdk.chatroom.IRoomContextService) r1
            r2 = 0
            r4 = 2
            r7 = 0
            if (r1 == 0) goto L40
            X.0rZC r0 = r8.a
            if (r0 != 0) goto L1d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r0 = r7
        L1d:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r0.getDataCenter()
            X.0rPs r0 = r1.getRoomDataContext(r0, r2)
            if (r0 == 0) goto L40
            X.06ep r0 = r0.LJIIL()
            if (r0 == 0) goto L40
            java.lang.Object r1 = r0.getValue()
            com.ss.ugc.live.sdk.message.interfaces.IMessageManager r1 = (com.ss.ugc.live.sdk.message.interfaces.IMessageManager) r1
            if (r1 == 0) goto L40
            java.lang.String r0 = "WebcastRoomAppConfigMessage"
            io.reactivex.disposables.Disposable r1 = X.C1576400r11.LIZJ(r1, r0, r8)
            io.reactivex.disposables.CompositeDisposable r0 = r8.e
            com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LIZIZ(r1, r0)
        L40:
            X.0rZC r0 = r8.a
            if (r0 != 0) goto L48
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r0 = r7
        L48:
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r0.getDataCenter()
            java.lang.String r0 = "data_link_state"
            r1.observe(r0, r8)
            java.lang.String r0 = "cmd_change_interactivity_component_visibility"
            r1.observe(r0, r8)
            X.0rc7 r0 = X.C1578090r3k.LIZIZ()
            r8.h = r0
            X.0rCJ r0 = X.C1578090r3k.LJ()
            r8.i = r0
            X.0rc7 r0 = r8.h
            if (r0 == 0) goto L76
            X.06ep r5 = r0.uw0()
            if (r5 == 0) goto L76
            kotlin.jvm.internal.ALambdaS916S0100000_32 r1 = new kotlin.jvm.internal.ALambdaS916S0100000_32
            r0 = 863(0x35f, float:1.21E-42)
            r1.<init>(r8, r0)
            r5.LIZ(r1)
        L76:
            java.lang.Class<com.bytedance.android.livesdk.chatroom.IRoomContextService> r0 = com.bytedance.android.livesdk.chatroom.IRoomContextService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.chatroom.IRoomContextService r1 = (com.bytedance.android.livesdk.chatroom.IRoomContextService) r1
            if (r1 == 0) goto Le3
            X.0rZC r0 = r8.a
            if (r0 != 0) goto Le1
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
        L87:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r7.getDataCenter()
            X.0rPs r0 = r1.getRoomDataContext(r0, r2)
            if (r0 == 0) goto Le3
            java.lang.Boolean r0 = r0.isAnchor()
            if (r0 == 0) goto Le3
            boolean r0 = r0.booleanValue()
        L9b:
            r8.b = r0
            X.C1599360rc3.LIZ = r0
            com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_MODEL_RATE_ANCHOR r2 = com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_MODEL_RATE_ANCHOR.INSTANCE
            java.lang.Object r0 = r2.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            if (r0 > r4) goto Le5
            X.0rCJ r0 = r8.i
            if (r0 == 0) goto Le0
            X.06ep r0 = r0.getLiveStream()
            if (r0 == 0) goto Le0
            io.reactivex.Maybe r1 = r0.LIZIZ()
            if (r1 == 0) goto Le0
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Maybe r3 = r1.observeOn(r0)
            if (r3 == 0) goto Le0
            kotlin.jvm.internal.ALambdaS914S0100000_30 r2 = new kotlin.jvm.internal.ALambdaS914S0100000_30
            r0 = 1133(0x46d, float:1.588E-42)
            r2.<init>(r8, r0)
            Y.AConsumerS119S0100000_32 r1 = new Y.AConsumerS119S0100000_32
            r0 = 381(0x17d, float:5.34E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r3.subscribe(r1)
            if (r1 == 0) goto Le0
            io.reactivex.disposables.CompositeDisposable r0 = r8.e
            com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LIZIZ(r1, r0)
        Le0:
            return
        Le1:
            r7 = r0
            goto L87
        Le3:
            r0 = 0
            goto L9b
        Le5:
            X.0ra2 r0 = com.bytedance.android.livesdk.interactivity.api.monitor.DanmakuMonitor.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "can't download:"
            r1.append(r0)
            java.lang.Object r0 = r2.getValue()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.livesdk.interactivity.api.monitor.DanmakuMonitor.LIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.carnival.DanmakuCarnivalTrayManager.LIZIZ(X.0rZC):void");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        C1577850r3M c1577850r3MLIZIZ;
        int iIntValue;
        boolean z;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJZ0;
        InterfaceC1599400rc7 interfaceC1599400rc7;
        InterfaceC1162704Zy<ChatCarnivalMessage> interfaceC1162704ZyGs;
        ChatCarnivalMessage value;
        KVData kVData = (KVData) obj;
        Object obj2 = null;
        if (kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
            if (iHashCode != -826138222) {
                if (iHashCode == 872172481 && key.equals("data_link_state")) {
                    Integer num = (Integer) kVData.getData(0);
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (iIntValue == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean zLIZ = C270180Abd.LIZ(iIntValue, 4);
                    boolean zLIZ2 = C270180Abd.LIZ(iIntValue, 2);
                    if (z || zLIZ || (zLIZ2 && this.b)) {
                        C1599360rc3.LIZJ = true;
                        InterfaceC1599400rc7 interfaceC1599400rc72 = this.h;
                        if (interfaceC1599400rc72 != null && (interfaceC1162204ZtJZ0 = interfaceC1599400rc72.jZ0()) != null && interfaceC1162204ZtJZ0.getValue().booleanValue() && (interfaceC1599400rc7 = this.h) != null && (interfaceC1162704ZyGs = interfaceC1599400rc7.gs()) != null && (value = interfaceC1162704ZyGs.getValue()) != null && value.z == 1) {
                            LJIIIIZZ().LIZIZ();
                            return;
                        }
                        return;
                    }
                    C1599360rc3.LIZJ = false;
                    LJIIIIZZ().LIZ();
                    return;
                }
                return;
            }
            if (!key.equals("cmd_change_interactivity_component_visibility")) {
                return;
            }
            Object data = kVData.getData();
            if (data instanceof C1577860r3N) {
                obj2 = data;
            }
            C1577860r3N c1577860r3N = (C1577860r3N) obj2;
            if (c1577860r3N == null || (c1577850r3MLIZIZ = c1577860r3N.LIZIZ(AbstractC1599470rcE.class)) == null) {
                return;
            }
            LJ(c1577850r3MLIZIZ.LIZ, c1577850r3MLIZIZ.LIZIZ);
        }
    }
}
