package com.bytedance.android.livesdk.chatroom.tabliveguide;

import X.C04OW;
import X.C0B21;
import X.C0B22;
import X.C0BZ4;
import X.C0ZTC;
import X.C0ZUV;
import X.C276950AmY;
import Y.ACListenerS20S2100000_6;
import Y.AObjectS141S0100000_1;
import Y.AObjectS146S0100000_6;
import Y.ATListenerS616S0100000_6;
import android.content.Context;
import android.graphics.Outline;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.moreliveentrance.LiveTabForceRefreshStyle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.tabliveguide.LiveInnerTabGuideManager;
import com.bytedance.android.livesdk.chatroom.tabliveguide.LiveInnerTabliveGuideFragment;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.resolution.IResolutionService;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS943S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveInnerTabliveGuideFragment extends C04OW {
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 196));
    public View f;
    public FrameLayout g;
    public RecyclerView h;
    public C0BZ4 j;
    public ILivePlayerClient k;
    public AbsLivePlayerView l;

    @Override // X.InterfaceC275220Ajl
    public final void forceSmoothExit() {
    }

    @Override // X.C04OW, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/tabliveguide/LiveInnerTabliveGuideFragment";
    }

    @Override // X.C04OW, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveInnerTabliveGuideFragment";
    }

    @Override // X.InterfaceC275220Ajl
    public final void onSlide() {
    }

    public final LiveInnerTabGuideManager uV() {
        return LiveInnerTabGuideManager.Companion.LIZ();
    }

    public final long getRoomId() {
        return ((Number) this.e.getValue()).longValue();
    }

    @Override // X.InterfaceC1130204Nl
    public final ILivePlatformPlayer roomPlayerContext() {
        return LivePlatformPlayerManager.findRoomPlayer(getRoomId(), false);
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
    public final void startRoom() {
        C0B22 c0b22;
        C0B21 c0b21LIZ;
        C276950AmY c276950AmYLIZJ;
        List<FeedItem> listLIZ;
        FeedItem feedItem;
        Room room;
        String compoundStreamData;
        String str;
        C0ZUV pullStreamResolution;
        LiveInnerTabGuideManager liveInnerTabGuideManagerUV = uV();
        if (liveInnerTabGuideManagerUV == null || (c0b22 = liveInnerTabGuideManagerUV.p) == null || (c0b21LIZ = c0b22.LIZ()) == null || (c276950AmYLIZJ = c0b21LIZ.LIZJ()) == null || (listLIZ = c276950AmYLIZJ.LIZ()) == null || (feedItem = listLIZ.get(0)) == null || (room = feedItem.getRoom()) == null || (compoundStreamData = room.getCompoundStreamData()) == null) {
            return;
        }
        LiveRequest.Builder builder = new LiveRequest.Builder();
        builder.streamData(compoundStreamData);
        LiveMode streamType = room.getStreamType();
        Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
        builder.LIZJ(C0ZTC.LIZ(streamType));
        IResolutionService iResolutionService = (IResolutionService) ServiceManager.getService(IResolutionService.class);
        if (iResolutionService == null || (pullStreamResolution = iResolutionService.getPullStreamResolution(getRoomId(), room.getStreamUrl(), true)) == null || (str = pullStreamResolution.LIZ) == null) {
            str = "origin";
        }
        builder.LIZIZ = str;
        LiveRequest liveRequestBuild = builder.build();
        ILivePlayerClient iLivePlayerClient = this.k;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.stream(liveRequestBuild, null);
        }
    }

    @Override // X.C04OW, X.InterfaceC275220Ajl
    public final void stopRoom(String str) {
        ILivePlayerClient iLivePlayerClient = this.k;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.release();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate ");
        sb.append(hashCode());
        ALogger.i("LiveInnerTabliveGuideFragment", StringBuilderCache.release(sb));
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        Map<String, String> linkedHashMap;
        RecyclerView.LayoutManager layoutManager;
        super.setUserVisibleHint(z);
        int childCount = 0;
        if (z) {
            LiveInnerTabGuideManager liveInnerTabGuideManagerUV = uV();
            if (liveInnerTabGuideManagerUV != null) {
                liveInnerTabGuideManagerUV.l = true;
            }
            C0BZ4 c0bz4 = this.j;
            if (c0bz4 != null) {
                RecyclerView recyclerView = this.h;
                if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                    childCount = layoutManager.getChildCount();
                }
                LiveInnerTabGuideManager liveInnerTabGuideManagerUV2 = uV();
                if (liveInnerTabGuideManagerUV2 != null) {
                    linkedHashMap = liveInnerTabGuideManagerUV2.Zk1();
                } else {
                    linkedHashMap = new LinkedHashMap<>();
                }
                c0bz4.LLLLIL(childCount, linkedHashMap);
                return;
            }
            return;
        }
        LiveInnerTabGuideManager liveInnerTabGuideManagerUV3 = uV();
        if (liveInnerTabGuideManagerUV3 == null) {
            return;
        }
        liveInnerTabGuideManagerUV3.l = false;
    }

    public final void vV(String str) {
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null) {
            Context context = getContext();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_method", "tablive_feed");
            Bundle bundle = new Bundle();
            bundle.putString("insert_room_id_str", str);
            bundle.putString("guide_scene", "live_feed");
            bundle.putString("insert_type", "100");
            iHostBusiness.enterLiveChannel(context, linkedHashMap, "inner_card", bundle, true, true, LiveTabForceRefreshStyle.REFRESH_FULL);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        FrameLayout frameLayout;
        TextView textView;
        TextView textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        String idStr;
        RecyclerView recyclerView;
        LifecycleOwner lifecycleOwner;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        IRoomEventHub eventHub2;
        MutableLiveData<Boolean> playComplete;
        IRoomEventHub eventHub3;
        MutableLiveData<String> playerMediaError;
        IRoomEventHub eventHub4;
        MutableLiveData<Pair<Integer, Integer>> videoSizeChanged;
        C0B22 c0b22;
        C0B21 c0b21LIZ;
        C276950AmY c276950AmYLIZJ;
        List<FeedItem> listLIZ;
        C0B22 c0b222;
        C0B21 c0b21LIZ2;
        C276950AmY c276950AmYLIZJ2;
        List<FeedItem> listLIZ2;
        FeedItem feedItem;
        Room room;
        String ownerUserIdString;
        C0B22 c0b223;
        C0B21 c0b21LIZ3;
        C276950AmY c276950AmYLIZJ3;
        List<FeedItem> listLIZ3;
        FeedItem feedItem2;
        Room room2;
        String strLIZ;
        C0B22 c0b224;
        C0B21 c0b21LIZ4;
        String strLIZIZ;
        C0B22 c0b225;
        C0B21 c0b21LIZ5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.f;
        ILivePlayerClient client = null;
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jx0)) != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ATListenerS616S0100000_6(this, 5));
        }
        View view3 = this.f;
        if (view3 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.pr2);
        } else {
            frameLayout = null;
        }
        this.g = frameLayout;
        View view4 = this.f;
        if (view4 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.zwr);
        } else {
            textView = null;
        }
        View view5 = this.f;
        if (view5 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.shx);
        } else {
            textView2 = null;
        }
        if (textView != null) {
            LiveInnerTabGuideManager liveInnerTabGuideManagerUV = uV();
            if (liveInnerTabGuideManagerUV != null && (c0b225 = liveInnerTabGuideManagerUV.p) != null && (c0b21LIZ5 = c0b225.LIZ()) != null) {
                strLIZIZ = c0b21LIZ5.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            textView.setText(strLIZIZ);
        }
        if (textView2 != null) {
            LiveInnerTabGuideManager liveInnerTabGuideManagerUV2 = uV();
            if (liveInnerTabGuideManagerUV2 != null && (c0b224 = liveInnerTabGuideManagerUV2.p) != null && (c0b21LIZ4 = c0b224.LIZ()) != null) {
                strLIZ = c0b21LIZ4.LIZ();
            } else {
                strLIZ = null;
            }
            textView2.setText(strLIZ);
        }
        View view6 = this.f;
        if (view6 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.j7q);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        View view7 = this.f;
        if (view7 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.f8k);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        LiveInnerTabGuideManager liveInnerTabGuideManagerUV3 = uV();
        String str = "";
        if (liveInnerTabGuideManagerUV3 == null || (c0b223 = liveInnerTabGuideManagerUV3.p) == null || (c0b21LIZ3 = c0b223.LIZ()) == null || (c276950AmYLIZJ3 = c0b21LIZ3.LIZJ()) == null || (listLIZ3 = c276950AmYLIZJ3.LIZ()) == null || (feedItem2 = listLIZ3.get(0)) == null || (room2 = feedItem2.getRoom()) == null || (idStr = room2.getIdStr()) == null) {
            idStr = "";
        }
        LiveInnerTabGuideManager liveInnerTabGuideManagerUV4 = uV();
        if (liveInnerTabGuideManagerUV4 != null && (c0b222 = liveInnerTabGuideManagerUV4.p) != null && (c0b21LIZ2 = c0b222.LIZ()) != null && (c276950AmYLIZJ2 = c0b21LIZ2.LIZJ()) != null && (listLIZ2 = c276950AmYLIZJ2.LIZ()) != null && (feedItem = listLIZ2.get(0)) != null && (room = feedItem.getRoom()) != null && (ownerUserIdString = room.getOwnerUserIdString()) != null) {
            str = ownerUserIdString;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS20S2100000_6(this, idStr, str, 0));
        }
        FrameLayout frameLayout2 = this.g;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new ACListenerS20S2100000_6(this, idStr, str, 1));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS20S2100000_6(this, idStr, str, 2));
        }
        View view8 = this.f;
        if (view8 != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.sh2);
        } else {
            recyclerView = null;
        }
        this.h = recyclerView;
        if (recyclerView != null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext()) { // from class: com.bytedance.android.livesdk.chatroom.tabliveguide.LiveInnerTabliveGuideFragment.onViewCreated.5
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollHorizontally() {
                    return false;
                }
            };
            linearLayoutManager.setOrientation(0);
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        LiveInnerTabGuideManager liveInnerTabGuideManagerUV5 = uV();
        if (liveInnerTabGuideManagerUV5 != null && (c0b22 = liveInnerTabGuideManagerUV5.p) != null && (c0b21LIZ = c0b22.LIZ()) != null && (c276950AmYLIZJ = c0b21LIZ.LIZJ()) != null && (listLIZ = c276950AmYLIZJ.LIZ()) != null) {
            C0BZ4 c0bz4 = new C0BZ4(listLIZ, new ALambdaS943S0100000_6(this, 11));
            this.j = c0bz4;
            RecyclerView recyclerView2 = this.h;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(c0bz4);
            }
        }
        ILivePlatformPlayer iLivePlatformPlayerCurRoomPlayer = LivePlatformPlayerManager.curRoomPlayer(getRoomId(), false);
        Context context = getContext();
        if (context != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            LivePlayerView livePlayerViewLJJLIIJ = iLivePlatformPlayerCurRoomPlayer.LJJLIIJ(context, getRoomId(), true, false, false, true);
            livePlayerViewLJJLIIJ.setClipToOutline(true);
            livePlayerViewLJJLIIJ.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0463
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view9, Outline outline) {
                    if (view9 != null) {
                        LiveInnerTabliveGuideFragment liveInnerTabliveGuideFragment = this.LIZ;
                        if (outline != null) {
                            outline.setRoundRect(0, 0, view9.getWidth(), view9.getHeight(), UIUtils.dip2Px(liveInnerTabliveGuideFragment.getContext(), 16.0f));
                        }
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(livePlayerViewLJJLIIJ, layoutParams);
            livePlayerViewLJJLIIJ.getRenderView().setLayoutParams(layoutParams);
            livePlayerViewLJJLIIJ.setScaleType(2);
            this.l = livePlayerViewLJJLIIJ;
        }
        AbsLivePlayerView absLivePlayerView = this.l;
        if (absLivePlayerView != null) {
            client = absLivePlayerView.getClient();
        }
        this.k = client;
        FrameLayout frameLayout3 = this.g;
        if (frameLayout3 != null) {
            frameLayout3.addView(this.l, 0);
        }
        ILivePlayerClient iLivePlayerClient = this.k;
        if (iLivePlayerClient != null && (lifecycleOwner = iLivePlayerClient.getLifecycleOwner()) != null) {
            ILivePlayerClient iLivePlayerClient2 = this.k;
            if (iLivePlayerClient2 != null && (eventHub4 = iLivePlayerClient2.getEventHub()) != null && (videoSizeChanged = eventHub4.getVideoSizeChanged()) != null) {
                videoSizeChanged.observe(lifecycleOwner, new AObjectS141S0100000_1(this, 1));
            }
            ILivePlayerClient iLivePlayerClient3 = this.k;
            if (iLivePlayerClient3 != null && (eventHub3 = iLivePlayerClient3.getEventHub()) != null && (playerMediaError = eventHub3.getPlayerMediaError()) != null) {
                playerMediaError.observe(lifecycleOwner, new AObjectS146S0100000_6(this, 89));
            }
            ILivePlayerClient iLivePlayerClient4 = this.k;
            if (iLivePlayerClient4 != null && (eventHub2 = iLivePlayerClient4.getEventHub()) != null && (playComplete = eventHub2.getPlayComplete()) != null) {
                playComplete.observe(lifecycleOwner, new AObjectS146S0100000_6(this, 90));
            }
            ILivePlayerClient iLivePlayerClient5 = this.k;
            if (iLivePlayerClient5 != null && (eventHub = iLivePlayerClient5.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null) {
                firstFrame.observe(lifecycleOwner, new AObjectS146S0100000_6(this, 91));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3c50, viewGroup, false);
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
