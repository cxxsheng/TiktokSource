package com.bytedance.android.live.liveinteract.plantform.widgt.voicelink;

import X.AbstractC19783912Ly;
import X.C04NE;
import X.C04OI;
import X.C066P;
import X.C0C5S;
import X.C0C62;
import X.C0C7H;
import X.C0C8D;
import X.C0C8G;
import X.C0CAZ;
import X.C0CBI;
import X.C0CC8;
import X.C0CDJ;
import X.C0CLC;
import X.C0CLT;
import X.C0Q4F;
import X.C12M5;
import X.C1637570sbg;
import X.C274780Aj3;
import X.C304610Bq4;
import X.C307960BvT;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310600Bzj;
import X.C312360C6d;
import X.C312660C7h;
import X.C313820CBt;
import X.C314260CDl;
import X.C668970Q5s;
import X.C945080aal;
import X.InterfaceC1702406ep;
import X.InterfaceC312270C5u;
import X.InterfaceC313180C9h;
import X.InterfaceC313400CAd;
import X.InterfaceC314210CDg;
import X.InterfaceC314220CDh;
import X.InterfaceC639450Ovs;
import Y.AConsumerS6S0101100_6;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.component.MultiComponentManager;
import com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.live.multilink.voicechat.api.service.IMultiLinkVoiceService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerClientUIInfoChangeContent;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS14S0000100_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes52.dex */
public final class MultiLinkVoiceGuestContainerWidget extends C0C8D implements C0C5S, C066P {
    public final RadioStateCallback a;
    public final InterfaceC314220CDh b;
    public volatile boolean c;
    public final CompositeDisposable d;
    public int e;
    public int f;
    public Widget g;
    public Widget h;
    public Widget i;
    public IRoom j;
    public boolean k;

    @Override // X.C0C5S
    public final void LLILZIL(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4347;
    }

    @Override // X.C0C8F
    public int getScene() {
        return 0;
    }

    @Override // X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C0C8G Kg() {
        return (C0C8G) getScopeServiceInMultiLinkRoom(C0C8G.class);
    }

    public final void Lg() {
        InterfaceC313180C9h interfaceC313180C9hGh = Kg().Gh();
        if (interfaceC313180C9hGh != null) {
            interfaceC313180C9hGh.LIZLLL("apply_stash_failed", true);
        }
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiLinkVoiceGuestContainerWidget#");
        sb.append(hashCode());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("call onCreate, initFastMode=");
        sb2.append(C0Q4F.LIZIZ());
        sb2.append(" hasRealOnCreate=");
        sb2.append(this.c);
        C0Q4F.LJ(strRelease, StringBuilderCache.release(sb2));
        super.onCreate();
        Lazy<MultiComponentManager> lazy = MultiComponentManager.e;
        MultiComponentManager multiComponentManagerLIZ = C312660C7h.LIZ();
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        multiComponentManagerLIZ.LIZIZ(this, context, this.dataCenter, true);
        if (C668970Q5s.LJJJ()) {
            C0C8G c0c8gKg = Kg();
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            c0c8gKg.init(context2);
        }
        enableSubWidgetManager();
        if (!C0Q4F.LIZIZ()) {
            th();
        }
        this.b.LIZ(this);
    }

    public final void th() throws JSONException {
        InterfaceC312270C5u value;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiLinkVoiceGuestContainerWidget#");
        sb.append(hashCode());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("call realOnCreate, hasRealOnCreate = ");
        sb2.append(this.c);
        C0Q4F.LJ(strRelease, StringBuilderCache.release(sb2));
        if (this.c) {
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            TalkRoomBusinessFullLinkMonitor.LJJLIIJ();
            return;
        }
        this.c = true;
        this.j = (IRoom) this.dataCenter.get("data_room");
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJI(this).LJJ();
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null) {
            this.d.add(value.LJJIIJ().subscribe(new AConsumerS94S0100000_6(this, 151)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        Integer num;
        C0CC8 c0cc8;
        InterfaceC639450Ovs interfaceC639450OvsBd;
        C0CDJ c0cdjX4;
        InterfaceC312270C5u value;
        C04NE interactFloatWindowService;
        ILinkMediaManager iLinkMediaManagerLIZ;
        Map<String, C0CLT> linkedHashMap;
        ILinkMediaManager iLinkMediaManagerLIZ2;
        long id;
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiLinkVoiceGuestContainerWidget#");
        sb.append(hashCode());
        C0Q4F.LJ(StringBuilderCache.release(sb), "call onDestroy");
        Integer num2 = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (((num2 != null && 2 == num2.intValue()) || ((num = (Integer) C0C7H.LJIIJ().LIZIZ) != null && 1 == num.intValue())) && !this.k) {
            InteractLinkFullLinkMonitor.LJIJJ("voice_guest_widget_destroy");
            long jCurrentTimeMillis = System.currentTimeMillis();
            LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
            IRoom iRoomLIZLLL = C309430Bxq.LIZLLL();
            if (iRoomLIZLLL != null) {
                id = iRoomLIZLLL.getId();
            } else {
                id = 0;
            }
            Single<C12M5<ILeaveChannelResponse>> singleLeave = linkApi.leave(id, "voice_guest_widget_destroy");
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            singleLeave.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS14S0000100_6(jCurrentTimeMillis, 8), 146), new AConsumerS94S0100000_6((Function1) new ALambdaS14S0000100_6(jCurrentTimeMillis, 9), 146));
        }
        LifecycleOwner lifecycleOwner = this.g;
        if (lifecycleOwner != null && (lifecycleOwner instanceof C0CC8)) {
            c0cc8 = (C0CC8) lifecycleOwner;
        } else {
            c0cc8 = null;
        }
        LifecycleOwner lifecycleOwner2 = this.h;
        if (lifecycleOwner2 != null && (lifecycleOwner2 instanceof C0CC8)) {
            c0cc8 = (C0CC8) lifecycleOwner2;
        }
        LifecycleOwner lifecycleOwner3 = this.i;
        if (lifecycleOwner3 != null && (lifecycleOwner3 instanceof C0CC8)) {
            Intrinsics.checkNotNull(lifecycleOwner3, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
            c0cc8 = (C0CC8) lifecycleOwner3;
        }
        if (c0cc8 != null) {
            interfaceC639450OvsBd = c0cc8.bd();
            c0cdjX4 = c0cc8.X4();
        } else {
            interfaceC639450OvsBd = null;
            c0cdjX4 = null;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interactFloatWindowService = iInteractService.getInteractFloatWindowService()) != null && ((C0CAZ) interactFloatWindowService).LIZ()) {
            String str = LinkmicOnlineFloatWindowManager.W;
            C04OI.LIZ().LLZL(Kg().LJLJLJ());
            C04OI.LIZ().LLLLLZIL(interfaceC639450OvsBd);
            C04OI.LIZ().LLLZIIL(c0cdjX4);
            InterfaceC313400CAd interfaceC313400CAdMw = Kg().mw();
            if (interfaceC313400CAdMw != null && (iLinkMediaManagerLIZ = interfaceC313400CAdMw.LIZ()) != null && iLinkMediaManagerLIZ.LJZI() != null) {
                LinkmicOnlineFloatWindowManager linkmicOnlineFloatWindowManagerLIZ = C04OI.LIZ();
                InterfaceC313400CAd interfaceC313400CAdMw2 = Kg().mw();
                if (interfaceC313400CAdMw2 == null || (iLinkMediaManagerLIZ2 = interfaceC313400CAdMw2.LIZ()) == null || (linkedHashMap = iLinkMediaManagerLIZ2.LJZI()) == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                linkmicOnlineFloatWindowManagerLIZ.LLLZLZ(linkedHashMap);
            }
        } else {
            if (interfaceC639450OvsBd != null) {
                this.dataCenter.lambda$put$1("cmd_linker_live_core_release", Boolean.TRUE);
                interfaceC639450OvsBd.release();
                if (c0cc8 != null) {
                    c0cc8.Pe(null);
                }
                if (c0cdjX4 != null) {
                    c0cdjX4.K1();
                }
            }
            C0CBI c0cbiLJLJLJ = Kg().LJLJLJ();
            if (c0cbiLJLJLJ != null) {
                c0cbiLJLJLJ.onDestroy();
            }
            Integer num3 = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num3 == null || num3.intValue() != 0) {
                this.dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(4));
                C0C7H.LJIIJ().LJIILL(0);
            }
        }
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter instanceof IMiddlewarePageFilter) {
            IMiddlewarePageFilter iMiddlewarePageFilter = (IMiddlewarePageFilter) filter;
            if (iMiddlewarePageFilter.getMap() != null) {
                iMiddlewarePageFilter.putCommonParams("is_link_reserve", "0");
            }
        }
        InterfaceC313400CAd interfaceC313400CAdMw3 = Kg().mw();
        if (interfaceC313400CAdMw3 != null) {
            interfaceC313400CAdMw3.LJ(new C0CLC() { // from class: X.0C8p
                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZ() {
                    return C313020C8r.LJIIJ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZIZ() {
                    return C313020C8r.LIZ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZJ(ILinkMicMessageBridge iLinkMicMessageBridge) {
                    return C313020C8r.LJFF(iLinkMicMessageBridge);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZLLL(ILinkMicMessage iLinkMicMessage) {
                    return C313020C8r.LIZLLL(iLinkMicMessage);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJ(ILinkMicMessageBridge iLinkMicMessageBridge) {
                    return C313020C8r.LJII(iLinkMicMessageBridge);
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
                public final /* synthetic */ Pair LJIIIIZZ(int i, int i2, long j, String str2, String str3) {
                    return C313020C8r.LJIIIZ(str2, str3);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIIZ() {
                    return C313020C8r.LJIIJJI();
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
                public final Pair<Boolean, String> LJIIJ() {
                    C04NE interactFloatWindowService2;
                    this.LIZ.getClass();
                    if (((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getControlServiceExternal().LJIJI()) {
                        return new Pair<>(Boolean.TRUE, "is pk mode");
                    }
                    this.LIZ.getClass();
                    IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                    if (iInteractService2 != null && (interactFloatWindowService2 = iInteractService2.getInteractFloatWindowService()) != null && ((C0CAZ) interactFloatWindowService2).LIZ()) {
                        return new Pair<>(Boolean.TRUE, "linkmic online float window");
                    }
                    return new Pair<>(Boolean.FALSE, "check whether in float window");
                }
            });
        }
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJI(this).LJJ();
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null) {
            value.reset();
        }
        this.d.dispose();
        C312360C6d.LIZIZ();
        Lazy<MultiComponentManager> lazy = MultiComponentManager.e;
        C312660C7h.LIZ().LIZLLL(this.context);
        if (C668970Q5s.LJJJ()) {
            Kg().release();
        }
        this.h = null;
        this.g = null;
        this.i = null;
    }

    @Override // X.C0C5S
    public final void r(ILinkerClientUIInfoChangeContent iLinkerClientUIInfoChangeContent) {
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ != null) {
            iVoiceChatGuestServiceLIZ.onClientUIInfoChangeMessage(iLinkerClientUIInfoChangeContent);
        }
    }

    @Override // X.C0C5S
    public final void F5(int i) {
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ != null) {
            iVoiceChatGuestServiceLIZ.onClickToolbar(i);
        }
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService != null) {
            iKtvService.onClickToolbar(i);
        }
    }

    public final void uh(boolean z) {
        C04NE interactFloatWindowService;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interactFloatWindowService = iInteractService.getInteractFloatWindowService()) != null) {
            ((C0CAZ) interactFloatWindowService).LIZLLL(z);
        }
    }

    @Override // X.C066P
    public final void LJLJJI(IRoom room) {
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        Intrinsics.checkNotNullParameter(room, "room");
        this.j = room;
        C0C62 c0c62LJI = C309360Bxj.LJI(this);
        if (c0c62LJI != null && (interfaceC1702406epLJJ = c0c62LJI.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MultiLinkVoiceGuestContainerWidget#");
            sb.append(hashCode());
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initFastMode, scene = ");
            sb2.append(value.LJJIII().LIZ);
            sb2.append(", uiLayout = ");
            sb2.append(value.LJJIII().LIZIZ);
            C0Q4F.LJ(strRelease, StringBuilderCache.release(sb2));
            this.e = value.LJJIII().LIZ;
            this.f = value.LJJIII().LIZIZ;
            Jg(value.LJJIII().LIZ, value.LJJIII().LIZIZ, "fast_init_mode");
        }
    }

    @Override // X.C0C5S
    public final void l1(ILinkMicMessageBridge iLinkMicMessageBridge) {
        Number numberValueOf;
        int uiLayout;
        if (iLinkMicMessageBridge != null) {
            numberValueOf = Long.valueOf(iLinkMicMessageBridge.getScene());
        } else {
            numberValueOf = 0;
        }
        int iIntValue = numberValueOf.intValue();
        if (iLinkMicMessageBridge != null) {
            uiLayout = iLinkMicMessageBridge.getUiLayout();
        } else {
            uiLayout = 0;
        }
        if (C310600Bzj.LIZLLL(iIntValue, uiLayout) && iLinkMicMessageBridge != null) {
            iLinkMicMessageBridge.setScene(9L);
            iLinkMicMessageBridge.setUiLayout(0);
        }
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ != null) {
            iVoiceChatGuestServiceLIZ.onSwitchSceneMessage(iLinkMicMessageBridge);
        }
        ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).onSwitchSceneMessage(iLinkMicMessageBridge);
    }

    @Override // X.C066P
    public final void LJLLJ(IRoom room) throws JSONException {
        int iHashCode;
        int iHashCode2;
        boolean z;
        C0CC8 c0cc8;
        C0CC8 c0cc82;
        Intrinsics.checkNotNullParameter(room, "room");
        if (C0Q4F.LIZIZ()) {
            Widget widget = this.g;
            if (widget != null) {
                iHashCode = widget.hashCode();
            } else {
                iHashCode = 0;
            }
            Widget widget2 = this.h;
            if (widget2 != null) {
                iHashCode2 = widget2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MultiLinkVoiceGuestContainerWidget#");
            sb.append(hashCode());
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("call updateFullMode, voiceChatWidgetHashCode = ");
            sb2.append(iHashCode);
            sb2.append(", ktvRoomWidgetHashCode = ");
            sb2.append(iHashCode2);
            C0Q4F.LJ(strRelease, StringBuilderCache.release(sb2));
            this.j = room;
            th();
            Widget widget3 = this.g;
            if (widget3 != null && widget3.hashCode() == iHashCode) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                LifecycleOwner lifecycleOwner = this.g;
                if ((lifecycleOwner instanceof C0CC8) && (c0cc82 = (C0CC8) lifecycleOwner) != null) {
                    c0cc82.LJLLJ(room);
                }
            }
            Widget widget4 = this.h;
            if (widget4 != null && widget4.hashCode() == iHashCode2) {
                LifecycleOwner lifecycleOwner2 = this.h;
                if ((lifecycleOwner2 instanceof C0CC8) && (c0cc8 = (C0CC8) lifecycleOwner2) != null) {
                    c0cc8.LJLLJ(room);
                }
            }
        }
    }

    public MultiLinkVoiceGuestContainerWidget(RadioStateCallback radioStateCallback, InterfaceC314220CDh liveCycleCallback) {
        Intrinsics.checkNotNullParameter(liveCycleCallback, "liveCycleCallback");
        this.a = radioStateCallback;
        this.b = liveCycleCallback;
        this.d = new CompositeDisposable();
    }

    public final void Ig(InterfaceC314210CDg interfaceC314210CDg, int i) {
        long roomId;
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
        IRoom iRoom = this.j;
        if (iRoom != null) {
            roomId = iRoom.getRoomId();
        } else {
            roomId = 0;
        }
        Single<AbstractC19783912Ly> singleApplyStash = linkApi.applyStash(roomId, 0, i);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = singleApplyStash.compose(new C945080aal()).subscribe(new AConsumerS6S0101100_6(interfaceC314210CDg, jCurrentTimeMillis, 0), new AConsumerS6S0101100_6(interfaceC314210CDg, jCurrentTimeMillis, 1));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.d.add(disposableSubscribe);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // X.C0C5S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSei(java.lang.String r5, X.C0C61 r6) {
        /*
            r4 = this;
            java.lang.String r0 = "sei"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "info"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r6.LIZ
            r3 = 2
            r2 = 0
            if (r0 == 0) goto L24
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r4.j
            int r1 = X.C1807306vk.LIZIZ(r0, r2)
            boolean r0 = X.C1807306vk.LIZ(r1, r3)
            if (r0 == 0) goto L32
            r0 = 8
            boolean r0 = X.C1807306vk.LIZ(r1, r0)
            if (r0 == 0) goto L32
        L24:
            X.0CBt r0 = com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService.Companion
            r0.getClass()
            com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService r0 = X.C313820CBt.LIZ()
            if (r0 == 0) goto L32
            r0.onSei(r5, r6)
        L32:
            boolean r0 = r6.LIZ
            if (r0 == 0) goto L4a
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r4.j
            int r1 = X.C1807306vk.LIZIZ(r0, r2)
            boolean r0 = X.C1807306vk.LIZ(r1, r3)
            if (r0 == 0) goto L57
            r0 = 16
            boolean r0 = X.C1807306vk.LIZ(r1, r0)
            if (r0 == 0) goto L57
        L4a:
            java.lang.Class<com.bytedance.android.livesdk.ktvapi.IKtvService> r0 = com.bytedance.android.livesdk.ktvapi.IKtvService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.ktvapi.IKtvService r0 = (com.bytedance.android.livesdk.ktvapi.IKtvService) r0
            if (r0 == 0) goto L57
            r0.onSei(r5, r6)
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceGuestContainerWidget.onSei(java.lang.String, X.0C61):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0119  */
    @Override // X.C0C5S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean interceptCloseRoom(final java.lang.Runnable r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceGuestContainerWidget.interceptCloseRoom(java.lang.Runnable, boolean):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Jg(int i, int i2, final String str) {
        RxBus.LIZJ().LIZ(new C314260CDl(2));
        RxBus.LIZJ().LIZ(new C314260CDl(1));
        if (i != 5) {
            if (i != 9) {
                if (i != 16) {
                    return;
                }
            } else {
                if (i2 == 61) {
                    if (this.i != null) {
                        return;
                    }
                    Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
                    if (num != null && num.intValue() == 1) {
                        C0C7H.LJIIJ().LJIILL(0);
                    }
                    Widget widgetCreateRealTimeChorusRoomGuestWidget = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).createRealTimeChorusRoomGuestWidget(this.a);
                    this.i = widgetCreateRealTimeChorusRoomGuestWidget;
                    if (this.g != null) {
                        Intrinsics.checkNotNull(widgetCreateRealTimeChorusRoomGuestWidget, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                        LifecycleOwner lifecycleOwner = this.g;
                        Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                        ((C0CC8) widgetCreateRealTimeChorusRoomGuestWidget).w5(((C0CC8) lifecycleOwner).X4());
                        LifecycleOwner lifecycleOwner2 = this.i;
                        Intrinsics.checkNotNull(lifecycleOwner2, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                        LifecycleOwner lifecycleOwner3 = this.g;
                        Intrinsics.checkNotNull(lifecycleOwner3, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                        ((C0CC8) lifecycleOwner2).Pe(((C0CC8) lifecycleOwner3).bd());
                        LifecycleOwner lifecycleOwner4 = this.i;
                        Intrinsics.checkNotNull(lifecycleOwner4, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                        LifecycleOwner lifecycleOwner5 = this.g;
                        Intrinsics.checkNotNull(lifecycleOwner5, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                        ((C0CC8) lifecycleOwner4).LLLZ(((C0CC8) lifecycleOwner5).LLJJJIL());
                    }
                    if (this.h != null) {
                        LifecycleOwner lifecycleOwner6 = this.i;
                        Intrinsics.checkNotNull(lifecycleOwner6, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                        LifecycleOwner lifecycleOwner7 = this.h;
                        Intrinsics.checkNotNull(lifecycleOwner7, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                        ((C0CC8) lifecycleOwner6).w5(((C0CC8) lifecycleOwner7).X4());
                        LifecycleOwner lifecycleOwner8 = this.i;
                        Intrinsics.checkNotNull(lifecycleOwner8, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                        LifecycleOwner lifecycleOwner9 = this.h;
                        Intrinsics.checkNotNull(lifecycleOwner9, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                        ((C0CC8) lifecycleOwner8).Pe(((C0CC8) lifecycleOwner9).bd());
                        LifecycleOwner lifecycleOwner10 = this.i;
                        Intrinsics.checkNotNull(lifecycleOwner10, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                        LifecycleOwner lifecycleOwner11 = this.h;
                        Intrinsics.checkNotNull(lifecycleOwner11, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                        ((C0CC8) lifecycleOwner10).LLLZ(((C0CC8) lifecycleOwner11).LLJJJIL());
                    }
                    this.subWidgetManager.unload(this.h);
                    this.subWidgetManager.unload(this.g);
                    this.g = null;
                    this.h = null;
                    this.subWidgetManager.load(R.id._40j_res_0x7f0ac8d6, this.i, false);
                    return;
                }
                if (this.h != null) {
                    return;
                }
                Integer num2 = (Integer) C0C7H.LJIIJ().LIZIZ;
                if (num2 != null && num2.intValue() == 1) {
                    C0C7H.LJIIJ().LJIILL(0);
                }
                Widget widgetCreateKtvRoomGuestWidget = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).createKtvRoomGuestWidget(this.a);
                this.h = widgetCreateKtvRoomGuestWidget;
                if (this.g != null) {
                    Intrinsics.checkNotNull(widgetCreateKtvRoomGuestWidget, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                    LifecycleOwner lifecycleOwner12 = this.g;
                    Intrinsics.checkNotNull(lifecycleOwner12, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                    ((C0CC8) widgetCreateKtvRoomGuestWidget).w5(((C0CC8) lifecycleOwner12).X4());
                    LifecycleOwner lifecycleOwner13 = this.h;
                    Intrinsics.checkNotNull(lifecycleOwner13, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                    LifecycleOwner lifecycleOwner14 = this.g;
                    Intrinsics.checkNotNull(lifecycleOwner14, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                    ((C0CC8) lifecycleOwner13).Pe(((C0CC8) lifecycleOwner14).bd());
                    LifecycleOwner lifecycleOwner15 = this.h;
                    Intrinsics.checkNotNull(lifecycleOwner15, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                    LifecycleOwner lifecycleOwner16 = this.g;
                    Intrinsics.checkNotNull(lifecycleOwner16, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                    ((C0CC8) lifecycleOwner15).LLLZ(((C0CC8) lifecycleOwner16).LLJJJIL());
                }
                if (this.i != null) {
                    LifecycleOwner lifecycleOwner17 = this.h;
                    Intrinsics.checkNotNull(lifecycleOwner17, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                    LifecycleOwner lifecycleOwner18 = this.i;
                    Intrinsics.checkNotNull(lifecycleOwner18, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                    ((C0CC8) lifecycleOwner17).w5(((C0CC8) lifecycleOwner18).X4());
                    LifecycleOwner lifecycleOwner19 = this.h;
                    Intrinsics.checkNotNull(lifecycleOwner19, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                    LifecycleOwner lifecycleOwner20 = this.i;
                    Intrinsics.checkNotNull(lifecycleOwner20, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                    ((C0CC8) lifecycleOwner19).Pe(((C0CC8) lifecycleOwner20).bd());
                    LifecycleOwner lifecycleOwner21 = this.h;
                    Intrinsics.checkNotNull(lifecycleOwner21, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                    LifecycleOwner lifecycleOwner22 = this.i;
                    Intrinsics.checkNotNull(lifecycleOwner22, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                    ((C0CC8) lifecycleOwner21).LLLZ(((C0CC8) lifecycleOwner22).LLJJJIL());
                }
                this.subWidgetManager.unload(this.g);
                this.subWidgetManager.unload(this.i);
                this.g = null;
                this.i = null;
                this.subWidgetManager.load(R.id._40j_res_0x7f0ac8d6, this.h, false);
                if (!C0Q4F.LIZIZ() || !(this.h instanceof C0CC8) || this.j == null) {
                    return;
                }
                if ("fast_init_mode".equals(str)) {
                    LifecycleOwner lifecycleOwner23 = this.h;
                    Intrinsics.checkNotNull(lifecycleOwner23, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                    IRoom iRoom = this.j;
                    Intrinsics.checkNotNull(iRoom);
                    ((C0CC8) lifecycleOwner23).LJLJJI(iRoom);
                    return;
                }
                LifecycleOwner lifecycleOwner24 = this.h;
                Intrinsics.checkNotNull(lifecycleOwner24, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
                IRoom iRoom2 = this.j;
                Intrinsics.checkNotNull(iRoom2);
                ((C0CC8) lifecycleOwner24).LJLLJ(iRoom2);
                return;
            }
        }
        if (this.g != null) {
            return;
        }
        Integer num3 = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num3 != null && num3.intValue() == 1) {
            C0C7H.LJIIJ().LJIILL(0);
        }
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
            multiSceneEnterRoomStatisticsUtilsLIZ.LJFF();
        }
        Widget widgetCreateVoiceChatRoomGuestWidget = ((IMultiLinkVoiceService) ServiceManager.LJIIJ(IMultiLinkVoiceService.class)).createVoiceChatRoomGuestWidget(this.a, new InterfaceC314220CDh() { // from class: X.0CCA
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC314220CDh
            public final void LIZ(Widget selfWidget) {
                Intrinsics.checkNotNullParameter(selfWidget, "selfWidget");
                if (C0Q4F.LIZIZ() && (selfWidget instanceof C0CC8) && this.LIZ.j != null) {
                    if ("fast_init_mode".equals(str)) {
                        IRoom iRoom3 = this.LIZ.j;
                        Intrinsics.checkNotNull(iRoom3);
                        ((C0CC8) selfWidget).LJLJJI(iRoom3);
                    } else {
                        IRoom iRoom4 = this.LIZ.j;
                        Intrinsics.checkNotNull(iRoom4);
                        ((C0CC8) selfWidget).LJLLJ(iRoom4);
                    }
                }
            }
        });
        this.g = widgetCreateVoiceChatRoomGuestWidget;
        if (this.h != null) {
            Intrinsics.checkNotNull(widgetCreateVoiceChatRoomGuestWidget, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
            LifecycleOwner lifecycleOwner25 = this.h;
            Intrinsics.checkNotNull(lifecycleOwner25, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
            ((C0CC8) widgetCreateVoiceChatRoomGuestWidget).w5(((C0CC8) lifecycleOwner25).X4());
            LifecycleOwner lifecycleOwner26 = this.g;
            Intrinsics.checkNotNull(lifecycleOwner26, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
            LifecycleOwner lifecycleOwner27 = this.h;
            Intrinsics.checkNotNull(lifecycleOwner27, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
            ((C0CC8) lifecycleOwner26).Pe(((C0CC8) lifecycleOwner27).bd());
            LifecycleOwner lifecycleOwner28 = this.g;
            Intrinsics.checkNotNull(lifecycleOwner28, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
            LifecycleOwner lifecycleOwner29 = this.h;
            Intrinsics.checkNotNull(lifecycleOwner29, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
            ((C0CC8) lifecycleOwner28).LLLZ(((C0CC8) lifecycleOwner29).LLJJJIL());
        }
        if (this.i != null) {
            LifecycleOwner lifecycleOwner30 = this.g;
            Intrinsics.checkNotNull(lifecycleOwner30, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
            LifecycleOwner lifecycleOwner31 = this.i;
            Intrinsics.checkNotNull(lifecycleOwner31, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
            ((C0CC8) lifecycleOwner30).w5(((C0CC8) lifecycleOwner31).X4());
            LifecycleOwner lifecycleOwner32 = this.g;
            Intrinsics.checkNotNull(lifecycleOwner32, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
            LifecycleOwner lifecycleOwner33 = this.i;
            Intrinsics.checkNotNull(lifecycleOwner33, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
            ((C0CC8) lifecycleOwner32).Pe(((C0CC8) lifecycleOwner33).bd());
            LifecycleOwner lifecycleOwner34 = this.g;
            Intrinsics.checkNotNull(lifecycleOwner34, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
            LifecycleOwner lifecycleOwner35 = this.i;
            Intrinsics.checkNotNull(lifecycleOwner35, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.IVoiceGuestLinkService");
            ((C0CC8) lifecycleOwner34).LLLZ(((C0CC8) lifecycleOwner35).LLJJJIL());
        }
        this.subWidgetManager.unload(this.h);
        this.subWidgetManager.unload(this.i);
        this.h = null;
        this.i = null;
        this.subWidgetManager.load(R.id._40j_res_0x7f0ac8d6, this.g, false);
        C0Q4F.LJ("loadVoiceChatGuestWidget", "call mWidgetManager.load finish.");
    }
}
