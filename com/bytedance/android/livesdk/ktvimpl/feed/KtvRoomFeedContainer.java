package com.bytedance.android.livesdk.ktvimpl.feed;

import X.C0CCT;
import X.C0PV6;
import X.C0PVX;
import X.C0PYS;
import X.C0PZC;
import X.C0PZW;
import X.C0XNL;
import X.C269880Ab9;
import X.C312290C5w;
import X.C650960PYl;
import X.C654330Pem;
import X.C654360Pep;
import X.C666900Pz3;
import X.C668970Q5s;
import X.C669330Q7c;
import X.InterfaceC1162704Zy;
import X.InterfaceC1429805bx;
import X.InterfaceC1591810rPs;
import X.InterfaceC649980PUr;
import X.InterfaceC650460PWn;
import X.InterfaceC654370Peq;
import X.InterfaceC654430Pew;
import X.InterfaceC654470Pf0;
import X.InterfaceC669630Q8g;
import X.InterfaceC904270ZSs;
import X.InterfaceC908010Zcy;
import X.InterfaceC908770ZeC;
import X.InterfaceC908870ZeM;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.api.KtvLinkApis;
import com.bytedance.android.livesdk.ktvimpl.base.sei.KtvSeiProcessor;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.KtvRoomSeatDataDispatcher;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.subwidget.KtvRoomContainerWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.previewsongs.KtvPreviewSongsWidget;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView;
import com.bytedance.android.livesdkapi.feed.data.FeedViewRoomInfoStore;
import com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView;
import com.bytedance.android.livesdkapi.ktv.KTVRoomFeedModel;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.InteractFeedActionCaller;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.livesdkapi.util.IInteractPlayView;
import com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class KtvRoomFeedContainer extends FrameLayout implements IKtvRoomFeedView, InterfaceC1429805bx, C0PVX, InterfaceC654470Pf0, InterfaceC649980PUr, InterfaceC654370Peq {
    public boolean a;
    public int b;
    public C669330Q7c c;
    public boolean d;
    public IMultiScenePreviewStatistics e;
    public IRenderView f;
    public boolean g;
    public boolean h;
    public boolean i;
    public IRoom j;
    public List<? extends LinkPlayerInfo> k;
    public final CompositeDisposable l;

    /* renamed from: m, reason: collision with root package name */
    public final C0PZW f6711m;
    public final LifecycleRegistry n;
    public boolean o;
    public final ConcurrentHashMap<String, Object> p;
    public final Lazy q;
    public Integer r;
    public LivePlayerView s;

    /* renamed from: t, reason: collision with root package name */
    public final KtvRoomContainerWidget f6712t;
    public final KtvSeiProcessor u;
    public C654330Pem v;

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void A0(String str, String str2) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final Observable<InterfaceC908870ZeM> LJJIJIL() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJIJLIJ(String str) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJLLLL(JSONObject jSONObject) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLLLIIL(Room room) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLLLLLL(int i, int i2) {
    }

    @Override // X.InterfaceC649980PUr
    public final void O10() {
    }

    @Override // X.InterfaceC649980PUr
    public final void Oe0() {
    }

    @Override // X.InterfaceC649980PUr
    public final void Q70() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public HashMap<String, Object> getChatRoomEnterRoomExtraParam() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public String getCurrentSingUserIdString() {
        return "";
    }

    public String getFeedViewName() {
        return "KtvRoomFeedView";
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public InterfaceC908770ZeC getIKtvInteractFeedView() {
        return null;
    }

    public C0PZC getIMultiFeedView() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public InterfaceC904270ZSs getIPkFeedView() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public List<String> getImCacheTags() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public IKtvComponentFeedView getKtvComponentFeedView() {
        return null;
    }

    public ViewGroup getKtvVideoContainer() {
        return null;
    }

    @Override // X.InterfaceC649980PUr
    public final void gp0() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setLivePlayerClient(ILivePlayerClient iLivePlayerClient) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setLivePlayerContainerAbility(InterfaceC669630Q8g interfaceC669630Q8g) {
    }

    public final Integer getCurSubScene() {
        return this.r;
    }

    @Override // X.InterfaceC654370Peq
    public List<LinkPlayerInfo> getFeedGuestList() {
        return this.k;
    }

    @Override // X.InterfaceC654370Peq
    public IRoom getFeedRoom() {
        return this.j;
    }

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        return this.n;
    }

    public final List<LinkPlayerInfo> getMGuestList() {
        return this.k;
    }

    public final IRoom getMRoom() {
        return this.j;
    }

    public final KtvSeiProcessor getSeiProcessor() {
        return this.u;
    }

    public final int getShowFrom() {
        return this.b;
    }

    public final boolean getSmallWindow() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public final void LJIIIIZZ() {
        this.f6711m.getClass();
    }

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public Object getCurrentSeiParseResultData() {
        this.f6711m.getClass();
        return null;
    }

    public FeedViewRoomInfoStore getFeedViewRoomInfoStore() {
        return IKtvRoomFeedView.DefaultImpls.getFeedViewRoomInfoStore(this);
    }

    public final KtvContext getKtvContext() {
        return this.f6712t.x;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public Object getKtvSeiModelObject() {
        this.f6711m.getClass();
        return null;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public View getViewCompat() {
        return IInteractFeedView.DefaultImpls.LIZ(this);
    }

    private final RecyclableWidgetManager getWidgetManager() {
        return (RecyclableWidgetManager) this.q.getValue();
    }

    @Override // X.InterfaceC654370Peq
    public Context getFeedContext() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public List<LinkPlayerInfo> getOnlineList() {
        List list = this.k;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ALogger.i("coreVm排查", "预览流onAttachedToWindow");
        C0PYS.LJ = false;
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ALogger.i("coreVm排查", "预览流onDetachedFromWindow");
        super.onDetachedFromWindow();
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LIZIZ() {
        this.o = false;
        this.i = true;
        this.f6711m.getClass();
        this.f6712t.gp0();
        if (KtvSettingHelper.LJIJJLI()) {
            C650960PYl.LJ(this);
            C650960PYl.LIZ(this, "KtvRoomFeedContainer onViewHolderSelected");
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void onViewHolderUnSelected() {
        this.i = false;
        this.o = false;
        this.f6711m.getClass();
        this.f6712t.Q70();
        if (KtvSettingHelper.LJIJJLI()) {
            C650960PYl.LJFF(this);
            C650960PYl.LIZIZ(this, "KtvFeedContainer onViewHolderUnSelected");
        }
    }

    public final void LIZLLL() {
        InterfaceC654430Pew interfaceC654430Pew;
        getKtvContext().i.LIZIZ(this.f6712t);
        RecyclableWidgetManager widgetManager = getWidgetManager();
        if (widgetManager != null) {
            widgetManager.load((ViewGroup) this, (Widget) this.f6712t, false);
        }
        KtvRoomContainerWidget ktvRoomContainerWidget = this.f6712t;
        KeyEvent.Callback callback = null;
        if (ktvRoomContainerWidget != null) {
            callback = ktvRoomContainerWidget.contentView;
        }
        if ((callback instanceof InterfaceC654430Pew) && (interfaceC654430Pew = (InterfaceC654430Pew) callback) != null) {
            getKtvContext().i.LIZIZ(interfaceC654430Pew);
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJIIIZ() {
        if (KtvSettingHelper.LJIJJLI() && (!KtvSettingHelper.LJIJ() || !this.d)) {
            C650960PYl.LIZIZ(this, "KtvRoomFeedContainer onViewHolderPause");
            C650960PYl.LIZJ(this);
        }
        KtvPreviewSongsWidget ktvPreviewSongsWidget = this.f6712t.M;
        if (ktvPreviewSongsWidget != null) {
            ktvPreviewSongsWidget.a.f = false;
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public final void LJIIJJI() {
        if (this.o) {
            Bitmap bitmapLIZJ = KtvUtilsKt.LIZJ(getContext(), this.f, this.s);
            C0CCT c0cct = this.f6712t.l;
            if (c0cct != null) {
                c0cct.LJLLLL(bitmapLIZJ);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setRenderViewBitmapToMockView ;; renderViewBitmap == ");
            sb.append(bitmapLIZJ);
            ALogger.i("alog_ktv_smooth_enter_room", StringBuilderCache.release(sb));
            return;
        }
        C0CCT c0cct2 = this.f6712t.l;
        if (c0cct2 != null) {
            c0cct2.LJLLLL(null);
        }
        ALogger.i("alog_ktv_smooth_enter_room", "setRenderViewBitmapToMockView ;; not open video");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJIJI() {
        if (KtvSettingHelper.LJIJJLI() && ((Boolean) KtvSettingHelper.LJLJJI.getValue()).booleanValue() && this.i) {
            C650960PYl.LIZ(this, "KtvRoomFeedContainer onViewHolderResume");
            C650960PYl.LIZLLL(this);
        }
        KtvPreviewSongsWidget ktvPreviewSongsWidget = this.f6712t.M;
        if (ktvPreviewSongsWidget != null) {
            ktvPreviewSongsWidget.a.f = true;
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public HashMap<String, Object> getKtvEnterRoomExtraParam() {
        this.d = true;
        HashMap<String, Object> map = new HashMap<>();
        map.put("ktvContext", getKtvContext());
        map.put("ktv_scene_widget", this.f6712t);
        Integer num = this.r;
        if (num != null) {
            map.put("ktv_feed_subScene", Integer.valueOf(num.intValue()));
        }
        return map;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJJ() {
        if (this.g) {
            return;
        }
        this.g = true;
        IRoom iRoom = this.j;
        if (iRoom != null) {
            KtvLinkApis ktvLinkApis = (KtvLinkApis) LiveClient.get().getService(KtvLinkApis.class);
            long id = iRoom.getId();
            long j = KtExtFunsKt.parseLong(iRoom.getOwnerUserIdString());
            String ownerUserIdString = iRoom.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            Disposable disposableSubscribe = ktvLinkApis.getLinkListV2(id, j, ownerUserIdString, iRoom.isOfficialChannelRoom()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 509), 222), new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR), 222));
            if (disposableSubscribe != null) {
                this.l.add(disposableSubscribe);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void reset() {
        IRoom value;
        boolean z;
        InterfaceC1162704Zy<IRoom> interactionDataPrepared;
        InterfaceC1591810rPs roomDataContext = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(null, 0L);
        if (roomDataContext != null && (interactionDataPrepared = roomDataContext.getInteractionDataPrepared()) != null) {
            value = interactionDataPrepared.getValue();
        } else {
            value = null;
        }
        if (value != null) {
            z = true;
        } else {
            z = false;
        }
        if (((Boolean) KtvSettingHelper.LJI.getValue()).booleanValue() && z) {
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("KtvRoomFeedContainer ;; is enter room so return");
            sb.append(", invoke class :");
            sb.append(KtvRoomFeedContainer.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            return;
        }
        if (this.h && ((Boolean) C668970Q5s.LLIIIILZ.getValue(null, C668970Q5s.LIZ[109])).booleanValue()) {
            return;
        }
        this.h = true;
        this.c = null;
        this.f6712t.O10();
        this.f6711m.getClass();
        this.u.LJ();
        this.l.dispose();
        getKtvContext().i.LIZ = null;
        Disposable disposable = getKtvContext().b;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        if (KtvSettingHelper.LJIILIIL().booleanValue()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        }
    }

    @Override // X.InterfaceC649980PUr
    public final void sU0() {
        KtvRoomSeatDataDispatcher ktvRoomSeatDataDispatcher = this.f6712t.H;
        if (ktvRoomSeatDataDispatcher != null) {
            ktvRoomSeatDataDispatcher.LIZLLL = true;
            ktvRoomSeatDataDispatcher.LIZ = this.j;
            ktvRoomSeatDataDispatcher.LIZJ = this.c;
            ktvRoomSeatDataDispatcher.LIZIZ = null;
            ktvRoomSeatDataDispatcher.LJFF();
            ktvRoomSeatDataDispatcher.LJ();
        }
        LIZLLL();
        if (KtvSettingHelper.LJIJ()) {
            this.d = false;
            this.f6712t.gp0();
        }
        this.f6712t.d = getWidgetManager();
        C654330Pem c654330Pem = this.v;
        if (c654330Pem != null) {
            C0PV6 musicEntity = this.f6712t.y.getMusicEntity();
            MusicPanel musicPanelLIZ = musicEntity.LIZ();
            ArrayList arrayList = new ArrayList();
            if (musicPanelLIZ != null) {
                arrayList.add(musicPanelLIZ);
            }
            c654330Pem.LJFF.getClass();
            c654330Pem.LJFF.LIZ = musicEntity.LIZ();
            c654330Pem.LJFF.LIZIZ = musicEntity.LIZIZ();
            InterfaceC650460PWn linkEntity = this.f6712t.y.getLinkEntity();
            C654360Pep c654360Pep = c654330Pem.LJI;
            c654360Pep.LIZ.LIZJ.setFeedGuestList(linkEntity.getOnlineUserList());
            this.f6712t.Hh(c654330Pem);
        }
        if (!KtvSettingHelper.LJIJ()) {
            KtvRoomContainerWidget ktvRoomContainerWidget = this.f6712t;
            ALambdaS846S0100000_15 aLambdaS846S0100000_15 = new ALambdaS846S0100000_15(this, 405);
            ktvRoomContainerWidget.getClass();
            C0CCT c0cct = ktvRoomContainerWidget.l;
            if (c0cct != null) {
                c0cct.LJZI(aLambdaS846S0100000_15);
            }
        }
        getKtvContext().i.LIZ = this;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJLI(JSONObject jSONObject) {
        IKtvRoomFeedView.DefaultImpls.updateRadioTextSei(this, jSONObject);
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLIIJLIL(IMultiScenePreviewStatistics iMultiScenePreviewStatistics) {
        this.e = iMultiScenePreviewStatistics;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public final void setCurSubScene(Integer num) {
        this.r = num;
    }

    @Override // X.InterfaceC654370Peq
    public void setFeedGuestList(List<? extends LinkPlayerInfo> list) {
        this.k = list;
    }

    public final void setMGuestList(List<? extends LinkPlayerInfo> list) {
        this.k = list;
    }

    public final void setMRoom(IRoom iRoom) {
        this.j = iRoom;
    }

    public final void setShowFrom(int i) {
        this.b = i;
    }

    public final void setSmallWindow(boolean z) {
        this.a = z;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void L0(MessageHub hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public final void LJIIJ(List<? extends ILinkPlayerInfoBridge> list) {
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo>");
        this.k = list;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJIJIIJI(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJIL(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJ(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJI(List<? extends IMessage> msgList) {
        Intrinsics.checkNotNullParameter(msgList, "msgList");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJL(Map<String, ? extends InterfaceC908010Zcy> map) {
        Intrinsics.checkNotNullParameter(map, "map");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJLZIJ(HashMap<String, Boolean> talkStateMap) {
        Intrinsics.checkNotNullParameter(talkStateMap, "talkStateMap");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJLL(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void e0(InteractFeedActionCaller caller) {
        Intrinsics.checkNotNullParameter(caller, "caller");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setInteractPlayView(IInteractPlayView interactPlayView) {
        Intrinsics.checkNotNullParameter(interactPlayView, "interactPlayView");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJIILJJIL(String str) {
        if (str == null) {
            return;
        }
        this.u.LIZLLL(this, str);
    }

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public void setDataMergeCenter(Object dataMergeCenter) {
        C669330Q7c c669330Q7c;
        Intrinsics.checkNotNullParameter(dataMergeCenter, "dataMergeCenter");
        if (dataMergeCenter instanceof C669330Q7c) {
            c669330Q7c = (C669330Q7c) dataMergeCenter;
        } else {
            c669330Q7c = null;
        }
        this.c = c669330Q7c;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.f.KtvRoomFeedContainer", "com_bytedance_android_livesdk_ktvimpl_feed_KtvRoomFeedContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.f.KtvRoomFeedContainer", "com_bytedance_android_livesdk_ktvimpl_feed_KtvRoomFeedContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setLivePlayerView(IRenderView iRenderView) {
        LivePlayerView livePlayerView;
        this.f = iRenderView;
        ViewParent parent = null;
        if (iRenderView != null) {
            parent = iRenderView.getParent();
        }
        if ((parent instanceof LivePlayerView) && (livePlayerView = (LivePlayerView) parent) != null) {
            this.s = livePlayerView;
        }
        KtvRoomContainerWidget ktvRoomContainerWidget = this.f6712t;
        ALambdaS846S0100000_15 aLambdaS846S0100000_15 = new ALambdaS846S0100000_15(iRenderView, 406);
        ktvRoomContainerWidget.getClass();
        C0CCT c0cct = ktvRoomContainerWidget.l;
        if (c0cct != null) {
            c0cct.LJZI(aLambdaS846S0100000_15);
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public final void onKtvVideoStateChange(VideoStateSeiData videoSei) {
        Intrinsics.checkNotNullParameter(videoSei, "videoSei");
        if (this.f == null) {
            return;
        }
        String str = videoSei.LIZ;
        if (str != null && str.length() != 0) {
            if (this.o == videoSei.LIZJ() && !KtvSettingHelper.LJIJ()) {
                return;
            }
        } else {
            ALogger.i("KtvRoomFeedContainer", "The guest singing is over, and there is no one singing on the seat. It needs to be reset to the idle state.");
        }
        this.o = videoSei.LIZJ();
        this.f6711m.getClass();
        this.f6711m.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateVideoController:");
        sb.append(this.o);
        ALogger.e("ttlive_link_ktv", StringBuilderCache.release(sb));
        if (this.o) {
            KtvRoomContainerWidget ktvRoomContainerWidget = this.f6712t;
            ALambdaS846S0100000_15 aLambdaS846S0100000_15 = new ALambdaS846S0100000_15(this, 407);
            ktvRoomContainerWidget.getClass();
            C0CCT c0cct = ktvRoomContainerWidget.l;
            if (c0cct != null) {
                c0cct.LJZI(aLambdaS846S0100000_15);
            }
            C0CCT c0cct2 = this.f6712t.l;
            if (c0cct2 != null) {
                c0cct2.LJZ(true);
                return;
            }
            return;
        }
        C0CCT c0cct3 = this.f6712t.l;
        if (c0cct3 == null) {
            return;
        }
        c0cct3.LJZ(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void onSeiUpdated(SeiAppData seiAppData) {
        final View view;
        int iLJIIIIZZ = seiAppData.LJIIIIZZ();
        Integer num = this.r;
        if (num == null || iLJIIIIZZ != num.intValue()) {
            Integer numValueOf = Integer.valueOf(seiAppData.LJIIIIZZ());
            this.r = numValueOf;
            if (numValueOf != null && numValueOf.intValue() == 9 && (!C666900Pz3.LIZ(this.b))) {
                ViewParent parent = getParent();
                final Function0 function0 = null;
                Object[] objArr = 0;
                if ((parent instanceof View) && (view = (View) parent) != null) {
                    final Object[] objArr2 = objArr == true ? 1 : 0;
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.05WT
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int iLJIL = C1621630sBy.LJIL();
                            int height = view.getHeight();
                            int width = view.getWidth();
                            float f = iLJIL;
                            int i = (int) (0.5625f * f);
                            LayoutParamExtensionsKt.LJIILL(this, i);
                            LayoutParamExtensionsKt.LJIIJ(this, iLJIL);
                            Function0<Unit> function02 = function0;
                            if (function02 != null) {
                                function02.invoke();
                            }
                            float f2 = height / f;
                            this.setPivotX(0.0f);
                            this.setPivotY(0.0f);
                            this.setScaleX(f2);
                            this.setScaleY(f2);
                            float f3 = (width - (i * f2)) / 2;
                            if (this.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                                ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                marginLayoutParams.leftMargin = (int) f3;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
                                this.requestLayout();
                            }
                            Function2<Float, Float, Unit> function2 = objArr2;
                            if (function2 != null) {
                                function2.invoke(Float.valueOf(f2), Float.valueOf(f2));
                            }
                        }
                    });
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void updateRoom(IRoom room) throws NumberFormatException {
        IVoiceLiveTheme voiceLiveTheme;
        String str;
        IVoiceLiveTheme voiceLiveTheme2;
        Map<String, Long> linkMap;
        List<Long> playModes;
        long id;
        ILinkerDetail linkerDetail;
        IImageModel thumbnailBackground;
        IImageModel thumbnailBackground2;
        List<String> urls;
        IImageModel thumbnailBackground3;
        List<String> urls2;
        IImageModel imageColdBg;
        IImageModel imageColdBg2;
        List<String> urls3;
        IImageModel imageColdBg3;
        List<String> urls4;
        IImageModel effectAvatarTalk;
        IImageModel effectAvatarTalk2;
        List<String> urls5;
        IImageModel effectAvatarTalk3;
        List<String> urls6;
        IImageModel animatedBackground;
        IImageModel animatedBackground2;
        List<String> urls7;
        IImageModel animatedBackground3;
        List<String> urls8;
        IImageModel singleStaticBackground;
        IImageModel singleStaticBackground2;
        List<String> urls9;
        IImageModel singleStaticBackground3;
        List<String> urls10;
        Intrinsics.checkNotNullParameter(room, "room");
        this.j = room;
        KTVRoomFeedModel kTVRoomFeedModel = new KTVRoomFeedModel();
        kTVRoomFeedModel.room = room;
        IRoom iRoom = this.j;
        if (iRoom != null && (voiceLiveTheme2 = iRoom.getVoiceLiveTheme()) != null) {
            IRoom iRoom2 = this.j;
            if (iRoom2 != null) {
                linkMap = iRoom2.getLinkMap();
            } else {
                linkMap = null;
            }
            kTVRoomFeedModel.LIZ = linkMap;
            if (voiceLiveTheme2.getSingleStaticBackground() != null && (singleStaticBackground = voiceLiveTheme2.getSingleStaticBackground()) != null && singleStaticBackground.getUrls() != null && (singleStaticBackground2 = voiceLiveTheme2.getSingleStaticBackground()) != null && (urls9 = singleStaticBackground2.getUrls()) != null && !urls9.isEmpty() && (singleStaticBackground3 = voiceLiveTheme2.getSingleStaticBackground()) != null && (urls10 = singleStaticBackground3.getUrls()) != null) {
                urls10.get(0);
            }
            if (voiceLiveTheme2.getAnimatedBackground() != null && (animatedBackground = voiceLiveTheme2.getAnimatedBackground()) != null && animatedBackground.getUrls() != null && (animatedBackground2 = voiceLiveTheme2.getAnimatedBackground()) != null && (urls7 = animatedBackground2.getUrls()) != null && !urls7.isEmpty() && (animatedBackground3 = voiceLiveTheme2.getAnimatedBackground()) != null && (urls8 = animatedBackground3.getUrls()) != null) {
                urls8.get(0);
            }
            if (voiceLiveTheme2.getEffectAvatarTalk() != null && (effectAvatarTalk = voiceLiveTheme2.getEffectAvatarTalk()) != null && effectAvatarTalk.getUrls() != null && (effectAvatarTalk2 = voiceLiveTheme2.getEffectAvatarTalk()) != null && (urls5 = effectAvatarTalk2.getUrls()) != null && !urls5.isEmpty() && (effectAvatarTalk3 = voiceLiveTheme2.getEffectAvatarTalk()) != null && (urls6 = effectAvatarTalk3.getUrls()) != null) {
                urls6.get(0);
            }
            voiceLiveTheme2.getBgType();
            voiceLiveTheme2.getEmptyEndColor();
            voiceLiveTheme2.getEmptyStartColor();
            voiceLiveTheme2.getId();
            if (voiceLiveTheme2.getImageColdBg() != null && (imageColdBg = voiceLiveTheme2.getImageColdBg()) != null && imageColdBg.getUrls() != null && (imageColdBg2 = voiceLiveTheme2.getImageColdBg()) != null && (urls3 = imageColdBg2.getUrls()) != null && !urls3.isEmpty() && (imageColdBg3 = voiceLiveTheme2.getImageColdBg()) != null && (urls4 = imageColdBg3.getUrls()) != null) {
                urls4.get(0);
            }
            if (voiceLiveTheme2.getThumbnailBackground() != null && (thumbnailBackground = voiceLiveTheme2.getThumbnailBackground()) != null && thumbnailBackground.getUrls() != null && (thumbnailBackground2 = voiceLiveTheme2.getThumbnailBackground()) != null && (urls = thumbnailBackground2.getUrls()) != null && !urls.isEmpty() && (thumbnailBackground3 = voiceLiveTheme2.getThumbnailBackground()) != null && (urls2 = thumbnailBackground3.getUrls()) != null) {
                urls2.get(0);
            }
            voiceLiveTheme2.getPublicScreenColorValue();
            voiceLiveTheme2.getImageType();
            voiceLiveTheme2.getImageUri();
            voiceLiveTheme2.getTimeLimit();
            voiceLiveTheme2.getStatusColorValue();
            IRoom iRoom3 = this.j;
            if (iRoom3 != null && (linkerDetail = iRoom3.getLinkerDetail()) != null) {
                playModes = linkerDetail.getPlayModes();
            } else {
                playModes = null;
            }
            kTVRoomFeedModel.LIZIZ = playModes;
            IRoom iRoom4 = this.j;
            if (iRoom4 != null) {
                id = iRoom4.getId();
            } else {
                id = 0;
            }
            kTVRoomFeedModel.LIZJ = id;
        }
        Map<String, String> anchorABMap = room.getAnchorABMap();
        if (anchorABMap != null && (str = anchorABMap.get("ktv_midi_sense_enhance")) != null) {
            Integer.parseInt(str);
        }
        kTVRoomFeedModel.ownerUserIdString = room.getOwnerUserIdString();
        kTVRoomFeedModel.LIZJ = room.getRoomId();
        this.f6711m.getClass();
        if (this.v == null) {
            this.v = new C654330Pem(kTVRoomFeedModel, this);
        }
        C654330Pem c654330Pem = this.v;
        if (c654330Pem != null) {
            this.f6712t.Hh(c654330Pem);
        }
        LIZLLL();
        this.f6712t.Dh(new C312290C5w(9, 0, null, false, false, null, 60), true);
        getKtvContext().Ml1(false);
        IRoom iRoom5 = this.j;
        if (iRoom5 != null && (voiceLiveTheme = iRoom5.getVoiceLiveTheme()) != null) {
            KtvRoomContainerWidget ktvRoomContainerWidget = this.f6712t;
            ktvRoomContainerWidget.getClass();
            C0CCT c0cct = ktvRoomContainerWidget.l;
            if (c0cct != null) {
                c0cct.LJLZ(voiceLiveTheme);
            }
        }
        for (Map.Entry<String, Object> entry : this.p.entrySet()) {
            String syncKey = entry.getKey();
            Object value = entry.getValue();
            KtvRoomContainerWidget ktvRoomContainerWidget2 = this.f6712t;
            ktvRoomContainerWidget2.getClass();
            Intrinsics.checkNotNullParameter(syncKey, "syncKey");
            C0CCT c0cct2 = ktvRoomContainerWidget2.l;
            if (c0cct2 != null) {
                c0cct2.LLFII(syncKey, value);
            }
        }
        this.p.clear();
        KtvRoomSeatDataDispatcher ktvRoomSeatDataDispatcher = this.f6712t.H;
        if (ktvRoomSeatDataDispatcher != null) {
            ktvRoomSeatDataDispatcher.LIZLLL = true;
            ktvRoomSeatDataDispatcher.LIZ = this.j;
            ktvRoomSeatDataDispatcher.LIZJ = this.c;
            ktvRoomSeatDataDispatcher.LIZIZ = null;
            ktvRoomSeatDataDispatcher.LJFF();
            ktvRoomSeatDataDispatcher.LJ();
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLLLLLJ(int i, int i2) {
        IKtvRoomFeedView.DefaultImpls.onScreenSizeChange(this, i, i2);
    }

    public final long LIZ(boolean z, long j) {
        if (z) {
            return -1L;
        }
        if (j != 0 && j <= System.currentTimeMillis()) {
            return j;
        }
        return System.currentTimeMillis();
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLF(Object obj, String syncKey) {
        Intrinsics.checkNotNullParameter(syncKey, "syncKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWrdsDataUpdate,KtvRoomFeedView, syncKey: ");
        sb.append(syncKey);
        ALogger.i("KtvRoomFeedContainer", StringBuilderCache.release(sb));
        if (this.v == null && obj != null) {
            this.p.put(syncKey, obj);
            return;
        }
        KtvRoomContainerWidget ktvRoomContainerWidget = this.f6712t;
        ktvRoomContainerWidget.getClass();
        C0CCT c0cct = ktvRoomContainerWidget.l;
        if (c0cct != null) {
            c0cct.LLFII(syncKey, obj);
        }
        this.p.clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvRoomFeedContainer(Context context, boolean z, int i) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = z;
        this.b = i;
        this.l = new CompositeDisposable();
        this.f6711m = new C0PZW();
        this.n = new LifecycleRegistry(this);
        this.p = new ConcurrentHashMap<>();
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS531S0200000_6(context, this, 47));
        KtvRoomContainerWidget ktvRoomContainerWidget = new KtvRoomContainerWidget(null, getWidgetManager(), null, null, null, null, null, null);
        ktvRoomContainerWidget.setRecyclable();
        this.f6712t = ktvRoomContainerWidget;
        KtvSeiProcessor value = getKtvContext().Cl1().getValue();
        value.getClass();
        this.u = value;
        View.inflate(context, R.layout.__res_0x7f0d4274, this);
        setImportantForAccessibility(4);
        getKtvContext().i.LIZ = this;
        setClipChildren(false);
        setClipToPadding(false);
        this.n.markState(Lifecycle.State.CREATED);
        getKtvContext().h.LIZ(this);
        if (((Boolean) KtvSettingHelper.LJIL.getValue()).booleanValue()) {
            C650960PYl.LIZIZ(this, "KtvRoomFeedContainer init");
            C650960PYl.LIZJ(this);
        }
    }

    @Override // X.InterfaceC654470Pf0
    public final void gb(String name, boolean z, long j) {
        Intrinsics.checkNotNullParameter(name, "name");
        IMultiScenePreviewStatistics iMultiScenePreviewStatistics = this.e;
        if (iMultiScenePreviewStatistics == null) {
            return;
        }
        switch (name.hashCode()) {
            case -1753661428:
                if (!name.equals("guest_seat")) {
                    return;
                }
                iMultiScenePreviewStatistics.recordSubElementShow("guest_seat_load", LIZ(z, j));
                return;
            case -1332194002:
                if (!name.equals("background")) {
                    return;
                }
                iMultiScenePreviewStatistics.recordSubElementShow("background_Load", LIZ(z, j));
                return;
            case -1059173961:
                if (!name.equals("empty_seat")) {
                    return;
                }
                iMultiScenePreviewStatistics.recordSubElementShow("empty_seat_load", LIZ(z, j));
                return;
            case -629268598:
                if (!name.equals("main_widget")) {
                    return;
                }
                break;
            case -410956671:
                if (!name.equals("container")) {
                    return;
                }
                break;
            case 3497:
                if (!name.equals("mv")) {
                    return;
                }
                iMultiScenePreviewStatistics.recordSubElementShow("mv_load", LIZ(z, j));
                iMultiScenePreviewStatistics.recordSubElementShow("background_Load", LIZ(z, j));
                return;
            case 3351329:
                if (!name.equals("midi")) {
                    return;
                }
                iMultiScenePreviewStatistics.recordSubElementShow("midi_load", LIZ(z, j));
                return;
            case 103457887:
                if (!name.equals("lyric")) {
                    return;
                }
                iMultiScenePreviewStatistics.recordSubElementShow("lyric_load", LIZ(z, j));
                return;
            default:
                return;
        }
        iMultiScenePreviewStatistics.recordSubElementShow("container_load", LIZ(z, j));
    }
}
