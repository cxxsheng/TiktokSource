package com.bytedance.android.live.revenue.service.link;

import X.C04QN;
import X.C17C4;
import X.C17E6;
import X.C17M1;
import X.C17M4;
import X.C21042117Fw;
import X.C21057617Lv;
import X.InterfaceC654510Pf4;
import X.InterfaceC669630Q8g;
import X.InterfaceC904270ZSs;
import X.InterfaceC908010Zcy;
import X.InterfaceC908770ZeC;
import X.InterfaceC908870ZeM;
import Y.AFunctionS475S0100000_43;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.InteractFeedActionCaller;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.livesdkapi.util.IInteractPlayView;
import com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class IInteractFeedViewImpl implements IInteractFeedView {
    public final C17M1 a;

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
    public final HashMap<String, Object> getChatRoomEnterRoomExtraParam() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void setLivePlayerClient(ILivePlayerClient iLivePlayerClient) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void setLivePlayerContainerAbility(InterfaceC669630Q8g interfaceC669630Q8g) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LIZIZ() {
        C17M1 c17m1 = this.a;
        if (c17m1 != null) {
            c17m1.LIZIZ();
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJIIIZ() {
        C17M1 c17m1 = this.a;
        if (c17m1 != null) {
            c17m1.LJIIIZ();
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJIJI() {
        C17M1 c17m1 = this.a;
        if (c17m1 != null) {
            c17m1.LJIJI();
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJJ() {
        C17M1 c17m1 = this.a;
        if (c17m1 != null) {
            c17m1.LJJJJJ();
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final List<ILinkPlayerInfoBridge> getOnlineList() {
        return new ArrayList();
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void onViewHolderUnSelected() {
        C17M1 c17m1 = this.a;
        if (c17m1 != null) {
            c17m1.onViewHolderUnSelected();
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void reset() {
        C17M1 c17m1 = this.a;
        if (c17m1 != null) {
            c17m1.reset();
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final List<String> getImCacheTags() {
        List<String> imCacheTags;
        C17M1 c17m1 = this.a;
        if (c17m1 == null || (imCacheTags = c17m1.getImCacheTags()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return imCacheTags;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final View getViewCompat() {
        Object obj = this.a;
        if (obj instanceof View) {
            return (View) obj;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final Observable<InterfaceC908870ZeM> LJJIJIL() {
        Observable<C17C4> observableLJJIJIL;
        C17M1 c17m1 = this.a;
        if (c17m1 != null && (observableLJJIJIL = c17m1.LJJIJIL()) != null) {
            return observableLJJIJIL.map(new AFunctionS475S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(81), 43));
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final InterfaceC908770ZeC getIKtvInteractFeedView() {
        final InterfaceC654510Pf4 ktvComponentFeedView;
        C17M1 c17m1 = this.a;
        if (c17m1 != null && (ktvComponentFeedView = c17m1.getKtvComponentFeedView()) != null) {
            return new InterfaceC908770ZeC(ktvComponentFeedView) { // from class: X.0Pf3
                public final InterfaceC654510Pf4 a;

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void A0(String str, String str2) {
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC908770ZeC
                public final void LJIIIIZZ() {
                }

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
                public final void LJJJJJ() {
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
                public final HashMap<String, Object> getChatRoomEnterRoomExtraParam() {
                    return null;
                }

                @Override // X.InterfaceC908770ZeC
                public final String getCurrentSingUserId() {
                    return "";
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final InterfaceC908770ZeC getIKtvInteractFeedView() {
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final InterfaceC904270ZSs getIPkFeedView() {
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final List<String> getImCacheTags() {
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final IKtvComponentFeedView getKtvComponentFeedView() {
                    return null;
                }

                @Override // X.InterfaceC908770ZeC
                public final Object getKtvSeiModelObject() {
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void onSeiUpdated(SeiAppData seiAppData) {
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void onViewHolderUnSelected() {
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void setLivePlayerClient(ILivePlayerClient iLivePlayerClient) {
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void setLivePlayerContainerAbility(InterfaceC669630Q8g interfaceC669630Q8g) {
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final List<ILinkPlayerInfoBridge> getOnlineList() {
                    return new ArrayList();
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final View getViewCompat() {
                    return IInteractFeedView.DefaultImpls.LIZ(this);
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void reset() {
                    this.a.reset();
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void L0(MessageHub hub) {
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
                public final void setInteractPlayView(IInteractPlayView interactPlayView) {
                    Intrinsics.checkNotNullParameter(interactPlayView, "interactPlayView");
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void setLivePlayerView(IRenderView iRenderView) {
                    this.a.setLivePlayerView(iRenderView);
                }

                {
                    Intrinsics.checkNotNullParameter(ktvComponentFeedView, "real");
                    this.a = ktvComponentFeedView;
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void LJJJJLI(JSONObject sei) {
                    Intrinsics.checkNotNullParameter(sei, "sei");
                    IInteractFeedView.DefaultImpls.updateRadioTextSei(this, sei);
                }

                @Override // X.InterfaceC908770ZeC
                public final void m0(String sei) {
                    Intrinsics.checkNotNullParameter(sei, "sei");
                    this.a.LJIILJJIL(sei);
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void updateRoom(IRoom room) {
                    Intrinsics.checkNotNullParameter(room, "room");
                    this.a.updateRoom(room);
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void LLLLLLJ(int i, int i2) {
                    IInteractFeedView.DefaultImpls.onScreenSizeChange(this, i, i2);
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void LLF(Object obj, String syncKey) {
                    Intrinsics.checkNotNullParameter(syncKey, "syncKey");
                }
            };
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final InterfaceC904270ZSs getIPkFeedView() {
        final C04QN iPkFeedView;
        C17M1 c17m1 = this.a;
        if (c17m1 != null && (iPkFeedView = c17m1.getIPkFeedView()) != null) {
            return new InterfaceC904270ZSs(iPkFeedView) { // from class: X.17M2
                public final C04QN LIZ;

                @Override // X.InterfaceC904270ZSs
                public final View LIZ() {
                    this.LIZ.LIZ();
                    return null;
                }

                @Override // X.InterfaceC904270ZSs
                public final String LIZIZ() {
                    return this.LIZ.LIZIZ();
                }

                {
                    Intrinsics.checkNotNullParameter(iPkFeedView, "real");
                    this.LIZ = iPkFeedView;
                }
            };
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final IKtvComponentFeedView getKtvComponentFeedView() {
        final InterfaceC654510Pf4 ktvComponentFeedView;
        C17M1 c17m1 = this.a;
        if (c17m1 != null && (ktvComponentFeedView = c17m1.getKtvComponentFeedView()) != null) {
            return new IKtvComponentFeedView(ktvComponentFeedView) { // from class: X.0Pf2
                public final InterfaceC654510Pf4 a;

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void A0(String str, String str2) {
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void LIZIZ() {
                }

                @Override // com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView, com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
                public final void LJIIIIZZ() {
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void LJIIIZ() {
                }

                @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
                public final void LJIIJ(List<? extends ILinkPlayerInfoBridge> list) {
                }

                @Override // com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView, com.bytedance.android.livesdkapi.feed.IInteractFeedView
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
                public final void LJJJJJ() {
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
                public final HashMap<String, Object> getChatRoomEnterRoomExtraParam() {
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
                public final Object getCurrentSeiParseResultData() {
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final InterfaceC908770ZeC getIKtvInteractFeedView() {
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final InterfaceC904270ZSs getIPkFeedView() {
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final List<String> getImCacheTags() {
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final IKtvComponentFeedView getKtvComponentFeedView() {
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView
                public final boolean getKtvComponentLyricsViewShowStatus() {
                    return true;
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void onSeiUpdated(SeiAppData seiAppData) {
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void onViewHolderUnSelected() {
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void setLivePlayerClient(ILivePlayerClient iLivePlayerClient) {
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void setLivePlayerContainerAbility(InterfaceC669630Q8g interfaceC669630Q8g) {
                }

                @Override // com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView
                public final void updateKtvComponentLyricsViewShowStatus(boolean z) {
                }

                @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
                public final void LJIIJJI() {
                    this.a.LJIIJJI();
                }

                @Override // com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView, com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
                public final String getCurrentSingUserIdString() {
                    return IKtvComponentFeedView.DefaultImpls.getCurrentSingUserIdString(this);
                }

                @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
                public final HashMap<String, Object> getKtvEnterRoomExtraParam() {
                    return this.a.getKtvEnterRoomExtraParam();
                }

                @Override // com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView, com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
                public final Object getKtvSeiModelObject() {
                    return this.a.getKtvSeiModelObject();
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final List<ILinkPlayerInfoBridge> getOnlineList() {
                    return new ArrayList();
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final View getViewCompat() {
                    return IInteractFeedView.DefaultImpls.LIZ(this);
                }

                @Override // com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView, com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void reset() {
                    this.a.reset();
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void LJJJJLI(JSONObject jSONObject) {
                    IKtvComponentFeedView.DefaultImpls.updateRadioTextSei(this, jSONObject);
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void L0(MessageHub hub) {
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
                public final void setDataMergeCenter(Object dataMergeCenter) {
                    Intrinsics.checkNotNullParameter(dataMergeCenter, "dataMergeCenter");
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void setInteractPlayView(IInteractPlayView interactPlayView) {
                    Intrinsics.checkNotNullParameter(interactPlayView, "interactPlayView");
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void setLivePlayerView(IRenderView iRenderView) {
                    this.a.setLivePlayerView(iRenderView);
                }

                {
                    Intrinsics.checkNotNullParameter(ktvComponentFeedView, "real");
                    this.a = ktvComponentFeedView;
                }

                @Override // com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView
                public final void LJJII(ViewGroup.LayoutParams layoutParam) {
                    Intrinsics.checkNotNullParameter(layoutParam, "layoutParam");
                    this.a.LJJII(layoutParam);
                }

                @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
                public final void onKtvVideoStateChange(VideoStateSeiData videoSei) {
                    Intrinsics.checkNotNullParameter(videoSei, "videoSei");
                    this.a.LIZ(videoSei);
                }

                @Override // com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView, com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void updateRoom(IRoom room) {
                    Intrinsics.checkNotNullParameter(room, "room");
                    this.a.updateRoom(room);
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void LLLLLLJ(int i, int i2) {
                    IKtvComponentFeedView.DefaultImpls.onScreenSizeChange(this, i, i2);
                }

                @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
                public final void LLF(Object obj, String syncKey) {
                    Intrinsics.checkNotNullParameter(syncKey, "syncKey");
                }

                @Override // com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView
                public final void LJJLJ(ViewGroup viewGroup, ViewGroup.LayoutParams layoutParam) {
                    Intrinsics.checkNotNullParameter(layoutParam, "layoutParam");
                    this.a.LJJLJ(viewGroup, layoutParam);
                }
            };
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJLI(JSONObject jSONObject) {
        IInteractFeedView.DefaultImpls.updateRadioTextSei(this, jSONObject);
    }

    public IInteractFeedViewImpl(C17M1 c17m1) {
        this.a = c17m1;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJIILJJIL(String str) {
        C17M1 c17m1 = this.a;
        if (c17m1 != null) {
            c17m1.LJIILJJIL(str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJIJIIJI(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJIJLIJ(String str) {
        C17M1 c17m1 = this.a;
        if (c17m1 != null) {
            c17m1.LJJIJLIJ(str);
        }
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
    public final void LJJLL(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void setInteractPlayView(IInteractPlayView interactPlayView) {
        Intrinsics.checkNotNullParameter(interactPlayView, "interactPlayView");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void setLivePlayerView(IRenderView iRenderView) {
        C17M1 c17m1 = this.a;
        if (c17m1 != null) {
            c17m1.setLivePlayerView(iRenderView);
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJLZIJ(HashMap<String, Boolean> talkStateMap) {
        Intrinsics.checkNotNullParameter(talkStateMap, "talkStateMap");
        C17M1 c17m1 = this.a;
        if (c17m1 != null) {
            c17m1.LJJJLZIJ(talkStateMap);
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void onSeiUpdated(SeiAppData seiAppData) {
        C17M1 c17m1 = this.a;
        if (c17m1 != null) {
            c17m1.LIZ(new C21042117Fw(seiAppData));
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void updateRoom(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        C17M1 c17m1 = this.a;
        if (c17m1 != null) {
            c17m1.LIZJ((Room) room);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.17M3] */
    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void e0(final InteractFeedActionCaller caller) {
        Intrinsics.checkNotNullParameter(caller, "caller");
        C17M1 c17m1 = this.a;
        if (c17m1 != 0) {
            c17m1.LIZLLL(new C17E6(caller) { // from class: X.17M3
                public final InteractFeedActionCaller LIZ;

                @Override // X.C17E6
                public final void LIZ() {
                    this.LIZ.LIZ();
                }

                @Override // X.C17E6
                public final void onPkToNormal() {
                    this.LIZ.onPkToNormal();
                }

                {
                    Intrinsics.checkNotNullParameter(caller, "real");
                    this.LIZ = caller;
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void L0(MessageHub hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        C17M1 c17m1 = this.a;
        if (c17m1 != null) {
            c17m1.LJFF(new C17M4(hub));
        }
        C17M1 c17m12 = this.a;
        if (c17m12 != null) {
            c17m12.setJsBridgeMap(((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).provideRegisterMessageMethodInFeed(hub));
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJI(List<? extends IMessage> msgList) {
        Intrinsics.checkNotNullParameter(msgList, "msgList");
        C17M1 c17m1 = this.a;
        if (c17m1 != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(msgList, 10));
            for (IMessage iMessage : msgList) {
                Intrinsics.checkNotNull(iMessage, "null cannot be cast to non-null type com.bytedance.live.kmp.message.KmpImMessage");
                arrayList.add(iMessage);
            }
            c17m1.LJJJJI(arrayList);
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJL(Map<String, ? extends InterfaceC908010Zcy> map) {
        C21057617Lv c21057617Lv;
        Intrinsics.checkNotNullParameter(map, "map");
        HashMap map2 = new HashMap();
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            Object value = entry.getValue();
            if ((value instanceof C21057617Lv) && (c21057617Lv = (C21057617Lv) value) != null) {
                Object key = entry.getKey();
                entry.getValue();
                map2.put(key, c21057617Lv.LIZ);
            }
        }
        C17M1 c17m1 = this.a;
        if (c17m1 != null) {
            c17m1.LJJJJL(map2);
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLLLLLJ(int i, int i2) {
        IInteractFeedView.DefaultImpls.onScreenSizeChange(this, i, i2);
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void A0(String str, String str2) {
        C17M1 c17m1 = this.a;
        if (c17m1 != null) {
            c17m1.LJ();
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLF(Object obj, String syncKey) {
        Intrinsics.checkNotNullParameter(syncKey, "syncKey");
    }
}
