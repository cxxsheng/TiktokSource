package X;

import android.content.Context;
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
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.ui.BackgroundLoadCallback;
import com.bytedance.android.live.ui.LiveThemeController;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.sei.KtvSeiProcessor;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.previewsongs.KtvPreviewSongsWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusMainViewWidget;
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
import com.ss.ugc.live.sdk.message.data.IMessage;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0Pel, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654320Pel extends FrameLayout implements IKtvRoomFeedView, InterfaceC1429805bx, C0PVX, InterfaceC654470Pf0, InterfaceC649980PUr, InterfaceC654370Peq {
    public final int a;
    public MessageHub b;
    public IMultiScenePreviewStatistics c;
    public boolean d;
    public boolean e;
    public boolean f;
    public IRoom g;
    public List<? extends LinkPlayerInfo> h;
    public final CompositeDisposable i;
    public final LifecycleRegistry j;
    public final Lazy k;
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f1966m;
    public final RealTimeChorusMainViewWidget n;
    public final Lazy o;
    public final KtvSeiProcessor p;
    public C654330Pem q;
    public final HSImageView r;
    public final FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public C0Q72 f1967t;

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void A0(String str, String str2) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public final void LJIIIIZZ() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public final void LJIIJ(List<? extends ILinkPlayerInfoBridge> list) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public final void LJIIJJI() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final Observable<InterfaceC908870ZeM> LJJIJIL() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJIJLIJ(String str) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJJ() {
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
    public Object getCurrentSeiParseResultData() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public String getCurrentSingUserIdString() {
        return "";
    }

    public String getFeedViewName() {
        return "RealTimeChorusFeedView";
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

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public Object getKtvSeiModelObject() {
        return null;
    }

    public ViewGroup getKtvVideoContainer() {
        return null;
    }

    @Override // X.InterfaceC649980PUr
    public final void gp0() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public final void onKtvVideoStateChange(VideoStateSeiData videoSei) {
        Intrinsics.checkNotNullParameter(videoSei, "videoSei");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setLivePlayerClient(ILivePlayerClient iLivePlayerClient) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setLivePlayerContainerAbility(InterfaceC669630Q8g interfaceC669630Q8g) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setLivePlayerView(IRenderView iRenderView) {
    }

    @Override // X.InterfaceC654370Peq
    public List<LinkPlayerInfo> getFeedGuestList() {
        return this.h;
    }

    @Override // X.InterfaceC654370Peq
    public IRoom getFeedRoom() {
        return this.g;
    }

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        return this.j;
    }

    private final KtvContext getKtvContext() {
        return this.n.f6791X;
    }

    public FeedViewRoomInfoStore getFeedViewRoomInfoStore() {
        return IKtvRoomFeedView.DefaultImpls.getFeedViewRoomInfoStore(this);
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
        return (RecyclableWidgetManager) this.k.getValue();
    }

    public final C654390Pes getBackgroundViewStatistics() {
        return (C654390Pes) this.o.getValue();
    }

    @Override // X.InterfaceC654370Peq
    public Context getFeedContext() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public List<LinkPlayerInfo> getOnlineList() {
        List list = this.h;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ALogger.i("RealTimeChorusFeedContainer", "feed view onDetachedFromWindow");
        super.onDetachedFromWindow();
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LIZIZ() {
        this.e = true;
        this.n.gp0();
        if (KtvSettingHelper.LJIJ()) {
            C650960PYl.LJ(this);
            C650960PYl.LIZ(this, "RealTimeChorusFeedContainer onViewHolderSelected");
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJIIIZ() {
        KtvPreviewSongsWidget ktvPreviewSongsWidget;
        if (KtvSettingHelper.LJIJ() && !this.f) {
            C650960PYl.LIZIZ(this, "RealTimeChorusFeedContainer onViewHolderPause");
            C650960PYl.LIZJ(this);
        }
        RealTimeChorusMainViewWidget realTimeChorusMainViewWidget = this.n;
        if (realTimeChorusMainViewWidget != null && (ktvPreviewSongsWidget = realTimeChorusMainViewWidget.B) != null) {
            ktvPreviewSongsWidget.a.f = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ALogger.i("RealTimeChorusFeedContainer", "feed view onAttachedToWindow");
        super.onAttachedToWindow();
        this.j.setCurrentState(Lifecycle.State.STARTED);
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void onViewHolderUnSelected() {
        this.e = false;
        this.n.Q70();
        if (KtvSettingHelper.LJIJ()) {
            C650960PYl.LJFF(this);
            C650960PYl.LIZIZ(this, "RealTimeChorusFeedContainer onViewHolderUnSelected");
        }
    }

    public final void LJ() {
        InterfaceC654430Pew interfaceC654430Pew;
        if (this.s != null) {
            getKtvContext().i.LIZIZ(this.n);
            RecyclableWidgetManager widgetManager = getWidgetManager();
            if (widgetManager != null) {
                widgetManager.load((ViewGroup) this.s, (Widget) this.n, false);
            }
            RealTimeChorusMainViewWidget realTimeChorusMainViewWidget = this.n;
            KeyEvent.Callback callback = null;
            if (realTimeChorusMainViewWidget != null) {
                callback = realTimeChorusMainViewWidget.contentView;
            }
            if ((callback instanceof InterfaceC654430Pew) && (interfaceC654430Pew = (InterfaceC654430Pew) callback) != null) {
                getKtvContext().i.LIZIZ(interfaceC654430Pew);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJIJI() throws JSONException {
        KtvPreviewSongsWidget ktvPreviewSongsWidget;
        RealTimeChorusMainViewWidget realTimeChorusMainViewWidget = this.n;
        if (realTimeChorusMainViewWidget != null) {
            realTimeChorusMainViewWidget.Jh("onViewHolderResume");
        }
        RealTimeChorusMainViewWidget realTimeChorusMainViewWidget2 = this.n;
        if (realTimeChorusMainViewWidget2 != null && (ktvPreviewSongsWidget = realTimeChorusMainViewWidget2.B) != null) {
            ktvPreviewSongsWidget.a.f = true;
        }
        if (KtvSettingHelper.LJIJ() && this.e) {
            C650960PYl.LIZ(this, "RealTimeChorusFeedContainer onViewHolderResume");
            C650960PYl.LIZLLL(this);
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public HashMap<String, Object> getKtvEnterRoomExtraParam() {
        this.f = true;
        HashMap<String, Object> map = new HashMap<>();
        map.put("ktvContext", getKtvContext());
        map.put("ktv_chorus_scene_widget", this.n);
        Integer num = this.l;
        if (num != null) {
            map.put("ktv_chorus_feed_subScene", Integer.valueOf(num.intValue()));
        }
        return map;
    }

    public final void LIZ() {
        getKtvContext().i.LIZIZ(getBackgroundViewStatistics());
        IVoiceLiveTheme voiceLiveTheme = null;
        this.f1967t = new C0Q72(this.r, null, new BackgroundLoadCallback() { // from class: X.0Peo
            @Override // com.bytedance.android.live.ui.BackgroundLoadCallback
            public final void onStart(IVoiceLiveTheme iVoiceLiveTheme, IImageModel iImageModel) {
                BackgroundLoadCallback.DefaultImpls.onStart(this, iVoiceLiveTheme, iImageModel);
            }

            @Override // com.bytedance.android.live.ui.BackgroundLoadCallback
            public final void onComplete(boolean z, IVoiceLiveTheme theme, IImageModel iImageModel) {
                Function2<? super Boolean, ? super Long, Unit> function2;
                Intrinsics.checkNotNullParameter(theme, "theme");
                if (z && (function2 = this.LIZ.getBackgroundViewStatistics().a) != null) {
                    function2.invoke(Boolean.FALSE, Long.valueOf(System.currentTimeMillis()));
                }
            }
        });
        C662690PsG c662690PsG = new C662690PsG();
        C0Q72 c0q72 = this.f1967t;
        Intrinsics.checkNotNull(c0q72);
        c662690PsG.setBackground(c0q72);
        LiveThemeController liveThemeControllerCreate = c662690PsG.create();
        if (liveThemeControllerCreate != null) {
            IRoom iRoom = this.g;
            if (iRoom != null) {
                voiceLiveTheme = iRoom.getVoiceLiveTheme();
            }
            liveThemeControllerCreate.load(voiceLiveTheme);
        }
        IRoom iRoom2 = this.g;
        if (iRoom2 != null && iRoom2.getVoiceLiveTheme() != null) {
            this.n.getClass();
        }
    }

    @Override // X.InterfaceC649980PUr
    public final void sU0() {
        LJ();
        if (KtvSettingHelper.LJIJ()) {
            this.f = false;
            this.n.gp0();
        }
        RealTimeChorusMainViewWidget realTimeChorusMainViewWidget = this.n;
        getWidgetManager();
        realTimeChorusMainViewWidget.getClass();
        C654330Pem c654330Pem = this.q;
        if (c654330Pem != null) {
            C0PV6 musicEntity = this.n.H0.getMusicEntity();
            MusicPanel musicPanelLIZ = musicEntity.LIZ();
            ArrayList arrayList = new ArrayList();
            if (musicPanelLIZ != null) {
                arrayList.add(musicPanelLIZ);
            }
            c654330Pem.LJFF.getClass();
            c654330Pem.LJFF.LIZ = musicEntity.LIZ();
            c654330Pem.LJFF.LIZIZ = musicEntity.LIZIZ();
            InterfaceC650460PWn linkEntity = this.n.H0.getLinkEntity();
            C654360Pep c654360Pep = c654330Pem.LJI;
            c654360Pep.LIZ.LIZJ.setFeedGuestList(linkEntity.getOnlineUserList());
            this.n.Vh(c654330Pem);
        }
        getKtvContext().i.LIZ = this;
        CollectionsKt__CollectionsKt.arrayListOf("mv");
        RealTimeChorusMainViewWidget realTimeChorusMainViewWidget2 = this.n;
        if (realTimeChorusMainViewWidget2 != null) {
            realTimeChorusMainViewWidget2.Wh(this.b, "RealTimeChorusFeedContainer onBizLeaveRoom");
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
            C0AZG.LIZ("RealTimeChorusFeedContainer", "is enter room so return");
            return;
        }
        if (this.d) {
            return;
        }
        this.d = true;
        this.j.setCurrentState(Lifecycle.State.DESTROYED);
        this.n.O10();
        this.p.LJ();
        this.i.dispose();
        getKtvContext().i.LIZ = null;
        Disposable disposable = getKtvContext().b;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.b = null;
        if (KtvSettingHelper.LJIILIIL().booleanValue()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJLI(JSONObject jSONObject) {
        IKtvRoomFeedView.DefaultImpls.updateRadioTextSei(this, jSONObject);
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLIIJLIL(IMultiScenePreviewStatistics iMultiScenePreviewStatistics) {
        this.c = iMultiScenePreviewStatistics;
    }

    @Override // X.InterfaceC654370Peq
    public void setFeedGuestList(List<? extends LinkPlayerInfo> list) {
        this.h = list;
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

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public void setDataMergeCenter(Object dataMergeCenter) {
        Intrinsics.checkNotNullParameter(dataMergeCenter, "dataMergeCenter");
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
        this.p.LIZLLL(this, str);
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void L0(MessageHub hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        this.b = hub;
        RealTimeChorusMainViewWidget realTimeChorusMainViewWidget = this.n;
        if (realTimeChorusMainViewWidget != null) {
            realTimeChorusMainViewWidget.Wh(hub, "RealTimeChorusFeedContainer updateMessageHub");
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.f.RealTimeChorusFeedContainer", "com_bytedance_android_livesdk_ktvimpl_feed_RealTimeChorusFeedContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.f.RealTimeChorusFeedContainer", "com_bytedance_android_livesdk_ktvimpl_feed_RealTimeChorusFeedContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void onSeiUpdated(SeiAppData seiAppData) {
        Integer num;
        final View view;
        int iLJIIIIZZ = seiAppData.LJIIIIZZ();
        Integer num2 = this.l;
        if (num2 != null && iLJIIIIZZ == num2.intValue()) {
            int iLJIIL = seiAppData.LJIIL();
            Integer num3 = this.f1966m;
            if (num3 != null && iLJIIL == num3.intValue()) {
                return;
            }
        }
        this.l = Integer.valueOf(seiAppData.LJIIIIZZ());
        this.f1966m = Integer.valueOf(seiAppData.LJIIL());
        Integer num4 = this.l;
        if (num4 != null && num4.intValue() == 9 && (num = this.f1966m) != null && num.intValue() == 61 && (!C666900Pz3.LIZ(this.a))) {
            ViewParent parent = getParent();
            final Function0 function0 = null;
            Object[] objArr = 0;
            if ((parent instanceof View) && (view = (View) parent) != null) {
                final Object[] objArr2 = objArr == true ? 1 : 0;
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.05WV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        float width;
                        int iLJJI;
                        LayoutParamExtensionsKt.LJIILL(this, C1621630sBy.LJJI());
                        LayoutParamExtensionsKt.LJIIJ(this, (int) (C1621630sBy.LJJI() * 1.7777778f));
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                        if (view.getWidth() > view.getHeight()) {
                            width = view.getWidth();
                            iLJJI = C1621630sBy.LJIL();
                        } else {
                            width = view.getWidth();
                            iLJJI = C1621630sBy.LJJI();
                        }
                        float f = width / iLJJI;
                        this.setPivotX(0.0f);
                        this.setPivotY(0.0f);
                        this.setScaleX(f);
                        this.setScaleY(f);
                        if (view.getWidth() > view.getHeight()) {
                            this.setPivotX(view.getWidth() / 2.0f);
                        }
                        Function2<Float, Float, Unit> function2 = objArr2;
                        if (function2 != null) {
                            function2.invoke(Float.valueOf(f), Float.valueOf(f));
                        }
                    }
                });
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void updateRoom(IRoom room) throws NumberFormatException {
        String str;
        IVoiceLiveTheme voiceLiveTheme;
        Map<String, Long> linkMap;
        long id;
        ILinkerDetail linkerDetail;
        List<String> urls;
        List<String> urls2;
        List<String> urls3;
        List<String> urls4;
        List<String> urls5;
        Intrinsics.checkNotNullParameter(room, "room");
        this.g = room;
        KTVRoomFeedModel kTVRoomFeedModel = new KTVRoomFeedModel();
        kTVRoomFeedModel.room = room;
        IRoom iRoom = this.g;
        if (iRoom != null && (voiceLiveTheme = iRoom.getVoiceLiveTheme()) != null) {
            IRoom iRoom2 = this.g;
            List<Long> playModes = null;
            if (iRoom2 != null) {
                linkMap = iRoom2.getLinkMap();
            } else {
                linkMap = null;
            }
            kTVRoomFeedModel.LIZ = linkMap;
            IImageModel singleStaticBackground = voiceLiveTheme.getSingleStaticBackground();
            if (singleStaticBackground != null && (urls5 = singleStaticBackground.getUrls()) != null && urls5.size() > 0) {
                urls5.get(0);
            }
            IImageModel animatedBackground = voiceLiveTheme.getAnimatedBackground();
            if (animatedBackground != null && (urls4 = animatedBackground.getUrls()) != null && urls4.size() > 0) {
                urls4.get(0);
            }
            IImageModel effectAvatarTalk = voiceLiveTheme.getEffectAvatarTalk();
            if (effectAvatarTalk != null && (urls3 = effectAvatarTalk.getUrls()) != null && urls3.size() > 0) {
                urls3.get(0);
            }
            if (!voiceLiveTheme.isRealTimeChorusTheme()) {
                voiceLiveTheme.getBgType();
            }
            voiceLiveTheme.getEmptyEndColor();
            voiceLiveTheme.getEmptyStartColor();
            voiceLiveTheme.getId();
            IImageModel imageColdBg = voiceLiveTheme.getImageColdBg();
            if (imageColdBg != null && (urls2 = imageColdBg.getUrls()) != null && urls2.size() > 0) {
                urls2.get(0);
            }
            IImageModel thumbnailBackground = voiceLiveTheme.getThumbnailBackground();
            if (thumbnailBackground != null && (urls = thumbnailBackground.getUrls()) != null && urls.size() > 0) {
                urls.get(0);
            }
            voiceLiveTheme.getPublicScreenColorValue();
            voiceLiveTheme.getImageType();
            voiceLiveTheme.getImageUri();
            voiceLiveTheme.getTimeLimit();
            voiceLiveTheme.getStatusColorValue();
            IRoom iRoom3 = this.g;
            if (iRoom3 != null && (linkerDetail = iRoom3.getLinkerDetail()) != null) {
                playModes = linkerDetail.getPlayModes();
            }
            kTVRoomFeedModel.LIZIZ = playModes;
            IRoom iRoom4 = this.g;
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
        if (KtvSettingHelper.LJIJ()) {
            LIZ();
        }
        if (this.q == null) {
            this.q = new C654330Pem(kTVRoomFeedModel, this);
        }
        C654330Pem c654330Pem = this.q;
        if (c654330Pem != null) {
            this.n.Vh(c654330Pem);
        }
        LJ();
        RealTimeChorusMainViewWidget realTimeChorusMainViewWidget = this.n;
        if (realTimeChorusMainViewWidget != null) {
            realTimeChorusMainViewWidget.Wh(this.b, "RealTimeChorusFeedContainer bind");
        }
        this.n.Ih(new C312290C5w(9, 61, null, false, false, null, 60), true);
        getKtvContext().Ml1(false);
        if (!KtvSettingHelper.LJIJ()) {
            LIZ();
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLLLLLJ(int i, int i2) {
        IKtvRoomFeedView.DefaultImpls.onScreenSizeChange(this, i, i2);
    }

    public final long LIZLLL(boolean z, long j) {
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
        sb.append("onWrdsDataUpdate,RealTimeChorusFeedView, syncKey: ");
        sb.append(syncKey);
        ALogger.i("RealTimeChorusFeedContainer", StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C654320Pel(Context context, int i) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i;
        this.i = new CompositeDisposable();
        this.j = new LifecycleRegistry(this);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS531S0200000_6(context, this, 48));
        getWidgetManager();
        RealTimeChorusMainViewWidget realTimeChorusMainViewWidget = new RealTimeChorusMainViewWidget(null, null, null, null);
        realTimeChorusMainViewWidget.setRecyclable();
        this.n = realTimeChorusMainViewWidget;
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(171));
        this.p = getKtvContext().Cl1().getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RealTimeChorusFeedContainer showFrom == ");
        sb.append(i);
        ALogger.i("RealTimeChorusFeedContainer", StringBuilderCache.release(sb));
        View.inflate(context, R.layout.__res_0x7f0d42d1, this);
        this.r = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vhl);
        this.s = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vhk);
        setImportantForAccessibility(4);
        getKtvContext().i.LIZ = this;
        setClipChildren(false);
        setClipToPadding(false);
        this.j.setCurrentState(Lifecycle.State.CREATED);
        getKtvContext().h.LIZ(this);
        if (((Boolean) KtvSettingHelper.LJIL.getValue()).booleanValue()) {
            C650960PYl.LIZIZ(this, "RealTimeChorusFeedContainer init");
            C650960PYl.LIZJ(this);
        }
    }

    @Override // X.InterfaceC654470Pf0
    public final void gb(String name, boolean z, long j) {
        Intrinsics.checkNotNullParameter(name, "name");
        IMultiScenePreviewStatistics iMultiScenePreviewStatistics = this.c;
        if (iMultiScenePreviewStatistics == null) {
            return;
        }
        switch (name.hashCode()) {
            case -1753661428:
                if (!name.equals("guest_seat")) {
                    return;
                }
                iMultiScenePreviewStatistics.recordSubElementShow("guest_seat_load", LIZLLL(z, j));
                return;
            case -1332194002:
                if (!name.equals("background")) {
                    return;
                }
                iMultiScenePreviewStatistics.recordSubElementShow("background_Load", LIZLLL(z, j));
                return;
            case -1059173961:
                if (!name.equals("empty_seat")) {
                    return;
                }
                iMultiScenePreviewStatistics.recordSubElementShow("empty_seat_load", LIZLLL(z, j));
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
                iMultiScenePreviewStatistics.recordSubElementShow("mv_load", LIZLLL(z, j));
                return;
            case 3351329:
                if (!name.equals("midi")) {
                    return;
                }
                iMultiScenePreviewStatistics.recordSubElementShow("midi_load", LIZLLL(z, j));
                return;
            case 103457887:
                if (!name.equals("lyric")) {
                    return;
                }
                iMultiScenePreviewStatistics.recordSubElementShow("lyric_load", LIZLLL(z, j));
                return;
            default:
                return;
        }
        iMultiScenePreviewStatistics.recordSubElementShow("container_load", LIZLLL(z, j));
    }
}
