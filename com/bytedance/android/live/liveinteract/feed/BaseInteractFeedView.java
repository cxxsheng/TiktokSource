package com.bytedance.android.live.liveinteract.feed;

import X.C0PZC;
import X.C0XNL;
import X.C12M5;
import X.InterfaceC669630Q8g;
import X.InterfaceC904270ZSs;
import X.InterfaceC908010Zcy;
import X.InterfaceC908770ZeC;
import X.InterfaceC908870ZeM;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.feed.data.FeedViewRoomInfoStore;
import com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.InteractFeedActionCaller;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.livesdkapi.util.IInteractPlayView;
import com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class BaseInteractFeedView extends FrameLayout implements IInteractFeedView {
    public int a;
    public boolean b;
    public IRoom c;
    public final CompositeDisposable d;
    public InterfaceC669630Q8g e;
    public FeedViewRoomInfoStore f;

    public void A0(String str, String str2) {
    }

    public abstract void LIZ();

    public void LIZIZ() {
    }

    public abstract void LIZJ(C12M5<NewPlayerInfoListData> c12m5);

    public abstract void LIZLLL();

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJIIIZ() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJIILJJIL(String str) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJIJI() {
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
    public final void LLIIJLIL(IMultiScenePreviewStatistics iMultiScenePreviewStatistics) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLLLIIL(Room room) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLLLLLL(int i, int i2) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public HashMap<String, Object> getChatRoomEnterRoomExtraParam() {
        return null;
    }

    public abstract /* synthetic */ String getFeedViewName();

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

    public IKtvComponentFeedView getKtvComponentFeedView() {
        return null;
    }

    public abstract String getTagName();

    public void onSeiUpdated(SeiAppData seiAppData) {
    }

    public void onViewHolderUnSelected() {
    }

    public abstract /* synthetic */ void setLivePlayerClient(ILivePlayerClient iLivePlayerClient);

    public abstract /* synthetic */ void setLivePlayerView(IRenderView iRenderView);

    public final InterfaceC669630Q8g getMPlayerContainerAbility() {
        return this.e;
    }

    public final IRoom getMRoom$liveinteract_impl_release() {
        return this.c;
    }

    public final int getShowFrom() {
        return this.a;
    }

    public List<ILinkPlayerInfoBridge> getOnlineList() {
        return new ArrayList();
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public View getViewCompat() {
        return IInteractFeedView.DefaultImpls.LIZ(this);
    }

    public FeedViewRoomInfoStore getFeedViewRoomInfoStore() {
        FeedViewRoomInfoStore feedViewRoomInfoStore;
        if (this.f == null) {
            IMiddlewareBaseInteractService iMiddlewareBaseInteractService = (IMiddlewareBaseInteractService) ServiceManager.getService(IInteractService.class);
            if (iMiddlewareBaseInteractService != null) {
                feedViewRoomInfoStore = iMiddlewareBaseInteractService.getFeedViewRoomInfoStore();
            } else {
                feedViewRoomInfoStore = null;
            }
            this.f = feedViewRoomInfoStore;
        }
        return this.f;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJJ() {
        if (this.b) {
            return;
        }
        this.b = true;
        IRoom iRoom = this.c;
        if (iRoom != null) {
            LinkAnchorApi linkAnchorApi = (LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class);
            long id = iRoom.getId();
            long j = KtExtFunsKt.parseLong(iRoom.getAnchorId());
            String anchorId = iRoom.getAnchorId();
            Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
            LIZ();
            Disposable disposableSubscribe = linkAnchorApi.getLinkListV2(id, j, anchorId, true, iRoom.isOfficialChannelRoom()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 122), 68), new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 123), 68));
            if (disposableSubscribe != null) {
                this.d.add(disposableSubscribe);
            }
        }
    }

    public void LJJJJLI(JSONObject jSONObject) {
        IInteractFeedView.DefaultImpls.updateRadioTextSei(this, jSONObject);
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setLivePlayerContainerAbility(InterfaceC669630Q8g interfaceC669630Q8g) {
        this.e = interfaceC669630Q8g;
    }

    public final void setMPlayerContainerAbility(InterfaceC669630Q8g interfaceC669630Q8g) {
        this.e = interfaceC669630Q8g;
    }

    public final void setMRoom$liveinteract_impl_release(IRoom iRoom) {
        this.c = iRoom;
    }

    public final void setShowFrom(int i) {
        this.a = i;
    }

    public void L0(MessageHub hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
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

    public void LJJJLZIJ(HashMap<String, Boolean> talkStateMap) {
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

    public void updateRoom(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.c = room;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.f.BaseInteractFeedView", "com_bytedance_android_live_liveinteract_feed_BaseInteractFeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLLLLLJ(int i, int i2) {
        IInteractFeedView.DefaultImpls.onScreenSizeChange(this, i, i2);
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLF(Object obj, String syncKey) {
        Intrinsics.checkNotNullParameter(syncKey, "syncKey");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseInteractFeedView(Context context, int i, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i;
        this.d = new CompositeDisposable();
    }
}
