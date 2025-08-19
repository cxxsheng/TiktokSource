package X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.VerticalDragFrameLayout;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.concert.ConcertTuner;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0PO0, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PO0 extends C0C8D implements Observer<KVData> {
    public VerticalDragFrameLayout a;
    public C648420POr b;
    public C0PO1 c;
    public C0PAP d;
    public ILinkMicMessageBridge f;
    public C0PAT g;
    public boolean h;
    public C0PAG i;
    public C0PAX j;
    public final CompositeDisposable e = new CompositeDisposable();
    public final C0CBS k = new C0CLC() { // from class: X.0CBS
        @Override // X.C0CLC
        public final /* synthetic */ Pair LIZ() {
            return C313020C8r.LJIIJ();
        }

        @Override // X.C0CLC
        public final /* synthetic */ Pair LIZIZ() {
            return C313020C8r.LIZ();
        }

        @Override // X.C0CLC
        public final /* synthetic */ Pair LIZLLL(ILinkMicMessage iLinkMicMessage) {
            return C313020C8r.LIZLLL(iLinkMicMessage);
        }

        @Override // X.C0CLC
        public final /* synthetic */ Pair LJFF(ILinkerMessageBridge iLinkerMessageBridge) {
            return C313020C8r.LJIIL(iLinkerMessageBridge);
        }

        @Override // X.C0CLC
        public final /* synthetic */ Pair LJI() {
            return C313020C8r.LIZIZ();
        }

        @Override // X.C0CLC
        public final /* synthetic */ Pair LJII() {
            return C313020C8r.LJ();
        }

        @Override // X.C0CLC
        public final /* synthetic */ Pair LJIIIIZZ(int i, int i2, long j, String str, String str2) {
            return C313020C8r.LJIIIZ(str, str2);
        }

        @Override // X.C0CLC
        public final /* synthetic */ Pair LJIIIZ() {
            return C313020C8r.LJIIJJI();
        }

        @Override // X.C0CLC
        public final /* synthetic */ Pair LJIIJ() {
            return C313020C8r.LJI();
        }

        @Override // X.C0CLC
        public final /* synthetic */ Pair LJIIJJI() {
            return C313020C8r.LJIIIIZZ();
        }

        @Override // X.C0CLC
        public final /* synthetic */ Pair LJIIL() {
            return C313020C8r.LIZJ();
        }

        @Override // X.C0CLC
        public final Pair<Boolean, String> LJ(ILinkMicMessageBridge msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("interceptPermitMsg  hasInitClient ");
            sb.append(this.LIZ.h);
            ALogger.i("multi_link_service RealtimeChorusConcertWidget", StringBuilderCache.release(sb));
            C0PO0 c0po0 = this.LIZ;
            if (!c0po0.h) {
                c0po0.f = msg;
                return new Pair<>(Boolean.TRUE, "chorus concert interceptPermitMsg");
            }
            c0po0.h = false;
            return new Pair<>(Boolean.FALSE, "chorus concert interceptPermitMsg");
        }

        @Override // X.C0CLC
        public final Pair<Boolean, String> LIZJ(ILinkMicMessageBridge msg) {
            InterfaceC313400CAd interfaceC313400CAdMw;
            ILinkMediaManager iLinkMediaManagerLIZ;
            InterfaceC313400CAd interfaceC313400CAdMw2;
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.getSwitchToSilence()) {
                C0C8G c0c8g = (C0C8G) this.LIZ.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
                if (c0c8g != null && (interfaceC313400CAdMw2 = c0c8g.mw()) != null) {
                    iLinkMediaManagerLIZ = interfaceC313400CAdMw2.LIZ();
                } else {
                    iLinkMediaManagerLIZ = null;
                }
                if (iLinkMediaManagerLIZ != null) {
                    iLinkMediaManagerLIZ.LLIIIJ(ILinkMediaManager.StreamType.AUDIO, "handleKickOutMsg switchToSilence");
                    iLinkMediaManagerLIZ.LLF("handleKickOutMsg switchToSilence", false);
                    iLinkMediaManagerLIZ.LLFFF();
                }
                return new Pair<>(Boolean.TRUE, "chorus concert interceptPermitMsg");
            }
            C0C8G c0c8g2 = (C0C8G) this.LIZ.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
            if (c0c8g2 != null && (interfaceC313400CAdMw = c0c8g2.mw()) != null) {
                interfaceC313400CAdMw.LIZLLL("leave chorus", false);
            }
            return new Pair<>(Boolean.TRUE, "concert chorus");
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d409b;
    }

    @Override // X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0C8F
    public final int getScene() {
        return C309430Bxq.LJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007b A[PHI: r4
      0x007b: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:38:0x0079, B:36:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            r7 = this;
            super.onDestroy()
            X.0POr r0 = r7.b
            if (r0 == 0) goto La
            r0.LIZIZ()
        La:
            io.reactivex.disposables.CompositeDisposable r0 = r7.e
            r0.clear()
            X.0PO1 r0 = r7.c
            if (r0 == 0) goto L16
            r0.LLLLLLL()
        L16:
            X.0PAP r2 = r7.d
            if (r2 == 0) goto L33
            X.0C8C r1 = r2.LIZIZ
            if (r1 == 0) goto L33
            java.lang.Class<X.0C8G> r0 = X.C0C8G.class
            X.0AdB r0 = r1.getScopeServiceOrNullInMultiLinkRoom(r0)
            X.0C8G r0 = (X.C0C8G) r0
            if (r0 == 0) goto L33
            X.0CBI r1 = r0.LJLJLJ()
            if (r1 == 0) goto L33
            X.0PAO r0 = r2.LIZJ
            r1.LJJLJ(r0)
        L33:
            X.0PAT r2 = r7.g
            if (r2 == 0) goto L4f
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r2.LIZLLL
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            r0.clear()
            X.0C8G r0 = r2.LJIIIIZZ()
            if (r0 == 0) goto L4f
            X.0CBI r1 = r0.LJLJLJ()
            if (r1 == 0) goto L4f
            X.0PAQ r0 = r2.LJFF
            r1.LJJLJ(r0)
        L4f:
            X.0PAG r0 = r7.i
            r6 = 0
            if (r0 == 0) goto L8d
            boolean r1 = r0.LIZJ
            r0 = 1
            if (r1 != r0) goto L8d
            X.0rPs r0 = X.C309360Bxj.LJIIJJI(r7)
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto Laa
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto Laa
            long r2 = r0.getId()
        L6f:
            X.0PAG r0 = r7.i
            if (r0 == 0) goto L77
            java.lang.String r4 = r0.LIZ
            if (r4 != 0) goto L7b
        L77:
            java.lang.String r4 = "0"
            if (r0 == 0) goto L7d
        L7b:
            int r6 = r0.LIZIZ
        L7d:
            com.bytedance.android.live.network.LiveClient r1 = com.bytedance.android.live.network.LiveClient.get()
            java.lang.Class<com.bytedance.android.livesdk.ktvimpl.realtimechorus.api.RealTimeChorusApi> r0 = com.bytedance.android.livesdk.ktvimpl.realtimechorus.api.RealTimeChorusApi.class
            java.lang.Object r1 = r1.getService(r0)
            com.bytedance.android.livesdk.ktvimpl.realtimechorus.api.RealTimeChorusApi r1 = (com.bytedance.android.livesdk.ktvimpl.realtimechorus.api.RealTimeChorusApi) r1
            r5 = 1
            r1.leaveChorus(r2, r4, r5, r6)
        L8d:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r7.dataCenter
            if (r0 == 0) goto L94
            r0.removeObserver(r7)
        L94:
            java.lang.Class<X.0C8G> r0 = X.C0C8G.class
            X.0AdB r0 = r7.getScopeServiceOrNullInMultiLinkRoom(r0)
            X.0C8G r0 = (X.C0C8G) r0
            if (r0 == 0) goto La9
            X.0CAd r1 = r0.mw()
            if (r1 == 0) goto La9
            X.0CBS r0 = r7.k
            r1.LJIIL(r0)
        La9:
            return
        Laa:
            r2 = 0
            goto L6f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0PO0.onDestroy():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0PAX] */
    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        VerticalDragFrameLayout verticalDragFrameLayout;
        C0PAX c0pax;
        C648140PNp c648140PNp;
        InterfaceC1702406ep<C0PO1> interfaceC1702406epZk1;
        InterfaceC313400CAd interfaceC313400CAdMw;
        String idStr;
        String ownerUserIdString;
        IRoom value;
        IRoom value2;
        String idStr2;
        String ownerUserIdString2;
        IRoom value3;
        IRoom value4;
        super.onCreate();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_multi_enter_room_remove_view_mock", Boolean.TRUE);
        }
        View view = this.contentView;
        C0PO1 value5 = null;
        if (view != null) {
            verticalDragFrameLayout = (VerticalDragFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ev9);
        } else {
            verticalDragFrameLayout = null;
        }
        this.a = verticalDragFrameLayout;
        if (verticalDragFrameLayout != null) {
            TimonTransmit.android_view_View_post(verticalDragFrameLayout, new Runnable() { // from class: X.0POd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iLJIIIIZZ;
                    int iLJIIIIZZ2;
                    int iLJIIIIZZ3;
                    InterfaceC1162204Zt<Integer> interfaceC1162204ZtGl1;
                    InterfaceC1162204Zt<Integer> interfaceC1162204ZtHl1;
                    VerticalDragFrameLayout verticalDragFrameLayout2 = this.a.a;
                    if (verticalDragFrameLayout2 != null) {
                        int iLJIIIIZZ4 = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c2c);
                        C0PO0 c0po0 = this.a;
                        c0po0.getClass();
                        C1593530rSe.A.getClass();
                        C1593530rSe c1593530rSeLIZ = C061G.LIZ();
                        if (c1593530rSeLIZ != null && (interfaceC1162204ZtHl1 = c1593530rSeLIZ.hl1()) != null) {
                            iLJIIIIZZ = interfaceC1162204ZtHl1.getValue().intValue();
                        } else {
                            iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c3c);
                        }
                        C1593530rSe c1593530rSeLIZ2 = C061G.LIZ();
                        if (c1593530rSeLIZ2 != null && (interfaceC1162204ZtGl1 = c1593530rSeLIZ2.gl1()) != null) {
                            iLJIIIIZZ2 = interfaceC1162204ZtGl1.getValue().intValue();
                        } else {
                            iLJIIIIZZ2 = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c3b);
                        }
                        VerticalDragFrameLayout verticalDragFrameLayout3 = c0po0.a;
                        if (verticalDragFrameLayout3 != null) {
                            iLJIIIIZZ3 = verticalDragFrameLayout3.getHeight();
                        } else {
                            iLJIIIIZZ3 = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c3a);
                        }
                        int iLJIL = C1621630sBy.LJIL();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getBottomRange, screenHeight: ");
                        sb.append(iLJIL);
                        sb.append(", publicScreenHeight: ");
                        sb.append(iLJIIIIZZ);
                        sb.append(", height: ");
                        sb.append(iLJIIIIZZ3);
                        sb.append(", bottomMargin: ");
                        sb.append(iLJIIIIZZ2);
                        ALogger.i("RealtimeChorusConcertWidget", StringBuilderCache.release(sb));
                        verticalDragFrameLayout2.d = iLJIIIIZZ4;
                        verticalDragFrameLayout2.e = ((iLJIL - iLJIIIIZZ) - iLJIIIIZZ3) - iLJIIIIZZ2;
                    }
                }
            });
        }
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.b = new C648420POr();
        C648420POr c648420POr = this.b;
        if (c648420POr != null) {
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJJI(this).getRoom();
            if (room == null || (value4 = room.getValue()) == null || (idStr2 = value4.getIdStr()) == null) {
                idStr2 = "";
            }
            InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJJI(this).getRoom();
            if (room2 == null || (value3 = room2.getValue()) == null || (ownerUserIdString2 = value3.getOwnerUserIdString()) == null) {
                ownerUserIdString2 = "";
            }
            c648420POr.LIZ(new C648310POg(context, idStr2, ownerUserIdString2, false, false, "", null, null, this.a));
        }
        C648420POr c648420POr2 = this.b;
        if (c648420POr2 != null) {
            InterfaceC1162204Zt<IRoom> room3 = C309360Bxj.LJIIJJI(this).getRoom();
            if (room3 != null && (value2 = room3.getValue()) != null) {
                idStr = value2.getIdStr();
            } else {
                idStr = null;
            }
            InterfaceC1162204Zt<IRoom> room4 = C309360Bxj.LJIIJJI(this).getRoom();
            if (room4 != null && (value = room4.getValue()) != null) {
                ownerUserIdString = value.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            c648420POr2.LIZJ(idStr, ownerUserIdString, "", false);
        }
        this.dataCenter.observe("cmd_start_rtc_engine", this);
        this.dataCenter.observe("cmd_join_chorus_state", this);
        this.dataCenter.observe("data_dynamic_show_emoji_panel", this);
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observe("data_hide_screen", this);
        }
        C0C8G c0c8g = (C0C8G) getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
        if (c0c8g != null && (interfaceC313400CAdMw = c0c8g.mw()) != null) {
            interfaceC313400CAdMw.LJIILLIIL(this.k, true);
        }
        this.d = new C0PAP("chorus_concert", this);
        this.g = new C0PAT(this);
        Context context2 = this.context;
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        final ConcertTuner concertTuner = new ConcertTuner(context2, this.g);
        final C0PAP c0pap = this.d;
        if (c0pap != null) {
            c0pax = new C0CEW(concertTuner, c0pap) { // from class: X.0PAX
                public final C0PAD LIZIZ;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c0pap);
                    Intrinsics.checkNotNullParameter(concertTuner, "concertTuner");
                    Intrinsics.checkNotNullParameter(c0pap, "chorusEventHandler");
                    this.LIZIZ = concertTuner;
                }

                @Override // X.C0PAE
                public final void LIZJ(Context context3, int i, boolean z, String source) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    this.LIZIZ.LIZJ(i, source, z);
                }
            };
        } else {
            c0pax = null;
        }
        this.j = c0pax;
        C648140PNp.c.getClass();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C648140PNp.class);
        if ((c1627510sLSLJFF instanceof C648140PNp) && (c648140PNp = (C648140PNp) c1627510sLSLJFF) != null && (interfaceC1702406epZk1 = c648140PNp.Zk1()) != null) {
            value5 = interfaceC1702406epZk1.getValue();
        }
        this.c = value5;
        if (value5 != null) {
            C0PAX c0pax2 = this.j;
            Intrinsics.checkNotNull(c0pax2);
            value5.LLLLLLJ(c0pax2);
        }
        C0PO1 c0po1 = this.c;
        if (c0po1 != null) {
            c0po1.LLLLLLIL(concertTuner);
        }
        C0PO1 c0po12 = this.c;
        if (c0po12 != null) {
            C0PAT c0pat = this.g;
            Intrinsics.checkNotNull(c0pat);
            c0po12.LLLLLL(c0pat);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(KVData kVData) {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLJII;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value2;
        boolean zBooleanValue;
        KVData value3 = kVData;
        Intrinsics.checkNotNullParameter(value3, "value");
        String key = value3.getKey();
        if (key != null) {
            C0PAG c0pag = null;
            switch (key.hashCode()) {
                case -1238735384:
                    if (key.equals("cmd_join_chorus_state")) {
                        Object data = value3.getData();
                        if (data instanceof C0PAG) {
                            c0pag = (C0PAG) data;
                        }
                        this.i = c0pag;
                        break;
                    }
                    break;
                case -1122045708:
                    if (key.equals("data_hide_screen")) {
                        Boolean bool = (Boolean) value3.getData();
                        int i = 0;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        View view = this.contentView;
                        if (view != null) {
                            if (zBooleanValue) {
                                i = 4;
                            }
                            view.setVisibility(i);
                            break;
                        }
                    }
                    break;
                case -374564286:
                    if (key.equals("cmd_start_rtc_engine")) {
                        this.h = true;
                        if (this.f != null && (interfaceC1702406epLJIIL = C309360Bxj.LJIIJJI(this).LJIIL()) != null && (value2 = interfaceC1702406epLJIIL.getValue()) != null) {
                            ILinkMicMessageBridge iLinkMicMessageBridge = this.f;
                            Intrinsics.checkNotNull(iLinkMicMessageBridge, "null cannot be cast to non-null type com.ss.ugc.live.sdk.message.data.IMessage");
                            value2.insertMessage((IMessage) iLinkMicMessageBridge, true);
                        }
                        this.f = null;
                        break;
                    }
                    break;
                case 135538046:
                    if (key.equals("data_dynamic_show_emoji_panel")) {
                        String str = (String) value3.getData();
                        if (str == null) {
                            str = "";
                        }
                        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                        if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (iLinkPlayerInfoBridgeLJII = C309430Bxq.LJII(linkUserInfoCenter, str)) != null && (room = C309360Bxj.LJIIJJI(this).getRoom()) != null && (value = room.getValue()) != null) {
                            if (Intrinsics.areEqual(str, value.getOwnerUserIdString())) {
                                RxBus rxBusLIZJ = RxBus.LIZJ();
                                UserProfileEvent userProfileEvent = new UserProfileEvent(value.getOwner());
                                userProfileEvent.setReportType("data_card_linked_anchor");
                                rxBusLIZJ.LIZ(userProfileEvent);
                                break;
                            } else {
                                IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                                if (iInteractService2 != null) {
                                    iInteractService2.openVideoTalkRoomManageDialog(this.context, iLinkPlayerInfoBridgeLJII, Boolean.FALSE, this.dataCenter);
                                    break;
                                }
                            }
                        }
                    }
                    break;
            }
        }
    }
}
