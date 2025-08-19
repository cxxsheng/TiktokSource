package com.bytedance.android.live.liveinteract.feedv2.widget;

import X.C0C9G;
import X.C0CI6;
import X.C0CID;
import X.C0Q3S;
import X.C0Q3T;
import X.C0Q6W;
import X.C0Q7Y;
import X.C0Q80;
import X.C0Q8K;
import X.C0Q8P;
import X.C0Q8Q;
import X.C0Q92;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C284010Axw;
import X.C284020Axx;
import X.C315680CIx;
import X.C666110Pxm;
import X.C666860Pyz;
import X.C666870Pz0;
import X.C666890Pz2;
import X.C666900Pz3;
import X.C669190Q6o;
import X.C669330Q7c;
import X.C669350Q7e;
import X.C669660Q8j;
import X.C945080aal;
import X.InterfaceC21043117Gg;
import X.InterfaceC669510Q7u;
import X.InterfaceC669630Q8g;
import X.InterfaceC669640Q8h;
import X.InterfaceC904320ZSx;
import X.InterfaceC909070Zeg;
import X.InterfaceC909170Zeq;
import Y.AConsumerS102S0100000_15;
import Y.AOSubscribeS29S1000000_6;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiHelper;
import com.bytedance.android.live.liveinteract.feedv2.datamerge.LivePreviewMultiLinkOnlineUserListHandler;
import com.bytedance.android.live.liveinteract.feedv2.feedview.MultiLinkCommonVideoFeedPreview;
import com.bytedance.android.live.liveinteract.feedv2.feedview.MultiLinkCommonVoiceFeedPreview;
import com.bytedance.android.live.liveinteract.feedv2.widget.LivePreviewMultiLinkCommonWidget;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkerBaseInfo;
import com.bytedance.android.live.liveinteract.plantform.model.LinkerBaseInfo;
import com.bytedance.android.live.liveinteract.utils.MultiScenePreviewStatisticsUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.room.core.IPreEnterRoomManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.message.model.IVoiceLiveThemeMessage;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.RoomLinkMicSyncData;
import com.bytedance.android.livesdkapi.depend.message.wrds.MultiPreviewSyncDataType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.bytedance.android.livesdkapi.model.ParseSeiData;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.livesdkapi.util.IInteractPlayView;
import com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics;
import com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS140S1100000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class LivePreviewMultiLinkCommonWidget implements InterfaceC904320ZSx, C0Q8P, InterfaceC909170Zeq, OnMessageListener, OnWRDSDataUpdateListener {
    public int A;
    public String B;
    public long C;
    public boolean E;
    public boolean F;
    public IRoom a;
    public int b;
    public int c;
    public Disposable d;
    public C0Q80 e;
    public MessageHub f;
    public C669330Q7c g;
    public C0Q7Y h;
    public C666890Pz2 i;
    public LiveSeiHelper j;
    public LivePreviewMultiLinkOnlineUserListHandler k;
    public C666870Pz0 l;

    /* renamed from: m, reason: collision with root package name */
    public VideoStateSeiData f5858m;
    public boolean n;
    public MultiScenePreviewStatisticsUtils q;
    public FrameLayout r;
    public InterfaceC669510Q7u s;

    /* renamed from: t, reason: collision with root package name */
    public OnRoomDataSyncListener f5859t;
    public SeiAppData w;
    public int y;
    public int z;
    public final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(74));
    public final CompositeDisposable p = new CompositeDisposable();
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 172));
    public ParseSeiData v = new ParseSeiData(0, 0, 0, null, 0, false, null, 0, 255);
    public String x = "";
    public final long D = 15000;
    public final Lazy G = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(75));
    public final Lazy H = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(76));
    public final String I = "CommonWidget";

    /* renamed from: J, reason: collision with root package name */
    public final C669660Q8j f5857J = new InterfaceC909070Zeg() { // from class: X.0Q8j
        @Override // X.InterfaceC909070Zeg
        public final void K(String str) {
            InterfaceC669510Q7u interfaceC669510Q7u;
            if (str != null && (interfaceC669510Q7u = this.a.s) != null) {
                interfaceC669510Q7u.LJJZ(str);
            }
        }
    };
    public final C669350Q7e K = new InterfaceC21043117Gg() { // from class: X.0Q7e
        @Override // X.InterfaceC909140Zen
        public final boolean Pd(int i, int i2) {
            return true;
        }

        @Override // X.InterfaceC21043117Gg
        public final void F4(String str) {
            InterfaceC669510Q7u interfaceC669510Q7u;
            if (str != null && (interfaceC669510Q7u = this.a.s) != null) {
                interfaceC669510Q7u.LJJIJIIJI(str);
            }
        }

        @Override // X.InterfaceC21043117Gg
        public final void ca(String str) {
            InterfaceC669510Q7u interfaceC669510Q7u;
            if (str != null && (interfaceC669510Q7u = this.a.s) != null) {
                interfaceC669510Q7u.LJJIL(str);
            }
        }

        @Override // X.InterfaceC21043117Gg
        public final void db(String str) {
            InterfaceC669510Q7u interfaceC669510Q7u;
            if (str != null && (interfaceC669510Q7u = this.a.s) != null) {
                interfaceC669510Q7u.LJJJJ(str);
            }
        }

        @Override // X.InterfaceC21043117Gg
        public final void oa(JSONObject jSONObject) {
            InterfaceC669510Q7u interfaceC669510Q7u = this.a.s;
            if (interfaceC669510Q7u != null) {
                interfaceC669510Q7u.LJJJJLI(jSONObject);
            }
        }

        @Override // X.InterfaceC21043117Gg
        public final void s7(String str) {
            InterfaceC669510Q7u interfaceC669510Q7u;
            if (str != null && (interfaceC669510Q7u = this.a.s) != null) {
                interfaceC669510Q7u.LJJLL(str);
            }
        }

        @Override // X.InterfaceC21043117Gg
        public final void LJLL(VideoStateSeiData videoStateSeiData) {
            C0Q8K c0q8k;
            if (videoStateSeiData != null) {
                InterfaceC669510Q7u interfaceC669510Q7u = this.a.s;
                if ((interfaceC669510Q7u instanceof C0Q8K) && (c0q8k = (C0Q8K) interfaceC669510Q7u) != null) {
                    c0q8k.onKtvVideoStateChange(videoStateSeiData);
                }
            }
            this.a.f5858m = videoStateSeiData;
        }

        @Override // X.InterfaceC909140Zen
        public final void onSeiUpdated(SeiAppData sei) {
            C666870Pz0 c666870Pz0;
            String string;
            InterfaceC1162304Zu interfaceC1162304Zu;
            LivePreviewMultiLinkCommonWidget livePreviewMultiLinkCommonWidget = this.a;
            livePreviewMultiLinkCommonWidget.w = sei;
            C0Q7Y c0q7y = livePreviewMultiLinkCommonWidget.h;
            if (c0q7y != null) {
                c0q7y.LJI(sei);
            }
            IRoom iRoom = livePreviewMultiLinkCommonWidget.a;
            if (iRoom != null && (c666870Pz0 = livePreviewMultiLinkCommonWidget.l) != null) {
                Long lValueOf = Long.valueOf(iRoom.getRoomId());
                Intrinsics.checkNotNullParameter(sei, "sei");
                String strLIZJ = sei.LIZJ();
                C0CI6 c0ci6LIZ = null;
                String string2 = null;
                if (lValueOf != null) {
                    string = lValueOf.toString();
                } else {
                    string = null;
                }
                if (!Intrinsics.areEqual(strLIZJ, string)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sei channel id wrong ");
                    sb.append(sei.LIZJ());
                    sb.append(" room ");
                    if (lValueOf != null) {
                        string2 = lValueOf.toString();
                    }
                    sb.append(string2);
                    ALogger.d("FeedViewInteractSongDataHandler", StringBuilderCache.release(sb));
                } else if (c666870Pz0.b && c666870Pz0.a == null) {
                    ALogger.e("FeedViewInteractSongDataHandler", "proxy not init");
                } else {
                    List<C0CI6> listLJJLJ = c666870Pz0.LJ().LJJLJ();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJLJ, 10));
                    for (C0CI6 c0ci6 : listLJJLJ) {
                        HashMap map = new HashMap(c0ci6.LIZLLL);
                        map.put("EXT_KEY_UPDATE_FEED_VIEW_INTERACT_SONG_SUB_UI_LAYOUT", Integer.valueOf(sei.LJIIIZ()));
                        c0ci6LIZ = C0CI6.LIZ(c0ci6, null, null, null, map, 7);
                        arrayList.add(c0ci6LIZ);
                    }
                    C0PN5.G.getClass();
                    C0PN5 c0pn5LIZ = C645310PCs.LIZ();
                    if (c0pn5LIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c0pn5LIZ.g.LIZ(c0pn5LIZ, C0PN5.H[5])) != null) {
                        interfaceC1162304Zu.setValue(Integer.valueOf(sei.LJIIIZ()));
                    }
                    C0Q85 c0q85 = new C0Q85(true, arrayList, c0ci6LIZ);
                    if (c0q85.LIZ) {
                        c666870Pz0.LJ().LJLIIL(c0q85);
                    }
                }
            }
            InterfaceC669510Q7u interfaceC669510Q7u = livePreviewMultiLinkCommonWidget.s;
            if (interfaceC669510Q7u != null) {
                interfaceC669510Q7u.LJJZZIII(sei);
            }
        }
    };

    @Override // X.C0Q8P
    public final int LIZJ() {
        return this.c;
    }

    @Override // X.InterfaceC909170Zeq
    public final int LJI() {
        return this.A;
    }

    @Override // X.InterfaceC909170Zeq
    public final VideoStateSeiData LJII() {
        return this.f5858m;
    }

    @Override // X.InterfaceC909170Zeq
    public final String LJIIL() {
        return this.x;
    }

    @Override // X.InterfaceC909170Zeq
    public final String LJIILIIL() {
        return this.B;
    }

    @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
    public final OnRoomDataSyncListener getDataSyncListener() {
        return this.f5859t;
    }

    @Override // X.InterfaceC909170Zeq
    public final int getSeiVersion() {
        return this.y;
    }

    @Override // X.InterfaceC909170Zeq
    public final int getSubScene() {
        return this.z;
    }

    @Override // X.InterfaceC909170Zeq
    public final List<ILinkPlayerInfoBridge> getOnlineList() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C0Q8P
    public final C669330Q7c LIZ() {
        C669330Q7c c669330Q7c = this.g;
        if (c669330Q7c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataMergeCenter");
            return null;
        }
        return c669330Q7c;
    }

    @Override // X.C0Q8P
    public final IMultiScenePreviewStatistics LIZIZ() {
        MultiScenePreviewStatisticsUtils multiScenePreviewStatisticsUtils = this.q;
        if (multiScenePreviewStatisticsUtils == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiScenePreviewStatistics");
            return null;
        }
        return multiScenePreviewStatisticsUtils;
    }

    @Override // X.C0Q8P
    public final IInteractPlayView LJFF() {
        return (IInteractPlayView) this.u.getValue();
    }

    @Override // X.InterfaceC909170Zeq
    public final void LJIIIIZZ() {
        C0Q8K c0q8k;
        InterfaceC669510Q7u interfaceC669510Q7u = this.s;
        if ((interfaceC669510Q7u instanceof C0Q8K) && (c0q8k = (C0Q8K) interfaceC669510Q7u) != null) {
            c0q8k.LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC909170Zeq
    public final View LJIIIZ() {
        InterfaceC669510Q7u interfaceC669510Q7u = this.s;
        if (interfaceC669510Q7u != null) {
            return interfaceC669510Q7u.getViewCompat();
        }
        return null;
    }

    @Override // X.InterfaceC909170Zeq
    public final void LJIIJJI() {
        C0Q8K c0q8k;
        InterfaceC669510Q7u interfaceC669510Q7u = this.s;
        if ((interfaceC669510Q7u instanceof C0Q8K) && (c0q8k = (C0Q8K) interfaceC669510Q7u) != null) {
            c0q8k.LJIIJJI();
        }
    }

    @Override // X.InterfaceC909170Zeq
    public final HashMap<String, Object> getChatRoomEnterRoomExtraParam() {
        MultiLinkCommonVoiceFeedPreview multiLinkCommonVoiceFeedPreview;
        InterfaceC669510Q7u interfaceC669510Q7u = this.s;
        if (!(interfaceC669510Q7u instanceof MultiLinkCommonVoiceFeedPreview) || (multiLinkCommonVoiceFeedPreview = (MultiLinkCommonVoiceFeedPreview) interfaceC669510Q7u) == null) {
            return null;
        }
        return multiLinkCommonVoiceFeedPreview.getChatRoomEnterRoomExtraParam();
    }

    @Override // X.InterfaceC909170Zeq
    public final Object getCurrentSeiParseResultData() {
        C0Q8K c0q8k;
        InterfaceC669510Q7u interfaceC669510Q7u = this.s;
        if (!(interfaceC669510Q7u instanceof C0Q8K) || (c0q8k = (C0Q8K) interfaceC669510Q7u) == null) {
            return null;
        }
        return c0q8k.getCurrentSeiParseResultData();
    }

    @Override // X.InterfaceC909170Zeq
    public final HashMap<String, Object> getKtvEnterRoomExtraParam() {
        C0Q8K c0q8k;
        InterfaceC669510Q7u interfaceC669510Q7u = this.s;
        if (!(interfaceC669510Q7u instanceof C0Q8K) || (c0q8k = (C0Q8K) interfaceC669510Q7u) == null) {
            return null;
        }
        return c0q8k.getKtvEnterRoomExtraParam();
    }

    @Override // X.InterfaceC909170Zeq
    public final Object getKtvSeiModelObject() {
        C0Q8K c0q8k;
        InterfaceC669510Q7u interfaceC669510Q7u = this.s;
        if (!(interfaceC669510Q7u instanceof C0Q8K) || (c0q8k = (C0Q8K) interfaceC669510Q7u) == null) {
            return null;
        }
        return c0q8k.getKtvSeiModelObject();
    }

    @Override // X.InterfaceC909170Zeq
    public final HashMap<String, Object> getLinkSeatReuseUIProperty() {
        InterfaceC669510Q7u interfaceC669510Q7u = this.s;
        if (interfaceC669510Q7u != null) {
            return interfaceC669510Q7u.getLinkSeatReuseUIProperty();
        }
        return null;
    }

    @Override // X.InterfaceC909170Zeq
    public final String getCurrentSingUserIdString() {
        C0Q8K c0q8k;
        String currentSingUserIdString;
        InterfaceC669510Q7u interfaceC669510Q7u = this.s;
        if (!(interfaceC669510Q7u instanceof C0Q8K) || (c0q8k = (C0Q8K) interfaceC669510Q7u) == null || (currentSingUserIdString = c0q8k.getCurrentSingUserIdString()) == null) {
            return "";
        }
        return currentSingUserIdString;
    }

    @Override // X.C0Q8P
    public final boolean shouldUseNewLivePlayerLayout() {
        boolean z;
        int i = this.b;
        if (i != 2 && i != 3 && i != 4) {
            z = false;
        } else {
            z = true;
        }
        IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
        if (liveService == null || !liveService.shouldUseNewLivePlayerLayout() || !z) {
            return false;
        }
        return true;
    }

    public final boolean LJIILL() {
        if (((Boolean) this.G.getValue()).booleanValue()) {
            C0Q80 c0q80 = this.e;
            if (c0q80 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q80 = null;
            }
            if (C666900Pz3.LIZ(c0q80.S6())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIILLIIL() {
        C0Q80 c0q80 = this.e;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        c0q80.a8(hashCode(), this.I, "onLivePlayerVideoSizeChanged", false);
        InterfaceC669510Q7u interfaceC669510Q7u = this.s;
        if (interfaceC669510Q7u != null) {
            interfaceC669510Q7u.LJJZZI();
        }
        LJJ();
    }

    public final void LJIJ() {
        C0Q80 c0q80 = this.e;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        c0q80.a8(hashCode(), this.I, "onViewHolderSelect: ", false);
        this.E = true;
        InterfaceC669510Q7u interfaceC669510Q7u = this.s;
        if (interfaceC669510Q7u != null) {
            interfaceC669510Q7u.LIZIZ();
        }
        MultiScenePreviewStatisticsUtils multiScenePreviewStatisticsUtils = this.q;
        if (multiScenePreviewStatisticsUtils == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiScenePreviewStatistics");
            multiScenePreviewStatisticsUtils = null;
        }
        multiScenePreviewStatisticsUtils.LIZ();
        MultiScenePreviewStatisticsUtils multiScenePreviewStatisticsUtils2 = this.q;
        if (multiScenePreviewStatisticsUtils2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiScenePreviewStatistics");
            multiScenePreviewStatisticsUtils2 = null;
        }
        IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(multiScenePreviewStatisticsUtils2, "feed_view_selected", 0L, 2, null);
    }

    public final void LJIJI() {
        C0Q80 c0q80 = this.e;
        MultiScenePreviewStatisticsUtils multiScenePreviewStatisticsUtils = null;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        c0q80.a8(hashCode(), this.I, "onViewHolderUnSelect: ", false);
        this.E = false;
        InterfaceC669510Q7u interfaceC669510Q7u = this.s;
        if (interfaceC669510Q7u != null) {
            interfaceC669510Q7u.onViewHolderUnSelected();
        }
        LJIL(false);
        MultiScenePreviewStatisticsUtils multiScenePreviewStatisticsUtils2 = this.q;
        if (multiScenePreviewStatisticsUtils2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiScenePreviewStatistics");
        } else {
            multiScenePreviewStatisticsUtils = multiScenePreviewStatisticsUtils2;
        }
        multiScenePreviewStatisticsUtils.clearUploadUIData();
    }

    @Override // X.InterfaceC909170Zeq
    public final void LJIIJ() {
        IPreEnterRoomManager preEnterRoomManager;
        C0Q80 c0q80 = this.e;
        C669330Q7c c669330Q7c = null;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        long id = c0q80.getRoom().getId();
        C669330Q7c c669330Q7c2 = this.g;
        if (c669330Q7c2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataMergeCenter");
        } else {
            c669330Q7c = c669330Q7c2;
        }
        List<C0CI6> listLJJLJ = c669330Q7c.LJJLJ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJLJ, 10));
        Iterator<T> it = listLJJLJ.iterator();
        while (it.hasNext()) {
            arrayList.add(((C0CI6) it.next()).LIZ);
        }
        C315680CIx c315680CIx = new C315680CIx(id, arrayList, this.w);
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService != null && (preEnterRoomManager = iRoomModuleService.getPreEnterRoomManager()) != null) {
            preEnterRoomManager.setFeedViewStoreData(c315680CIx.LIZ, c315680CIx, C315680CIx.class);
        }
    }

    @Override // X.C0Q8P
    public final int LJIJJLI() {
        Integer width;
        ViewGroup.LayoutParams layoutParams;
        C0Q80 c0q80 = this.e;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        InterfaceC669630Q8g interfaceC669630Q8gLJJIIJZLJL = c0q80.LJJIIJZLJL();
        if (interfaceC669630Q8gLJJIIJZLJL != null && (layoutParams = interfaceC669630Q8gLJJIIJZLJL.getLayoutParams()) != null) {
            Integer numValueOf = Integer.valueOf(layoutParams.width);
            if (numValueOf.intValue() > 0) {
                return numValueOf.intValue();
            }
        }
        C0Q80 c0q802 = this.e;
        if (c0q802 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q802 = null;
        }
        InterfaceC669630Q8g interfaceC669630Q8gLJJIIJZLJL2 = c0q802.LJJIIJZLJL();
        if (interfaceC669630Q8gLJJIIJZLJL2 != null && (width = interfaceC669630Q8gLJJIIJZLJL2.getWidth()) != null) {
            return width.intValue();
        }
        return C1621630sBy.LJJI();
    }

    public final void LJJ() {
        InterfaceC669510Q7u interfaceC669510Q7u;
        InterfaceC669510Q7u interfaceC669510Q7u2;
        SeiAppData seiAppData;
        IInteractPlayView iInteractPlayView;
        IRenderView renderView;
        if (LJIILL() && (seiAppData = this.w) != null && this.v.LIZ == seiAppData.LJIILIIL() && (iInteractPlayView = (IInteractPlayView) this.u.getValue()) != null) {
            JSONObject jSONObject = this.v.LIZLLL;
            C0Q80 c0q80 = this.e;
            C0Q80 c0q802 = null;
            if (c0q80 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q80 = null;
            }
            LivePlayerView livePlayerView = c0q80.getLivePlayerView();
            if (livePlayerView != null) {
                renderView = livePlayerView.getRenderView();
            } else {
                renderView = null;
            }
            IRoom iRoom = this.a;
            if (iRoom == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRoom");
                iRoom = null;
            }
            C0Q80 c0q803 = this.e;
            if (c0q803 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            } else {
                c0q802 = c0q803;
            }
            int iS6 = c0q802.S6();
            ParseSeiData parseSeiData = this.v;
            iInteractPlayView.resizeRenderViewByLastSei(jSONObject, renderView, iRoom, iS6, parseSeiData.LIZ, parseSeiData.getSeiUiLayout());
        }
        String str = this.x;
        if (str != null && (interfaceC669510Q7u2 = this.s) != null) {
            interfaceC669510Q7u2.LJJZ(str);
        }
        SeiAppData seiAppData2 = this.w;
        if (seiAppData2 != null && (interfaceC669510Q7u = this.s) != null) {
            interfaceC669510Q7u.LJJZZIII(seiAppData2);
        }
    }

    @Override // X.C0Q8P
    public final int getContainerHeight() {
        Integer height;
        ViewGroup.LayoutParams layoutParams;
        C0Q80 c0q80 = this.e;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        InterfaceC669630Q8g interfaceC669630Q8gLJJIIJZLJL = c0q80.LJJIIJZLJL();
        if (interfaceC669630Q8gLJJIIJZLJL != null && (layoutParams = interfaceC669630Q8gLJJIIJZLJL.getLayoutParams()) != null) {
            Integer numValueOf = Integer.valueOf(layoutParams.height);
            if (numValueOf.intValue() > 0) {
                return numValueOf.intValue();
            }
        }
        C0Q80 c0q802 = this.e;
        if (c0q802 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q802 = null;
        }
        InterfaceC669630Q8g interfaceC669630Q8gLJJIIJZLJL2 = c0q802.LJJIIJZLJL();
        if (interfaceC669630Q8gLJJIIJZLJL2 != null && (height = interfaceC669630Q8gLJJIIJZLJL2.getHeight()) != null) {
            return height.intValue();
        }
        return C1621630sBy.LJIL();
    }

    public final void LJ() {
        int iHashCode;
        View viewCompat;
        InterfaceC669510Q7u interfaceC669510Q7u;
        C0Q80 c0q80 = this.e;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        String str = this.I;
        int iHashCode2 = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearMultiLinkFeedPreview ");
        sb.append(this.s);
        sb.append(", ");
        InterfaceC669510Q7u interfaceC669510Q7u2 = this.s;
        if (interfaceC669510Q7u2 != null) {
            iHashCode = interfaceC669510Q7u2.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        c0q80.a8(iHashCode2, str, StringBuilderCache.release(sb), false);
        if (((Boolean) C0Q6W.LLLLL.getValue(null, C0Q6W.LIZ[187])).booleanValue() && (interfaceC669510Q7u = this.s) != null) {
            interfaceC669510Q7u.onViewHolderUnSelected();
        }
        InterfaceC669510Q7u interfaceC669510Q7u3 = this.s;
        if (interfaceC669510Q7u3 != null) {
            interfaceC669510Q7u3.release();
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerView");
            frameLayout = null;
        }
        InterfaceC669510Q7u interfaceC669510Q7u4 = this.s;
        if (interfaceC669510Q7u4 != null) {
            viewCompat = interfaceC669510Q7u4.getViewCompat();
        } else {
            viewCompat = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, viewCompat);
        FrameLayout frameLayout2 = this.r;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerView");
            frameLayout2 = null;
        }
        LayoutParamExtensionsKt.LJIIIZ(frameLayout2, 0);
        this.s = null;
        FrameLayout frameLayout3 = this.r;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerView");
            frameLayout3 = null;
        }
        if (frameLayout3.getVisibility() == 0) {
            FrameLayout frameLayout4 = this.r;
            if (frameLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerView");
                frameLayout4 = null;
            }
            frameLayout4.setVisibility(8);
            if (shouldUseNewLivePlayerLayout()) {
                this.y = 0;
                this.A = 0;
                this.B = null;
            }
        }
    }

    public final void LJJI() {
        this.F = true;
        C0Q80 c0q80 = this.e;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        c0q80.a8(hashCode(), this.I, "call release", true);
        C669330Q7c c669330Q7c = this.g;
        if (c669330Q7c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataMergeCenter");
            c669330Q7c = null;
        }
        Iterator<C0Q8Q> it = c669330Q7c.LJIILIIL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().detach();
        }
        c669330Q7c.LJIILIIL.clear();
        C0Q80 c0q802 = this.e;
        if (c0q802 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q802 = null;
        }
        MessageHub messageHub = c0q802.getMessageHub();
        String key = MessageType.VOICE_LIVE_THEME_MESSAGE.getKey();
        Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
        messageHub.removeMessageListener(key, this);
        C0Q80 c0q803 = this.e;
        if (c0q803 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q803 = null;
        }
        MessageHub messageHub2 = c0q803.getMessageHub();
        String key2 = MessageType.LINKER.getKey();
        Intrinsics.checkNotNullExpressionValue(key2, "getKey(...)");
        messageHub2.removeMessageListener(key2, this);
        C0Q80 c0q804 = this.e;
        if (c0q804 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q804 = null;
        }
        MessageHub messageHub3 = c0q804.getMessageHub();
        String key3 = MessageType.LINK_MIC.getKey();
        Intrinsics.checkNotNullExpressionValue(key3, "getKey(...)");
        messageHub3.removeMessageListener(key3, this);
        C0Q80 c0q805 = this.e;
        if (c0q805 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q805 = null;
        }
        c0q805.getMessageHub().removeWRDSListener(MultiPreviewSyncDataType.ROOM_LINK_MIC_SYNC_DATA, this);
        this.p.clear();
        LJ();
        this.x = null;
        this.v = new ParseSeiData(0, 0, 0, null, 0, false, null, 0, 255);
        this.w = null;
        LJIL(false);
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.d = null;
    }

    @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
    public final void setDataSyncListener(OnRoomDataSyncListener onRoomDataSyncListener) {
        this.f5859t = onRoomDataSyncListener;
    }

    public final void LJIIZILJ(String seiRaw) {
        Intrinsics.checkNotNullParameter(seiRaw, "seiRaw");
        if (C284020Axx.LIZ.getValue().booleanValue()) {
            this.d = Observable.create(new AOSubscribeS29S1000000_6(seiRaw, 0)).subscribeOn(Schedulers.single()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS140S1100000_15(this, seiRaw, 4), 79));
            return;
        }
        this.x = seiRaw;
        ParseSeiData parseSeiDataLIZIZ = C284010Axw.LIZIZ(seiRaw);
        if (parseSeiDataLIZIZ != null) {
            if (parseSeiDataLIZIZ.LIZ >= 3) {
                this.v = parseSeiDataLIZIZ;
            }
            if (parseSeiDataLIZIZ.LIZ != 0) {
                MultiScenePreviewStatisticsUtils multiScenePreviewStatisticsUtils = this.q;
                if (multiScenePreviewStatisticsUtils == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("multiScenePreviewStatistics");
                    multiScenePreviewStatisticsUtils = null;
                }
                IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(multiScenePreviewStatisticsUtils, "first_sei_load", 0L, 2, null);
            }
        }
        LiveSeiHelper liveSeiHelper = this.j;
        if (liveSeiHelper == null) {
            return;
        }
        liveSeiHelper.updateSei(seiRaw);
    }

    public final void LJIL(boolean z) {
        C0Q80 c0q80 = this.e;
        C0Q80 c0q802 = null;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        if (c0q80.getRoom() != null) {
            C0Q80 c0q803 = this.e;
            if (c0q803 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q803 = null;
            }
            if (c0q803.X8()) {
                MultiScenePreviewStatisticsUtils multiScenePreviewStatisticsUtils = this.q;
                if (multiScenePreviewStatisticsUtils == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("multiScenePreviewStatistics");
                    multiScenePreviewStatisticsUtils = null;
                }
                C0Q80 c0q804 = this.e;
                if (c0q804 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                    c0q804 = null;
                }
                IRoom room = c0q804.getRoom();
                int i = this.y;
                int i2 = this.z;
                C0Q80 c0q805 = this.e;
                if (c0q805 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                    c0q805 = null;
                }
                String enterFromMerge = c0q805.getEnterFromMerge();
                C0Q80 c0q806 = this.e;
                if (c0q806 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                } else {
                    c0q802 = c0q806;
                }
                multiScenePreviewStatisticsUtils.recordAudiencePreviewStayDuration("multi_scene_preview", room, z, i, i2, enterFromMerge, c0q802.getEnterMethod());
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        String messageMethod;
        Long lValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMessage: msgMethod = ");
        C0Q80 c0q80 = null;
        if (iMessage != null) {
            messageMethod = iMessage.getMessageMethod();
        } else {
            messageMethod = null;
        }
        sb.append(messageMethod);
        sb.append(", msgId = ");
        if (iMessage != null) {
            lValueOf = Long.valueOf(iMessage.getMessageId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        StringBuilderCache.release(sb);
        if (iMessage instanceof ILinkerMessageBridge) {
            C0Q80 c0q802 = this.e;
            if (c0q802 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            } else {
                c0q80 = c0q802;
            }
            String str = this.I;
            int iHashCode = hashCode();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onMessage: ILinkerMessageBridge, msgMethod = ");
            sb2.append(iMessage.getMessageMethod());
            sb2.append(", msgId = ");
            ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) iMessage;
            sb2.append(iLinkerMessageBridge.getMessageId());
            sb2.append(", msgType = ");
            sb2.append(iLinkerMessageBridge.getType());
            c0q80.a8(iHashCode, str, StringBuilderCache.release(sb2), true);
            return;
        }
        if (iMessage instanceof ILinkMicMessageBridge) {
            C0Q80 c0q803 = this.e;
            if (c0q803 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            } else {
                c0q80 = c0q803;
            }
            String str2 = this.I;
            int iHashCode2 = hashCode();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onMessage: ILinkerMessageBridge, msgMethod = ");
            sb3.append(iMessage.getMessageMethod());
            sb3.append(", msgId = ");
            sb3.append(((ILinkMicMessageBridge) iMessage).getMessageId());
            sb3.append(", msgType = ");
            sb3.append(((C0C9G) iMessage).getType());
            c0q80.a8(iHashCode2, str2, StringBuilderCache.release(sb3), true);
            return;
        }
        if (!(iMessage instanceof IVoiceLiveThemeMessage)) {
            return;
        }
        C0Q80 c0q804 = this.e;
        if (c0q804 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
        } else {
            c0q80 = c0q804;
        }
        String str3 = this.I;
        int iHashCode3 = hashCode();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("receive VoiceLiveThemeManager, msg_id = ");
        sb4.append(iMessage.getMessageId());
        sb4.append(", type = ");
        IVoiceLiveThemeMessage iVoiceLiveThemeMessage = (IVoiceLiveThemeMessage) iMessage;
        sb4.append(iVoiceLiveThemeMessage.getBgType());
        sb4.append(", theme = ");
        sb4.append(iVoiceLiveThemeMessage.getVoiceLiveTheme());
        c0q80.a8(iHashCode3, str3, StringBuilderCache.release(sb4), true);
    }

    @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
    public final void LIZLLL(Object obj, String syncKey) {
        IRoomLinkMicSyncData iRoomLinkMicSyncData;
        RoomLinkMicSyncData roomLinkMicSyncData;
        boolean z;
        List<Long> playModes;
        List<Long> playModes2;
        Intrinsics.checkNotNullParameter(syncKey, "syncKey");
        LinkerBaseInfo linkerBaseInfo = null;
        if (obj instanceof IRoomLinkMicSyncData) {
            iRoomLinkMicSyncData = (IRoomLinkMicSyncData) obj;
        } else {
            iRoomLinkMicSyncData = null;
        }
        if (iRoomLinkMicSyncData != null) {
            C669330Q7c c669330Q7c = this.g;
            if (c669330Q7c == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataMergeCenter");
                c669330Q7c = null;
            }
            c669330Q7c.getClass();
            c669330Q7c.LIZLLL.onNext(iRoomLinkMicSyncData);
            ILinkerBaseInfo linkerBaseInfo2 = iRoomLinkMicSyncData.getLinkerBaseInfo();
            if (linkerBaseInfo2 != null && (playModes2 = linkerBaseInfo2.getPlayModes()) != null && playModes2.contains(13L)) {
                z = true;
            } else {
                z = false;
            }
            C666890Pz2 c666890Pz2 = this.i;
            if (c666890Pz2 != null) {
                c666890Pz2.LJI(z);
            }
            if (linkerBaseInfo2 != null && (playModes = linkerBaseInfo2.getPlayModes()) != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = playModes.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf((int) ((Number) it.next()).longValue()));
                }
                if (arrayList.contains(19)) {
                    InteractiveSongContext.x.getClass();
                    C0CID.LJI("19", true, true);
                } else {
                    InteractiveSongContext.x.getClass();
                    C0CID.LJI("", false, false);
                }
                C669330Q7c c669330Q7c2 = this.g;
                if (c669330Q7c2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataMergeCenter");
                    c669330Q7c2 = null;
                }
                C666110Pxm c666110PxmLIZ = C666110Pxm.LIZ(c669330Q7c2.getRoomState(), 0, 0, arrayList, 3);
                C669330Q7c c669330Q7c3 = this.g;
                if (c669330Q7c3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataMergeCenter");
                    c669330Q7c3 = null;
                }
                c669330Q7c3.LJL(c666110PxmLIZ);
            }
        }
        if ((obj instanceof RoomLinkMicSyncData) && (roomLinkMicSyncData = (RoomLinkMicSyncData) obj) != null) {
            linkerBaseInfo = roomLinkMicSyncData.linkerBaseInfo;
        }
        if (((Boolean) this.o.getValue()).booleanValue() && linkerBaseInfo != null && linkerBaseInfo.getScene() == 9) {
            LJJIFFI(linkerBaseInfo.getUiLayout(), this.A, new ParseSeiData(3, 9, linkerBaseInfo.getUiLayout(), null, 0, false, null, 0, 248));
        }
    }

    public final void LJJIFFI(final int i, final int i2, final ParseSeiData parseSeiData) {
        Intrinsics.checkNotNullParameter(parseSeiData, "parseSeiData");
        ReadOnlyProperty readOnlyProperty = C0Q6W.LLLLLJIL;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        if (((C669190Q6o) readOnlyProperty.getValue(null, kPropertyArr[190])).LIZIZ()) {
            Observable<Long> observableTimer = Observable.timer(((C669190Q6o) readOnlyProperty.getValue(null, kPropertyArr[190])).LIZ(), TimeUnit.MILLISECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.p.add(observableTimer.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new Function1<Long, Unit>() { // from class: com.bytedance.android.live.liveinteract.feedv2.widget.LivePreviewMultiLinkCommonWidget$updateUILayoutBySei$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                    this.this$0.LJIJJ(i, i2, parseSeiData);
                    return Unit.INSTANCE;
                }
            }, 79)));
            return;
        }
        LJIJJ(i, i2, parseSeiData);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJ(final int r23, int r24, com.bytedance.android.livesdkapi.model.ParseSeiData r25) {
        /*
            Method dump skipped, instructions count: 871
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.feedv2.widget.LivePreviewMultiLinkCommonWidget.LJIJJ(int, int, com.bytedance.android.livesdkapi.model.ParseSeiData):void");
    }

    public final void LJIILJJIL(C0Q80 configProvider, C0Q92 mobLoggerProvider, boolean z, long j) {
        LiveSeiHelper liveSeiHelper;
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        Intrinsics.checkNotNullParameter(mobLoggerProvider, "mobLoggerProvider");
        configProvider.a8(hashCode(), this.I, "call init", true);
        String str = this.I;
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multiLinkPreviewUseSetting=");
        ReadOnlyProperty readOnlyProperty = C0Q6W.LLLLLIL;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        C0Q80 c0q80 = null;
        sb.append(((Boolean) readOnlyProperty.getValue(null, kPropertyArr[188])).booleanValue());
        sb.append(", tryLoadByRoomSetting=");
        sb.append(((Boolean) C0Q6W.LLLLLJLJLL.getValue(null, kPropertyArr[191])).booleanValue());
        sb.append(",tryLoadByRoomForRadioSetting=");
        sb.append(((Boolean) C0Q6W.LLLLLL.getValue(null, kPropertyArr[192])).booleanValue());
        sb.append(",loadCommonWidgetOptSetting=");
        sb.append(((Boolean) C0Q6W.LLLLLLIL.getValue(null, kPropertyArr[193])).booleanValue());
        sb.append(",livePreviewMultiLinkModeOpt=");
        sb.append(new SSettingKey<Boolean>() { // from class: X.0Q8k
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue());
        configProvider.a8(iHashCode, str, StringBuilderCache.release(sb), false);
        this.e = configProvider;
        this.r = configProvider.getContainerView();
        configProvider.LJJIIJZLJL();
        this.f = configProvider.getMessageHub();
        this.b = configProvider.LJJLIIIJLJLI();
        this.a = configProvider.getRoom();
        C669350Q7e c669350Q7e = this.K;
        this.j = new LiveSeiHelper(c669350Q7e, this.f5857J, c669350Q7e);
        this.n = z;
        MultiScenePreviewStatisticsUtils multiScenePreviewStatisticsUtils = new MultiScenePreviewStatisticsUtils(System.currentTimeMillis());
        this.q = multiScenePreviewStatisticsUtils;
        C0Q80 c0q802 = this.e;
        if (c0q802 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q802 = null;
        }
        IRoom room = c0q802.getRoom();
        C0Q80 c0q803 = this.e;
        if (c0q803 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q803 = null;
        }
        String enterFromMerge = c0q803.getEnterFromMerge();
        C0Q80 c0q804 = this.e;
        if (c0q804 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q804 = null;
        }
        String enterMethod = c0q804.getEnterMethod();
        C0Q80 c0q805 = this.e;
        if (c0q805 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q805 = null;
        }
        multiScenePreviewStatisticsUtils.LIZJ(room, enterFromMerge, enterMethod, c0q805.S6(), j);
        if (this.n) {
            MultiScenePreviewStatisticsUtils multiScenePreviewStatisticsUtils2 = this.q;
            if (multiScenePreviewStatisticsUtils2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("multiScenePreviewStatistics");
                multiScenePreviewStatisticsUtils2 = null;
            }
            IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(multiScenePreviewStatisticsUtils2, "player_first_frame", 0L, 2, null);
        }
        C0Q80 c0q806 = this.e;
        if (c0q806 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q806 = null;
        }
        String str2 = this.I;
        int iHashCode2 = hashCode();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("call initDataMergeCenter， showFrom = ");
        sb2.append(this.b);
        sb2.append(", messageHub = ");
        MessageHub messageHub = this.f;
        if (messageHub == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageHub");
            messageHub = null;
        }
        sb2.append(messageHub);
        sb2.append(", messageHubByOuterProvider");
        C0Q80 c0q807 = this.e;
        if (c0q807 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q807 = null;
        }
        sb2.append(c0q807.getMessageHub());
        c0q806.a8(iHashCode2, str2, StringBuilderCache.release(sb2), false);
        MessageHub messageHub2 = this.f;
        if (messageHub2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageHub");
            messageHub2 = null;
        }
        int i = this.b;
        IRoom iRoom = this.a;
        if (iRoom == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoom");
            iRoom = null;
        }
        this.g = new C669330Q7c(messageHub2, i, iRoom.getVoiceLiveTheme());
        this.h = new C0Q7Y(new InterfaceC669640Q8h() { // from class: X.0Q7t
            @Override // X.InterfaceC669640Q8h
            public final IRoom getRoom() {
                IRoom iRoom2 = this.LIZ.a;
                if (iRoom2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRoom");
                    return null;
                }
                return iRoom2;
            }

            @Override // X.InterfaceC669640Q8h
            public final void LIZIZ() {
                LivePreviewMultiLinkOnlineUserListHandler livePreviewMultiLinkOnlineUserListHandler = this.LIZ.k;
                if (livePreviewMultiLinkOnlineUserListHandler != null && (livePreviewMultiLinkOnlineUserListHandler.c.S6() == 1 || livePreviewMultiLinkOnlineUserListHandler.c.S6() == 9 || (((Boolean) C0Q6W.LLLLLILLIL.getValue(null, C0Q6W.LIZ[189])).booleanValue() && livePreviewMultiLinkOnlineUserListHandler.c.getRoom().isOfficialChannelRoom()))) {
                    livePreviewMultiLinkOnlineUserListHandler.LJIIIIZZ(false);
                }
                InterfaceC669510Q7u interfaceC669510Q7u = this.LIZ.s;
                if (interfaceC669510Q7u != null) {
                    interfaceC669510Q7u.LJLIL();
                }
            }

            @Override // X.InterfaceC669640Q8h
            public final void LIZ(int i2) {
                MultiLinkCommonVideoFeedPreview multiLinkCommonVideoFeedPreview;
                LivePreviewMultiLinkCommonWidget livePreviewMultiLinkCommonWidget = this.LIZ;
                livePreviewMultiLinkCommonWidget.c = i2;
                InterfaceC669510Q7u interfaceC669510Q7u = livePreviewMultiLinkCommonWidget.s;
                if ((interfaceC669510Q7u instanceof MultiLinkCommonVideoFeedPreview) && (multiLinkCommonVideoFeedPreview = (MultiLinkCommonVideoFeedPreview) interfaceC669510Q7u) != null) {
                    multiLinkCommonVideoFeedPreview.LJJIJIL(i2);
                }
            }
        });
        ArrayList arrayList = new ArrayList();
        C0Q7Y c0q7y = this.h;
        Intrinsics.checkNotNull(c0q7y);
        C669330Q7c c669330Q7c = this.g;
        if (c669330Q7c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataMergeCenter");
            c669330Q7c = null;
        }
        c0q7y.LJFF(c669330Q7c);
        arrayList.add(c0q7y);
        C0Q80 c0q808 = this.e;
        if (c0q808 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q808 = null;
        }
        this.k = new LivePreviewMultiLinkOnlineUserListHandler(arrayList, c0q808);
        this.i = new C666890Pz2();
        C666860Pyz c666860Pyz = new C666860Pyz();
        C0Q3T c0q3t = new C0Q3T();
        this.l = new C666870Pz0();
        IRoom iRoom2 = this.a;
        if (iRoom2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoom");
            iRoom2 = null;
        }
        C0Q3S c0q3s = new C0Q3S(iRoom2);
        C669330Q7c c669330Q7c2 = this.g;
        if (c669330Q7c2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataMergeCenter");
            c669330Q7c2 = null;
        }
        C0Q7Y c0q7y2 = this.h;
        Intrinsics.checkNotNull(c0q7y2);
        c669330Q7c2.LIZ(c0q7y2);
        C669330Q7c c669330Q7c3 = this.g;
        if (c669330Q7c3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataMergeCenter");
            c669330Q7c3 = null;
        }
        LivePreviewMultiLinkOnlineUserListHandler livePreviewMultiLinkOnlineUserListHandler = this.k;
        Intrinsics.checkNotNull(livePreviewMultiLinkOnlineUserListHandler);
        C669330Q7c c669330Q7c4 = this.g;
        if (c669330Q7c4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataMergeCenter");
            c669330Q7c4 = null;
        }
        livePreviewMultiLinkOnlineUserListHandler.LJFF(c669330Q7c4);
        c669330Q7c3.LIZ(livePreviewMultiLinkOnlineUserListHandler);
        C669330Q7c c669330Q7c5 = this.g;
        if (c669330Q7c5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataMergeCenter");
            c669330Q7c5 = null;
        }
        C666890Pz2 c666890Pz2 = this.i;
        Intrinsics.checkNotNull(c666890Pz2);
        C669330Q7c c669330Q7c6 = this.g;
        if (c669330Q7c6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataMergeCenter");
            c669330Q7c6 = null;
        }
        c666890Pz2.LJFF(c669330Q7c6);
        c669330Q7c5.LIZ(c666890Pz2);
        C669330Q7c c669330Q7c7 = this.g;
        if (c669330Q7c7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataMergeCenter");
            c669330Q7c7 = null;
        }
        C669330Q7c c669330Q7c8 = this.g;
        if (c669330Q7c8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataMergeCenter");
            c669330Q7c8 = null;
        }
        c666860Pyz.LJFF(c669330Q7c8);
        c669330Q7c7.LIZ(c666860Pyz);
        C669330Q7c c669330Q7c9 = this.g;
        if (c669330Q7c9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataMergeCenter");
            c669330Q7c9 = null;
        }
        C669330Q7c c669330Q7c10 = this.g;
        if (c669330Q7c10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataMergeCenter");
            c669330Q7c10 = null;
        }
        c0q3t.LJFF(c669330Q7c10);
        c669330Q7c9.LIZ(c0q3t);
        C669330Q7c c669330Q7c11 = this.g;
        if (c669330Q7c11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataMergeCenter");
            c669330Q7c11 = null;
        }
        C666870Pz0 c666870Pz0 = this.l;
        Intrinsics.checkNotNull(c666870Pz0);
        C669330Q7c c669330Q7c12 = this.g;
        if (c669330Q7c12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataMergeCenter");
            c669330Q7c12 = null;
        }
        c666870Pz0.LJFF(c669330Q7c12);
        c669330Q7c11.LIZ(c666870Pz0);
        C669330Q7c c669330Q7c13 = this.g;
        if (c669330Q7c13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataMergeCenter");
            c669330Q7c13 = null;
        }
        C669330Q7c c669330Q7c14 = this.g;
        if (c669330Q7c14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataMergeCenter");
            c669330Q7c14 = null;
        }
        c0q3s.LJFF(c669330Q7c14);
        c669330Q7c13.LIZ(c0q3s);
        C669330Q7c c669330Q7c15 = this.g;
        if (c669330Q7c15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataMergeCenter");
            c669330Q7c15 = null;
        }
        Disposable disposableSubscribe = c669330Q7c15.LJ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 162), 79));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.p);
        }
        C0Q80 c0q809 = this.e;
        if (c0q809 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q809 = null;
        }
        String strKc = c0q809.Kc();
        C0Q80 c0q8010 = this.e;
        if (c0q8010 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q8010 = null;
        }
        String str3 = this.I;
        int iHashCode3 = hashCode();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("handleLastAppData lastAppData=");
        sb3.append(strKc);
        c0q8010.a8(iHashCode3, str3, StringBuilderCache.release(sb3), false);
        if (new SSettingKey<Boolean>() { // from class: X.0Ol3
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() && LoaderUtil.INSTANCE.isNotNullOrEmpty(strKc) && (liveSeiHelper = this.j) != null) {
            liveSeiHelper.updateSei(strKc);
        }
        C0Q80 c0q8011 = this.e;
        if (c0q8011 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q8011 = null;
        }
        MessageHub messageHub3 = c0q8011.getMessageHub();
        String key = MessageType.VOICE_LIVE_THEME_MESSAGE.getKey();
        Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
        messageHub3.addMessageListener(key, this);
        C0Q80 c0q8012 = this.e;
        if (c0q8012 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q8012 = null;
        }
        MessageHub messageHub4 = c0q8012.getMessageHub();
        String key2 = MessageType.LINKER.getKey();
        Intrinsics.checkNotNullExpressionValue(key2, "getKey(...)");
        messageHub4.addMessageListener(key2, this);
        C0Q80 c0q8013 = this.e;
        if (c0q8013 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q8013 = null;
        }
        MessageHub messageHub5 = c0q8013.getMessageHub();
        String key3 = MessageType.LINK_MIC.getKey();
        Intrinsics.checkNotNullExpressionValue(key3, "getKey(...)");
        messageHub5.addMessageListener(key3, this);
        C0Q80 c0q8014 = this.e;
        if (c0q8014 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
        } else {
            c0q80 = c0q8014;
        }
        c0q80.getMessageHub().addWRDSListener(MultiPreviewSyncDataType.ROOM_LINK_MIC_SYNC_DATA, this, true);
    }
}
