package com.bytedance.android.livesdk.chatroom.tabliveguide;

import X.C04OW;
import X.C0B20;
import X.C0B21;
import X.C0B22;
import X.C276950AmY;
import Y.AObjectS146S0100000_6;
import Y.AObjectS67S0200000_6;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.livesdk.chatroom.tabliveguide.LiveInnerTabGuideManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveInnerTabliveGuideFragmentV2 extends C04OW {
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 197));
    public InnerCardTabliveGuideView f;

    @Override // X.InterfaceC275220Ajl
    public final void forceSmoothExit() {
    }

    @Override // X.C04OW, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/tabliveguide/LiveInnerTabliveGuideFragmentV2";
    }

    @Override // X.C04OW, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveInnerTabliveGuideFragmentV2";
    }

    @Override // X.InterfaceC275220Ajl
    public final void onSlide() {
    }

    @Override // X.C04OW, X.InterfaceC275220Ajl
    public final void startRoom() {
        InnerCardTabliveGuideView innerCardTabliveGuideView = this.f;
        if (innerCardTabliveGuideView != null) {
            innerCardTabliveGuideView.LJIIIIZZ();
        }
    }

    public final LiveInnerTabGuideManager uV() {
        return LiveInnerTabGuideManager.Companion.LIZ();
    }

    @Override // X.C04OW, X.InterfaceC275220Ajl
    public final void onScrolling() {
        LiveInnerTabGuideManager liveInnerTabGuideManagerUV = uV();
        if (liveInnerTabGuideManagerUV != null) {
            Disposable disposable = liveInnerTabGuideManagerUV.e;
            if (disposable != null) {
                disposable.dispose();
            }
            liveInnerTabGuideManagerUV.e = null;
        }
    }

    @Override // X.InterfaceC1130204Nl
    public final ILivePlatformPlayer roomPlayerContext() {
        return LivePlatformPlayerManager.findRoomPlayer(((Number) this.e.getValue()).longValue(), false);
    }

    @Override // X.C04OW, com.bytedance.android.livesdkapi.depend.live.IMiddlewareLiveRoomPlayFragment
    public final IRoom getCurRoom() {
        C0B22 c0b22;
        C0B21 c0b21LIZ;
        C276950AmY c276950AmYLIZJ;
        List<FeedItem> listLIZ;
        FeedItem feedItem;
        LiveInnerTabGuideManager liveInnerTabGuideManagerUV = uV();
        if (liveInnerTabGuideManagerUV != null && (c0b22 = liveInnerTabGuideManagerUV.p) != null && (c0b21LIZ = c0b22.LIZ()) != null && (c276950AmYLIZJ = c0b21LIZ.LIZJ()) != null && (listLIZ = c276950AmYLIZJ.LIZ()) != null && (feedItem = listLIZ.get(0)) != null) {
            return feedItem.getRoom();
        }
        return null;
    }

    @Override // X.InterfaceC275220Ajl
    public final LiveMode getStreamType() {
        C0B22 c0b22;
        C0B21 c0b21LIZ;
        C276950AmY c276950AmYLIZJ;
        List<FeedItem> listLIZ;
        FeedItem feedItem;
        Room room;
        LiveInnerTabGuideManager liveInnerTabGuideManagerUV = uV();
        if (liveInnerTabGuideManagerUV != null && (c0b22 = liveInnerTabGuideManagerUV.p) != null && (c0b21LIZ = c0b22.LIZ()) != null && (c276950AmYLIZJ = c0b21LIZ.LIZJ()) != null && (listLIZ = c276950AmYLIZJ.LIZ()) != null && (feedItem = listLIZ.get(0)) != null && (room = feedItem.getRoom()) != null) {
            return room.getStreamType();
        }
        return null;
    }

    @Override // X.C04OW, X.InterfaceC275220Ajl
    public final void stopRoom(String str) {
        ILivePlayerClient iLivePlayerClient;
        InnerCardTabliveGuideView innerCardTabliveGuideView = this.f;
        if (innerCardTabliveGuideView != null && (iLivePlayerClient = innerCardTabliveGuideView.c) != null) {
            iLivePlayerClient.release();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate ");
        sb.append(hashCode());
        ALogger.i("LiveInnerTabliveGuideFragmentV2", StringBuilderCache.release(sb));
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            LiveInnerTabGuideManager liveInnerTabGuideManagerUV = uV();
            if (liveInnerTabGuideManagerUV != null) {
                liveInnerTabGuideManagerUV.l = true;
            }
            InnerCardTabliveGuideView innerCardTabliveGuideView = this.f;
            if (innerCardTabliveGuideView != null) {
                innerCardTabliveGuideView.LJFF();
                return;
            }
            return;
        }
        LiveInnerTabGuideManager liveInnerTabGuideManagerUV2 = uV();
        if (liveInnerTabGuideManagerUV2 == null) {
            return;
        }
        liveInnerTabGuideManagerUV2.l = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C0B22 c0b22;
        C0B21 c0b21LIZ;
        C276950AmY c276950AmYLIZJ;
        List<FeedItem> listLIZ;
        FeedItem feedItem;
        Room room;
        ArrayList arrayList;
        String str;
        LifecycleOwner lifecycleOwner;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        IRoomEventHub eventHub2;
        MutableLiveData<Boolean> playComplete;
        IRoomEventHub eventHub3;
        MutableLiveData<String> playerMediaError;
        IRoomEventHub eventHub4;
        MutableLiveData<Pair<Integer, Integer>> videoSizeChanged;
        String str2;
        C0B22 c0b222;
        C0B21 c0b21LIZ2;
        C276950AmY c276950AmYLIZJ2;
        List<FeedItem> listLIZ2;
        String anchorId;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LiveInnerTabGuideManager liveInnerTabGuideManagerUV = uV();
        int i = 0;
        String strJoinToString$default = null;
        if (liveInnerTabGuideManagerUV != null && (c0b22 = liveInnerTabGuideManagerUV.p) != null && (c0b21LIZ = c0b22.LIZ()) != null && (c276950AmYLIZJ = c0b21LIZ.LIZJ()) != null && (listLIZ = c276950AmYLIZJ.LIZ()) != null && (feedItem = listLIZ.get(0)) != null && (room = feedItem.getRoom()) != null) {
            LiveInnerTabGuideManager liveInnerTabGuideManagerUV2 = uV();
            if (liveInnerTabGuideManagerUV2 != null && (c0b222 = liveInnerTabGuideManagerUV2.p) != null && (c0b21LIZ2 = c0b222.LIZ()) != null && (c276950AmYLIZJ2 = c0b21LIZ2.LIZJ()) != null && (listLIZ2 = c276950AmYLIZJ2.LIZ()) != null) {
                arrayList = new ArrayList();
                Iterator<T> it = listLIZ2.iterator();
                while (it.hasNext()) {
                    Room room2 = ((FeedItem) it.next()).getRoom();
                    if (room2 != null && (anchorId = room2.getAnchorId()) != null) {
                        arrayList.add(anchorId);
                    }
                }
            } else {
                arrayList = null;
            }
            Context context = getContext();
            if (context != null) {
                LiveInnerTabGuideManager liveInnerTabGuideManagerUV3 = uV();
                if (liveInnerTabGuideManagerUV3 != null) {
                    i = liveInnerTabGuideManagerUV3.c;
                }
                LiveInnerTabGuideManager liveInnerTabGuideManagerUV4 = uV();
                String str3 = "";
                if (liveInnerTabGuideManagerUV4 == null || (str = liveInnerTabGuideManagerUV4.h) == null) {
                    str = "";
                }
                LiveInnerTabGuideManager liveInnerTabGuideManagerUV5 = uV();
                if (liveInnerTabGuideManagerUV5 != null && (str2 = liveInnerTabGuideManagerUV5.i) != null) {
                    str3 = str2;
                }
                String resId = feedItem.resId;
                Intrinsics.checkNotNullExpressionValue(resId, "resId");
                Bundle bundle2 = new Bundle();
                bundle2.putString("insert_room_id_str", room.getIdStr());
                bundle2.putString("insert_type", "100");
                bundle2.putString("tablive_guide_id", UUID.randomUUID().toString());
                if (arrayList != null) {
                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                }
                bundle2.putString("tablive_guide_anchor_id", strJoinToString$default);
                InnerCardTabliveGuideView innerCardTabliveGuideView = new InnerCardTabliveGuideView(context, new C0B20("inner_card", i, "live_feed", str, str3, resId, "tablive_feed", bundle2, 384), room);
                this.f = innerCardTabliveGuideView;
                ILivePlayerClient mPlayerClient = innerCardTabliveGuideView.getMPlayerClient();
                if (mPlayerClient != null && (lifecycleOwner = mPlayerClient.getLifecycleOwner()) != null) {
                    ILivePlayerClient mPlayerClient2 = innerCardTabliveGuideView.getMPlayerClient();
                    if (mPlayerClient2 != null && (eventHub4 = mPlayerClient2.getEventHub()) != null && (videoSizeChanged = eventHub4.getVideoSizeChanged()) != null) {
                        videoSizeChanged.observe(lifecycleOwner, new AObjectS146S0100000_6(innerCardTabliveGuideView, 86));
                    }
                    ILivePlayerClient mPlayerClient3 = innerCardTabliveGuideView.getMPlayerClient();
                    if (mPlayerClient3 != null && (eventHub3 = mPlayerClient3.getEventHub()) != null && (playerMediaError = eventHub3.getPlayerMediaError()) != null) {
                        playerMediaError.observe(lifecycleOwner, new AObjectS146S0100000_6(innerCardTabliveGuideView, 87));
                    }
                    ILivePlayerClient mPlayerClient4 = innerCardTabliveGuideView.getMPlayerClient();
                    if (mPlayerClient4 != null && (eventHub2 = mPlayerClient4.getEventHub()) != null && (playComplete = eventHub2.getPlayComplete()) != null) {
                        playComplete.observe(lifecycleOwner, new AObjectS146S0100000_6(innerCardTabliveGuideView, 88));
                    }
                    ILivePlayerClient mPlayerClient5 = innerCardTabliveGuideView.getMPlayerClient();
                    if (mPlayerClient5 != null && (eventHub = mPlayerClient5.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null) {
                        firstFrame.observe(lifecycleOwner, new AObjectS67S0200000_6(innerCardTabliveGuideView, this, 7));
                    }
                }
            }
            return this.f;
        }
        return this.f;
    }
}
