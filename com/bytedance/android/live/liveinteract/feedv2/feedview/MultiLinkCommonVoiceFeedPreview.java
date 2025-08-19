package com.bytedance.android.live.liveinteract.feedv2.feedview;

import X.AbstractC664820Pvh;
import X.AbstractC665900PxR;
import X.C0BP5;
import X.C0BRU;
import X.C0C3A;
import X.C0C3V;
import X.C0C3W;
import X.C0C5I;
import X.C0C6U;
import X.C0CD0;
import X.C0CI6;
import X.C0CIC;
import X.C0CID;
import X.C0CIO;
import X.C0Q2G;
import X.C0Q35;
import X.C0Q36;
import X.C0Q3B;
import X.C0Q3K;
import X.C0Q3O;
import X.C0Q44;
import X.C0Q6W;
import X.C0Q6X;
import X.C0Q72;
import X.C0Q80;
import X.C0Q8A;
import X.C0Q8P;
import X.C0Q93;
import X.C0Q99;
import X.C0Q9B;
import X.C0Q9F;
import X.C0XNL;
import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C183P;
import X.C183Q;
import X.C2238731Cd2;
import X.C260980A4n;
import X.C302690Bmy;
import X.C307600But;
import X.C311790C3y;
import X.C315230CHe;
import X.C651750Pac;
import X.C662690PsG;
import X.C664310Pus;
import X.C664340Puv;
import X.C664350Puw;
import X.C664400Pv1;
import X.C664430Pv4;
import X.C664440Pv5;
import X.C664550PvG;
import X.C664560PvH;
import X.C664570PvI;
import X.C666000Pxb;
import X.C666080Pxj;
import X.C666190Pxu;
import X.C666200Pxv;
import X.C666250Py0;
import X.C666310Py6;
import X.C666690Pyi;
import X.C666700Pyj;
import X.C666830Pyw;
import X.C666900Pz3;
import X.C667060PzJ;
import X.C668270Q3a;
import X.C668340Q3h;
import X.C668640Q4l;
import X.C668690Q4q;
import X.C668890Q5k;
import X.C668970Q5s;
import X.C669130Q6i;
import X.C669150Q6k;
import X.C669160Q6l;
import X.C669330Q7c;
import X.C669480Q7r;
import X.C669610Q8e;
import X.C670050Q9w;
import X.C670070Q9y;
import X.C670250QAq;
import X.C670840QCx;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1429805bx;
import X.InterfaceC311710C3q;
import X.InterfaceC644870PBa;
import X.InterfaceC664060PuT;
import X.InterfaceC666280Py3;
import X.InterfaceC668160Q2p;
import X.InterfaceC669510Q7u;
import X.InterfaceC669630Q8g;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.graphics.Path;
import android.graphics.drawable.ColorDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.liveinteract.feed.datamerge.FeedViewWindowListHelper;
import com.bytedance.android.live.liveinteract.feedv2.feedview.MultiLinkCommonVoiceFeedPreview;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.interactivesong.panel.InteractiveSongMvManager;
import com.bytedance.android.live.liveinteract.interactivesong.speech.SpeechEffectEvent;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkMicRecyclerView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.audio.VoiceCommonLinkSeatWindowView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.LinkMicRecyclerViewContainer;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkFeedDynamicWidget;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkFeedDynamicWidgetNew;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkerBaseInfo;
import com.bytedance.android.live.liveinteract.pre.VerticalNitaInflate;
import com.bytedance.android.live.liveinteract.radio.RadioDarkMaskView;
import com.bytedance.android.live.liveinteract.view.RadioTextBoardView;
import com.bytedance.android.live.liveinteract.voicechat.subtitle.SubtitleRecyclerView;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.ui.BackgroundLoadCallback;
import com.bytedance.android.live.ui.ClipImageView;
import com.bytedance.android.live.ui.LiveThemeController;
import com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingMVInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatus;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleStyle;
import com.bytedance.android.livesdk.chatroom.model.interact.SubtitleEventType;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.KtvComponentSetting;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.message.model.ILinkmicPlaymodeMessage;
import com.bytedance.android.livesdk.message.model.IRoomTextBgMessage;
import com.bytedance.android.livesdk.model.LiveAudioBgConfig;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.message.IMicrophoneItem;
import com.bytedance.android.livesdkapi.depend.message.IOrderSingInfoV2;
import com.bytedance.android.livesdkapi.depend.message.IOrderSingSyncData;
import com.bytedance.android.livesdkapi.depend.message.IUserMicrophoneItem;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.RoomLinkMicSyncData;
import com.bytedance.android.livesdkapi.depend.message.wrds.MultiPreviewSyncDataType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBasisData;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.livesdkapi.util.IInteractPlayView;
import com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class MultiLinkCommonVoiceFeedPreview extends FrameLayout implements InterfaceC669510Q7u, InterfaceC1429805bx, C0Q2G, ViewModelStoreOwner, InterfaceC668160Q2p {
    public boolean A;
    public C668890Q5k B;
    public ViewModelStore C;
    public C0Q3K C1;
    public ViewModelProvider D;
    public DataCenter E;
    public C0Q8A F;
    public IRoom G;
    public ILinkerBaseInfo H;
    public boolean H0;
    public boolean H1;
    public C0Q9F I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f5853J;
    public boolean K;
    public LinkmicSubtitleSettingStatus L;
    public Boolean L0;
    public LifecycleRegistry L1;
    public final C669480Q7r M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f5854O;
    public HybridCard P;
    public boolean P0;
    public int Q;
    public final C669610Q8e R;
    public final Function1<IOrderSingMVInfo, Unit> S;
    public final CompositeDisposable T;
    public Disposable U;
    public boolean V;
    public Boolean V0;
    public boolean W;
    public int a;
    public int b;
    public Boolean b1;
    public final Integer c;
    public Map<Integer, View> d;
    public C0Q80 e;
    public C0Q8P f;
    public LinkWindowLayoutConfig g;
    public boolean g1;
    public final Map<Integer, LinkWindowLayoutConfig> h;
    public IRenderView i;
    public AbstractC665900PxR j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public IOrderSingSyncData f5855m;
    public IRoomTextBgMessage n;
    public FeedViewWindowListHelper o;
    public FrameLayout p;
    public Boolean p1;
    public InteractiveSongMvManager q;
    public RadioDarkMaskView r;
    public C666690Pyi s;

    /* renamed from: t, reason: collision with root package name */
    public LiveThemeController f5856t;
    public C0Q72 u;
    public boolean u1;
    public final JSONObject v;
    public KtvComponentSetting v1;
    public int w;
    public int x;
    public C0Q3B x1;
    public ClientUIInfo y;
    public boolean y1;
    public boolean z;

    @Override // X.InterfaceC669510Q7u
    public final void LJJZ(String seiString) {
        Intrinsics.checkNotNullParameter(seiString, "seiString");
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJLIL() {
    }

    @Override // X.InterfaceC669510Q7u
    public String getFeedViewName() {
        return "MultiLinkCommonVoiceFeedPreview";
    }

    public int getMicSeatRvViewId() {
        return R.id.owl;
    }

    @Override // X.InterfaceC669510Q7u
    public View getViewCompat() {
        return this;
    }

    @Override // X.C0Q2G
    public final boolean LJI() {
        return this.N;
    }

    public final View getAnimRecyclerView() {
        return this.l;
    }

    public final AbstractC665900PxR getBaseWindowView() {
        return this.j;
    }

    public final C0Q8A getDynamicWidget() {
        return this.F;
    }

    public final DataCenter getFeedDataCenter() {
        return this.E;
    }

    public final ViewModelStore getMViewModelStore() {
        return this.C;
    }

    public final Map<Integer, LinkWindowLayoutConfig> getOriginLayoutConfigMap() {
        return this.h;
    }

    public final View getRecyclerView() {
        return this.k;
    }

    public final boolean getSubtitleIsOpen() {
        return this.N;
    }

    public final ViewModelProvider getViewModelProvider() {
        return this.D;
    }

    private final int getLinkmicSubtitleHeight() {
        int i = C0Q9B.r;
        return C0Q9B.u;
    }

    @Override // X.InterfaceC669510Q7u
    public FrameLayout.LayoutParams getKtvComponentLayoutParams() {
        return new FrameLayout.LayoutParams(-1, -2);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        return LJJJZ();
    }

    private final SubtitleRecyclerView getLinkmicSubtitleRecyclerView() {
        return (SubtitleRecyclerView) LJIIJ(R.id.oxr);
    }

    @Override // X.C0Q2G
    public final boolean LIZ() {
        Boolean bool = this.p1;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // X.C0Q2G
    public final Integer LJ() {
        return Integer.valueOf(LJJII(this.a, this.b));
    }

    @Override // X.C0Q2G
    public final void LJII() {
        this.P0 = false;
        LJJJJZI(-1);
        LJIIZILJ();
    }

    @Override // X.C0Q2G
    public final int LJIIL() {
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.g;
        if (linkWindowLayoutConfig != null) {
            return linkWindowLayoutConfig.LJIIJ();
        }
        return 0;
    }

    @Override // X.C0Q2G
    public final MessageHub LJIILIIL() {
        C0Q80 c0q80 = this.e;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        return c0q80.getMessageHub();
    }

    @Override // X.C0Q2G
    public final IRoom LJIILL() {
        C0Q80 c0q80 = this.e;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        return c0q80.getRoom();
    }

    public final boolean LJJIJL() {
        return getPlayModes().contains(7L);
    }

    public final boolean LJJIZ() {
        return getPlayModes().contains(19L);
    }

    public final ViewModelStore LJJJZ() {
        ViewModelStore viewModelStore = this.C;
        if (viewModelStore == null) {
            return new ViewModelStore();
        }
        return viewModelStore;
    }

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        LifecycleRegistry lifecycleRegistry = this.L1;
        if (lifecycleRegistry == null) {
            return new LifecycleRegistry(this);
        }
        return lifecycleRegistry;
    }

    private final C0CD0 getLayoutConfigRequestExtra() {
        C0Q80 c0q80 = this.e;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        c0q80.LJJLIIIJLJLI();
        return new C0CD0(false);
    }

    private final List<Long> getPlayModes() {
        ILinkerDetail linkerDetail;
        List<Long> playModes;
        List<Long> playModes2;
        ILinkerBaseInfo iLinkerBaseInfo = this.H;
        if (iLinkerBaseInfo == null || (playModes2 = iLinkerBaseInfo.getPlayModes()) == null) {
            IRoom iRoom = this.G;
            if (iRoom == null || (linkerDetail = iRoom.getLinkerDetail()) == null || (playModes = linkerDetail.getPlayModes()) == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return playModes;
        }
        return playModes2;
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJIIIZ() {
        C0Q8A c0q8a;
        if ((this.a == 24 || C0Q6W.LLIIJI()) && (c0q8a = this.F) != null) {
            c0q8a.onPause();
        }
    }

    public final int getDragContainerStubHeight() {
        if (C0Q99.LIZIZ(this.G)) {
            return UtilityKotlinExtentionsKt.LJIIJ(326) + getLinkmicSubtitleHeight();
        }
        return UtilityKotlinExtentionsKt.LJIIJ(326);
    }

    @Override // X.C0Q2G
    public JsonObject getLinkmicSeatListInfo() {
        List<AbstractC664820Pvh> listEmptyList;
        AbstractC665900PxR abstractC665900PxR = this.j;
        if (abstractC665900PxR == null || (listEmptyList = abstractC665900PxR.getDataList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return new C664430Pv4("seat", null, listEmptyList, null, null, null, 118).LIZIZ();
    }

    public final ConstraintLayout getLinkmicSubtitleRootContainer() {
        if (C0Q6X.LIZIZ().getSubtitlePatchLynxEnable()) {
            return (ConstraintLayout) LJIIJ(R.id.oxn);
        }
        return (ConstraintLayout) LJIIJ(R.id.oxp);
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJIJI() {
        if (this.a == 24 || C0Q6W.LLIIJI()) {
            C0Q8A c0q8a = this.F;
            if (c0q8a != null) {
                c0q8a.pe();
            }
            C0Q8A c0q8a2 = this.F;
            if (c0q8a2 != null) {
                c0q8a2.initDataContext();
            }
            C0Q8A c0q8a3 = this.F;
            if (c0q8a3 != null) {
                c0q8a3.onResume();
            }
        }
        InteractiveSongContext.x.getClass();
        if (C0CID.LIZIZ() == null) {
            this.g1 = false;
            LJJIJIL();
            FeedViewWindowListHelper feedViewWindowListHelper = this.o;
            if (feedViewWindowListHelper != null) {
                feedViewWindowListHelper.LJIILLIIL();
            }
        }
    }

    public final boolean LJJIFFI() {
        C0Q80 c0q80 = this.e;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        if (!C666900Pz3.LIZ(c0q80.LJJLIIIJLJLI()) || !C669130Q6i.LIZLLL(false) || !C669130Q6i.LIZIZ(Integer.valueOf(this.a))) {
            return false;
        }
        return true;
    }

    public final void LJJIIJZLJL() {
        Path path;
        if (this.a == 16) {
            if (Intrinsics.areEqual(this.L0, Boolean.TRUE)) {
                Path path2 = new Path();
                C666690Pyi c666690Pyi = this.s;
                if (c666690Pyi != null) {
                    path = c666690Pyi.LIZ(0.0f, 0.0f, C651750Pac.LIZ(16));
                } else {
                    path = new Path();
                }
                path2.addPath(path);
                C0Q72 c0q72 = this.u;
                if (c0q72 != null) {
                    c0q72.LJII(path2);
                    return;
                }
                return;
            }
            C0Q72 c0q722 = this.u;
            if (c0q722 == null) {
                return;
            }
            c0q722.LJII(new Path());
        }
    }

    public final boolean LJJIJLIJ() {
        InteractiveSongContext interactiveSongContextLIZIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        if (!C302690Bmy.LJI(this.G) || this.w != 27) {
            return false;
        }
        InteractiveSongContext.x.getClass();
        if (!C0CID.LJFF() || (interactiveSongContextLIZIZ = C0CID.LIZIZ()) == null || (interfaceC1162204ZtFl1 = interactiveSongContextLIZIZ.fl1()) == null || !interfaceC1162204ZtFl1.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    public final void LJJJJJL() {
        if (this.a == 24 || C0Q6W.LLIIJI()) {
            if (this.L1 == null) {
                this.L1 = new LifecycleRegistry(this);
            }
            if (this.C == null) {
                this.C = new ViewModelStore();
            }
            if (this.D == null) {
                this.D = new ViewModelProvider(this);
            }
            if (this.E == null) {
                this.E = DataCenter.create(this.D, this);
            }
        }
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJZZI() {
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.g;
        if (linkWindowLayoutConfig != null) {
            C0Q8P c0q8p = this.f;
            C0Q8P c0q8p2 = null;
            if (c0q8p == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configInnerProvider");
                c0q8p = null;
            }
            int iLJIJJLI = c0q8p.LJIJJLI();
            C0Q8P c0q8p3 = this.f;
            if (c0q8p3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configInnerProvider");
            } else {
                c0q8p2 = c0q8p3;
            }
            LJIJ(linkWindowLayoutConfig, iLJIJJLI, c0q8p2.getContainerHeight());
        }
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJLJI() {
        C664350Puw linkSeatAbilityProvider;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        AbstractC665900PxR abstractC665900PxR;
        this.A = false;
        C668270Q3a.LIZ("MultiLinkCommonVideoFeedPreview", "recoverLinkSeatWindowView");
        FeedViewWindowListHelper feedViewWindowListHelper = this.o;
        if (feedViewWindowListHelper != null) {
            feedViewWindowListHelper.LJIILLIIL();
        }
        FeedViewWindowListHelper feedViewWindowListHelper2 = this.o;
        if (feedViewWindowListHelper2 != null && (behaviorSubject = feedViewWindowListHelper2.LJ) != null && (value = behaviorSubject.getValue()) != null && (abstractC665900PxR = this.j) != null) {
            abstractC665900PxR.g2(value);
        }
        AbstractC665900PxR abstractC665900PxR2 = this.j;
        if ((abstractC665900PxR2 instanceof InterfaceC664060PuT) && abstractC665900PxR2 != null && abstractC665900PxR2 != null && (linkSeatAbilityProvider = abstractC665900PxR2.getLinkSeatAbilityProvider()) != null) {
            linkSeatAbilityProvider.LIZIZ(abstractC665900PxR2);
        }
    }

    public HashMap<String, Object> getChatRoomEnterRoomExtraParam() {
        HashMap<String, Object> map = new HashMap<>();
        if (((Boolean) C0Q6W.Q2.getValue(null, C0Q6W.LIZ[430])).booleanValue() && this.f5854O && !LJJIJLIJ()) {
            map.put("is_subtitle_stage_showing", Boolean.valueOf(this.f5854O));
        }
        return map;
    }

    private final int getContainerHeight() {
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

    private final int getContainerWidth() {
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

    private final Pair<Integer, Integer> getLivePlayerVideoSize() {
        ILivePlayerClient client;
        IRoomEventHub eventHub;
        MutableLiveData<Pair<Integer, Integer>> videoSizeChanged;
        Pair<Integer, Integer> value;
        C0Q80 c0q80 = this.e;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        LivePlayerView livePlayerView = c0q80.getLivePlayerView();
        if (livePlayerView != null && (client = livePlayerView.getClient()) != null && (eventHub = client.getEventHub()) != null && (videoSizeChanged = eventHub.getVideoSizeChanged()) != null && (value = videoSizeChanged.getValue()) != null) {
            return new Pair<>(value.getFirst(), value.getSecond());
        }
        return new Pair<>(0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ() {
        /*
            r15 = this;
            X.0CCt r0 = X.C314080CCt.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r12 = 0
            if (r0 == 0) goto L7e
            X.0Q80 r0 = r15.e
            if (r0 != 0) goto L19
            java.lang.String r0 = "configOuterProvider"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r12
        L19:
            int r0 = r0.LJJLIIIJLJLI()
            boolean r0 = X.C670250QAq.LJ(r0)
            if (r0 == 0) goto L7e
            boolean r0 = X.C1503405np.LIZJ()
            if (r0 == 0) goto L7e
            r7 = 0
        L2a:
            com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig r0 = r15.g
            if (r0 == 0) goto L7d
            X.0Q4y r3 = new X.0Q4y
            int r4 = r0.LJIJJ()
            r5 = 0
            r6 = 0
            X.0CD0 r10 = r15.getLayoutConfigRequestExtra()
            kotlin.Triple r11 = new kotlin.Triple
            X.0Q8P r0 = r15.f
            java.lang.String r1 = "configInnerProvider"
            if (r0 != 0) goto L46
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r12
        L46:
            int r0 = r0.LJIJJLI()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            X.0Q8P r0 = r15.f
            if (r0 != 0) goto L56
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r12
        L56:
            int r0 = r0.getContainerHeight()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = ""
            r11.<init>(r2, r1, r0)
            com.bytedance.android.livesdkapi.depend.message.ClientUIInfo r0 = r15.y
            if (r0 == 0) goto L6b
            java.util.List r12 = r0.getUiFeatureList()
        L6b:
            r14 = 566(0x236, float:7.93E-43)
            r8 = r5
            r9 = r5
            r13 = r6
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            X.0QCx r0 = X.C668690Q4q.LIZ
            X.0Q83 r0 = new X.0Q83
            r0.<init>()
            X.C668690Q4q.LJIIJ(r3, r0)
        L7d:
            return
        L7e:
            r7 = 1
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.feedv2.feedview.MultiLinkCommonVoiceFeedPreview.LJIIZILJ():void");
    }

    public final void LJJJJL() {
        C0Q80 c0q80 = this.e;
        C0Q80 c0q802 = null;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        MessageHub messageHub = c0q80.getMessageHub();
        if (messageHub != null) {
            messageHub.removeMessageListener(MessageType.LINK_MIC_PLAYMODE.getIntType(), this.R);
        }
        C0Q80 c0q803 = this.e;
        if (c0q803 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q803 = null;
        }
        MessageHub messageHub2 = c0q803.getMessageHub();
        if (messageHub2 != null) {
            messageHub2.removeWRDSListener(MultiPreviewSyncDataType.ORDER_SING_SYNC_DATA, this.M);
        }
        C0Q80 c0q804 = this.e;
        if (c0q804 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
        } else {
            c0q802 = c0q804;
        }
        MessageHub messageHub3 = c0q802.getMessageHub();
        if (messageHub3 != null) {
            messageHub3.removeWRDSListener(MultiPreviewSyncDataType.ROOM_LINK_MIC_SYNC_DATA, this.M);
        }
    }

    public final void LJJJLIIL() {
        boolean ktvComponentLyricsViewShowStatus;
        boolean z;
        IKtvComponentFeedView iKtvComponentFeedView;
        IKtvComponentFeedView iKtvComponentFeedView2;
        if (!C0Q6X.LIZIZ().LIZIZ()) {
            return;
        }
        C0Q80 c0q80 = this.e;
        C0Q80 c0q802 = null;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        InterfaceC311710C3q interfaceC311710C3qZ5 = c0q80.z5();
        if (interfaceC311710C3qZ5 != null && (iKtvComponentFeedView2 = ((C670050Q9w) interfaceC311710C3qZ5).LIZ) != null) {
            ktvComponentLyricsViewShowStatus = iKtvComponentFeedView2.getKtvComponentLyricsViewShowStatus();
        } else {
            ktvComponentLyricsViewShowStatus = true;
        }
        boolean z2 = false;
        if (this.N) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = this.v1.e;
        if (z && this.f5854O && z3) {
            z2 = true;
        }
        boolean z4 = true ^ z2;
        if (ktvComponentLyricsViewShowStatus != z4) {
            C0Q80 c0q803 = this.e;
            if (c0q803 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            } else {
                c0q802 = c0q803;
            }
            InterfaceC311710C3q interfaceC311710C3qZ52 = c0q802.z5();
            if (interfaceC311710C3qZ52 != null && (iKtvComponentFeedView = ((C670050Q9w) interfaceC311710C3qZ52).LIZ) != null) {
                iKtvComponentFeedView.updateKtvComponentLyricsViewShowStatus(z4);
            }
        }
    }

    @Override // X.InterfaceC669510Q7u
    public HashMap<String, Object> getLinkSeatReuseUIProperty() {
        int iLJIJJ;
        LinkMicRecyclerView recyclerView;
        C664400Pv1 multiAdapterWrapper;
        HashMap<String, Object> map = new HashMap<>();
        if (C668970Q5s.LJJJJ().LJFF()) {
            LinkWindowLayoutConfig linkWindowLayoutConfig = this.g;
            if (linkWindowLayoutConfig != null) {
                iLJIJJ = linkWindowLayoutConfig.LJIJJ();
            } else {
                iLJIJJ = 0;
            }
            if (!C668970Q5s.LJJJJ().LIZIZ().contains(String.valueOf(iLJIJJ)) && (!C668970Q5s.LJJJJ().LIZ() || !LJJIJL() || this.W)) {
                AbstractC665900PxR abstractC665900PxR = this.j;
                C664350Puw linkSeatAbilityProvider = null;
                if (abstractC665900PxR != null) {
                    recyclerView = abstractC665900PxR.getRecyclerView();
                } else {
                    recyclerView = null;
                }
                Intrinsics.checkNotNull(recyclerView, "null cannot be cast to non-null type kotlin.Any");
                map.put("recyclerview", recyclerView);
                AbstractC665900PxR abstractC665900PxR2 = this.j;
                if (abstractC665900PxR2 != null) {
                    multiAdapterWrapper = abstractC665900PxR2.getMultiAdapterWrapper();
                } else {
                    multiAdapterWrapper = null;
                }
                Intrinsics.checkNotNull(multiAdapterWrapper, "null cannot be cast to non-null type kotlin.Any");
                map.put("adapterWrapper", multiAdapterWrapper);
                AbstractC665900PxR abstractC665900PxR3 = this.j;
                if (abstractC665900PxR3 != null) {
                    linkSeatAbilityProvider = abstractC665900PxR3.getLinkSeatAbilityProvider();
                }
                Intrinsics.checkNotNull(linkSeatAbilityProvider, "null cannot be cast to non-null type kotlin.Any");
                map.put("abilityProvider", linkSeatAbilityProvider);
                this.A = true;
                return map;
            }
        }
        return map;
    }

    public final void LJIILJJIL() {
        C0Q80 c0q80 = this.e;
        C0Q8P c0q8p = null;
        C0Q80 c0q802 = null;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        if (C670250QAq.LJ(c0q80.LJJLIIIJLJLI())) {
            C0Q80 c0q803 = this.e;
            if (c0q803 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q803 = null;
            }
            InterfaceC669630Q8g interfaceC669630Q8gLJJIIJZLJL = c0q803.LJJIIJZLJL();
            C0Q80 c0q804 = this.e;
            if (c0q804 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q804 = null;
            }
            C670250QAq.LIZ(interfaceC669630Q8gLJJIIJZLJL, c0q804.getContext(), this.G);
            IRenderView iRenderView = this.i;
            C0Q8P c0q8p2 = this.f;
            if (c0q8p2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configInnerProvider");
                c0q8p2 = null;
            }
            IInteractPlayView iInteractPlayViewLJFF = c0q8p2.LJFF();
            int i = this.b;
            int i2 = this.a;
            JSONObject jSONObject = this.v;
            C0Q80 c0q805 = this.e;
            if (c0q805 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q805 = null;
            }
            int iLJJLIIIJLJLI = c0q805.LJJLIIIJLJLI();
            C0Q80 c0q806 = this.e;
            if (c0q806 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            } else {
                c0q802 = c0q806;
            }
            C670250QAq.LJIIIIZZ(iRenderView, iInteractPlayViewLJFF, i, i2, jSONObject, iLJJLIIIJLJLI, c0q802.getContext(), this.G, null);
            return;
        }
        C0Q80 c0q807 = this.e;
        if (c0q807 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q807 = null;
        }
        C670250QAq.LIZIZ(c0q807.LJJIIJZLJL());
        int containerWidth = getContainerWidth();
        int containerHeight = getContainerHeight();
        C0Q80 c0q808 = this.e;
        if (c0q808 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q808 = null;
        }
        int iLJJLIIIJLJLI2 = c0q808.LJJLIIIJLJLI();
        int i3 = this.b;
        int i4 = this.a;
        C0Q80 c0q809 = this.e;
        if (c0q809 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q809 = null;
        }
        Context context = c0q809.getContext();
        IRenderView iRenderView2 = this.i;
        C0Q8P c0q8p3 = this.f;
        if (c0q8p3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configInnerProvider");
        } else {
            c0q8p = c0q8p3;
        }
        C670250QAq.LJIIIZ(containerWidth, containerHeight, iLJJLIIIJLJLI2, i3, i4, context, iRenderView2, c0q8p.LJFF(), this.G, this.v, null, this.y);
    }

    public final void LJJIIJ() {
        List<AbstractC664820Pvh> value;
        AbstractC664820Pvh abstractC664820Pvh;
        C664570PvI c664570PvI;
        LinkMicRecyclerView recyclerView;
        AbstractC664820Pvh abstractC664820Pvh2;
        C664560PvH c664560PvH;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        InterfaceC1162204Zt<String> interfaceC1162204ZtHl1;
        if (!C668970Q5s.LJJLI().LIZLLL()) {
            return;
        }
        C0CID c0cid = InteractiveSongContext.x;
        c0cid.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null && (interfaceC1162204ZtHl1 = interactiveSongContextLIZIZ.hl1()) != null) {
            interfaceC1162204ZtHl1.getValue();
        }
        FeedViewWindowListHelper feedViewWindowListHelper = this.o;
        C0CI6 c0ci6 = null;
        if (feedViewWindowListHelper != null && (behaviorSubject = feedViewWindowListHelper.LJ) != null) {
            value = behaviorSubject.getValue();
        } else {
            value = null;
        }
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.g;
        if (linkWindowLayoutConfig != null && linkWindowLayoutConfig.LJIJJ() == 30) {
            if (value != null) {
                abstractC664820Pvh2 = (AbstractC664820Pvh) CollectionsKt___CollectionsKt.firstOrNull((List) value);
            } else {
                abstractC664820Pvh2 = null;
            }
            if ((abstractC664820Pvh2 instanceof C664560PvH) && (c664560PvH = (C664560PvH) abstractC664820Pvh2) != null) {
                c0ci6 = c664560PvH.LJIILLIIL;
            }
        } else {
            if (value != null) {
                abstractC664820Pvh = (AbstractC664820Pvh) CollectionsKt___CollectionsKt.firstOrNull((List) value);
            } else {
                abstractC664820Pvh = null;
            }
            if ((abstractC664820Pvh instanceof C664570PvI) && (c664570PvI = (C664570PvI) abstractC664820Pvh) != null) {
                c0ci6 = c664570PvI.LJIILLIIL;
            }
        }
        if (C0CID.LJ(this.G, Integer.valueOf(this.a)) && C0CID.LIZLLL(c0cid, c0ci6, this.a, false, 4)) {
            if (!this.P0 && this.s != null) {
                this.P0 = true;
                AbstractC665900PxR abstractC665900PxR = this.j;
                if (abstractC665900PxR != null && (recyclerView = abstractC665900PxR.getRecyclerView()) != null) {
                    TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0Q8n
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJJJJZI(0);
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        if (!this.P0) {
            return;
        }
        this.P0 = false;
        LJJJJZI(-1);
    }

    public final void LJJIJIL() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        Observable<Boolean> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKl1;
        Pair pairLIZ = C183P.LIZ(MultiLinkCommonVoiceFeedPreview$initOrderSongContext$pair$1.INSTANCE);
        InteractiveSongContext interactiveSongContext = (InteractiveSongContext) pairLIZ.getFirst();
        interactiveSongContext.il1().LIZLLL(Boolean.TRUE);
        C183Q.LIZ("InteractiveSongFeedContext", interactiveSongContext);
        this.U = (Disposable) pairLIZ.getSecond();
        Boolean bool = this.V0;
        if (bool != null && bool.booleanValue()) {
            bool.booleanValue();
            InteractiveSongContext.x.getClass();
            C0CID.LJI("19", true, true);
        }
        Boolean bool2 = this.b1;
        if (bool2 != null) {
            interactiveSongContext.fl1().setValue(Boolean.valueOf(bool2.booleanValue()));
        }
        Boolean bool3 = this.L0;
        if (bool3 != null) {
            boolean zBooleanValue = bool3.booleanValue();
            InteractiveSongContext.x.getClass();
            InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ != null && (interfaceC1162204ZtKl1 = interactiveSongContextLIZIZ.kl1()) != null) {
                interfaceC1162204ZtKl1.setValue(Boolean.valueOf(zBooleanValue));
            }
        }
        if (!this.g1) {
            this.g1 = true;
            InteractiveSongContext.x.getClass();
            InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ2 != null && (interfaceC1162204ZtFl1 = interactiveSongContextLIZIZ2.fl1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtFl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 156), 76))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.T);
            }
            InteractiveSongContext interactiveSongContextLIZIZ3 = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ3 != null && (interfaceC1162204ZtJl1 = interactiveSongContextLIZIZ3.jl1()) != null && (observableOnValueChanged = interfaceC1162204ZtJl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 157), 76))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.T);
            }
        }
        LJJIIJ();
        LJJIIJZLJL();
    }

    @Override // X.C0Q2G
    public JsonObject getLinkmicAreaFrameInfo() {
        LinkMicRecyclerView recyclerView;
        int iLJIJJ;
        List<Integer> list;
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.g;
        if (linkWindowLayoutConfig != null) {
            boolean z = C668340Q3h.LIZ;
            Integer numValueOf = Integer.valueOf(linkWindowLayoutConfig.LJIJJ());
            C0Q80 c0q80 = this.e;
            if (c0q80 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q80 = null;
            }
            int iLJJLIIIJLJLI = c0q80.LJJLIIIJLJLI();
            C0Q80 c0q802 = this.e;
            if (c0q802 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q802 = null;
            }
            if (C668340Q3h.LJIIIIZZ(numValueOf, iLJJLIIIJLJLI, c0q802.getRoom())) {
                Pair<Integer, Integer> pairLJJIII = LJJIII(linkWindowLayoutConfig.LJIILIIL(), linkWindowLayoutConfig.LJIJJ(), getContainerWidth(), getContainerHeight());
                C666080Pxj c666080PxjLIZ = C666200Pxv.LIZ(linkWindowLayoutConfig, pairLJJIII.getFirst().intValue(), pairLJJIII.getSecond().intValue());
                List<Integer> list2 = linkWindowLayoutConfig.LJIILLIIL;
                if (list2 != null) {
                    c666080PxjLIZ.LIZIZ = list2;
                }
                return C666200Pxv.LJI(c666080PxjLIZ);
            }
        }
        AbstractC665900PxR abstractC665900PxR = this.j;
        if (abstractC665900PxR == null || (recyclerView = abstractC665900PxR.getRecyclerView()) == null) {
            return null;
        }
        int i = 0;
        if (linkWindowLayoutConfig != null) {
            iLJIJJ = linkWindowLayoutConfig.LJIJJ();
        } else {
            iLJIJJ = 0;
        }
        C666080Pxj c666080PxjLJ = C666200Pxv.LJ(recyclerView, iLJIJJ);
        C666190Pxu c666190Pxu = c666080PxjLJ.LIZJ;
        if (linkWindowLayoutConfig != null) {
            i = linkWindowLayoutConfig.LJIILIIL;
        }
        c666190Pxu.LJ = i;
        if (linkWindowLayoutConfig != null && (list = linkWindowLayoutConfig.LJIILLIIL) != null) {
            c666080PxjLJ.LIZIZ = list;
        }
        return C666200Pxv.LJI(c666080PxjLJ);
    }

    @Override // X.InterfaceC669510Q7u
    public final void onViewHolderUnSelected() {
        ViewGroup.LayoutParams layoutParams;
        Lifecycle.State currentState;
        LifecycleRegistry lifecycleRegistry;
        RelativeLayout.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        FrameLayout.LayoutParams layoutParams3;
        C0Q80 c0q80 = this.e;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        c0q80.a8(hashCode(), "MultiLinkCommonVoiceFeedPreview", "onViewHolderUnSelected", false);
        C0Q80 c0q802 = this.e;
        if (c0q802 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q802 = null;
        }
        InterfaceC669630Q8g interfaceC669630Q8gLJJIIJZLJL = c0q802.LJJIIJZLJL();
        if (interfaceC669630Q8gLJJIIJZLJL != null) {
            layoutParams = interfaceC669630Q8gLJJIIJZLJL.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams3 = (FrameLayout.LayoutParams) layoutParams) != null) {
            layoutParams3.topMargin = 0;
        }
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = 0;
        }
        if ((layoutParams instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams) != null) {
            layoutParams2.topMargin = 0;
        }
        if (this.a == 24 || C0Q6W.LLIIJI()) {
            C0Q8A c0q8a = this.F;
            if (c0q8a != null) {
                c0q8a.i2("audiochat_stage");
            }
            if (!C669150Q6k.LIZ.getValue().booleanValue()) {
                C0Q8A c0q8a2 = this.F;
                if (c0q8a2 != null) {
                    c0q8a2.onDestroy();
                }
                LifecycleRegistry lifecycleRegistry2 = this.L1;
                if (lifecycleRegistry2 != null && (currentState = lifecycleRegistry2.getCurrentState()) != null && currentState.isAtLeast(Lifecycle.State.CREATED) && (lifecycleRegistry = this.L1) != null) {
                    lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
                }
                this.L1 = null;
                ViewModelStore viewModelStore = this.C;
                if (viewModelStore != null) {
                    viewModelStore.clear();
                }
                this.C = null;
                this.D = null;
                this.E = null;
            }
        }
        this.H0 = false;
        this.A = false;
    }

    @Override // X.InterfaceC669510Q7u
    public final void release() {
        Lifecycle.State currentState;
        LifecycleRegistry lifecycleRegistry;
        C0Q80 c0q80 = this.e;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        c0q80.a8(hashCode(), "MultiLinkCommonVoiceFeedPreview", "call release", true);
        Disposable disposable = this.U;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.T.clear();
        LJJJJL();
        UtilityKotlinExtentionsKt.LJIJI(getLinkmicSubtitleRootContainer());
        C0Q9F c0q9f = this.I;
        if (c0q9f != null) {
            c0q9f.LIZ();
        }
        HybridCard hybridCard = this.P;
        if (hybridCard != null) {
            hybridCard.release();
            ViewGroup viewGroup = (ViewGroup) LJIIJ(R.id.oxn);
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.P);
            }
            this.P = null;
        }
        C0Q3K c0q3k = this.C1;
        if (c0q3k != null) {
            c0q3k.LJIIIZ = false;
            c0q3k.LJIIJ = false;
            c0q3k.LJII("destroy");
        }
        UtilityKotlinExtentionsKt.LJIJI(getLinkmicSubtitleRootContainer());
        this.u = null;
        if (this.H0) {
            onViewHolderUnSelected();
        }
        if (C669150Q6k.LIZ.getValue().booleanValue()) {
            C0Q8A c0q8a = this.F;
            if (c0q8a != null) {
                c0q8a.onDestroy();
            }
            this.F = null;
            LifecycleRegistry lifecycleRegistry2 = this.L1;
            if (lifecycleRegistry2 != null && (currentState = lifecycleRegistry2.getCurrentState()) != null && currentState.isAtLeast(Lifecycle.State.CREATED) && (lifecycleRegistry = this.L1) != null) {
                lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
            }
            this.L1 = null;
            ViewModelStore viewModelStore = this.C;
            if (viewModelStore != null) {
                viewModelStore.clear();
            }
            this.C = null;
            this.D = null;
            this.E = null;
        }
    }

    @Override // X.InterfaceC669510Q7u
    public final void LIZIZ() {
        DataCenter dataCenter;
        C0Q80 c0q80 = this.e;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        c0q80.a8(hashCode(), "MultiLinkCommonVoiceFeedPreview", "onViewHolderSelected", false);
        if (this.a == 24 || C0Q6W.LLIIJI()) {
            LJJJJJL();
            AbstractC665900PxR abstractC665900PxR = this.j;
            if (abstractC665900PxR != null && (dataCenter = this.E) != null) {
                abstractC665900PxR.r = dataCenter;
            }
            if (!C669160Q6l.LIZ.getValue().booleanValue()) {
                LJJIJ();
                LinkWindowLayoutConfig linkWindowLayoutConfig = this.g;
                if (linkWindowLayoutConfig != null) {
                    LJJJJIZL(null, linkWindowLayoutConfig);
                }
                C0Q8A c0q8a = this.F;
                if (c0q8a != null) {
                    c0q8a.LIZIZ();
                }
                LifecycleRegistry lifecycleRegistry = this.L1;
                if (lifecycleRegistry != null) {
                    lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
                }
            }
        }
        if (!this.V && (LJJIZ() || LJJIJL())) {
            this.V = true;
            LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
            IRoom iRoom = this.G;
            Intrinsics.checkNotNull(iRoom);
            Single<C12M5<IPlayModeInfoResponse>> singleFetchPlayModeInfo = linkApi.fetchPlayModeInfo(iRoom.getId(), true);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.T.add(singleFetchPlayModeInfo.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 149), 76), new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 150), 76)));
        }
        LinkApi linkApi2 = (LinkApi) LiveClient.get().getService(LinkApi.class);
        IRoom iRoom2 = this.G;
        Intrinsics.checkNotNull(iRoom2);
        Observable<C12M5<KtvComponentSetting>> audienceSingEnableSetting = linkApi2.getAudienceSingEnableSetting(iRoom2.getId());
        C1637570sbg c1637570sbg2 = RxUtil.LIZ;
        Disposable disposableSubscribe = audienceSingEnableSetting.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 148), 76), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(51), 76));
        if (disposableSubscribe != null) {
            this.T.add(disposableSubscribe);
        }
        this.H0 = true;
        LJJJLZIJ(this.g);
    }

    public final void LJJIJ() {
        C0Q8A multiLinkFeedDynamicWidget;
        C0Q8P c0q8p = null;
        if (!C0Q44.LIZ.getValue().booleanValue()) {
            C0Q80 c0q80 = this.e;
            if (c0q80 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q80 = null;
            }
            if (!C670250QAq.LJ(c0q80.LJJLIIIJLJLI())) {
                return;
            }
        }
        if (!C669150Q6k.LIZ.getValue().booleanValue() || this.F == null) {
            if (C307600But.LIZ.getValue().booleanValue()) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DataCenter dataCenter = this.E;
                Intrinsics.checkNotNull(dataCenter);
                C0Q80 c0q802 = this.e;
                if (c0q802 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                    c0q802 = null;
                }
                int iLJJLIIIJLJLI = c0q802.LJJLIIIJLJLI();
                C0Q8P c0q8p2 = this.f;
                if (c0q8p2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("configInnerProvider");
                    c0q8p2 = null;
                }
                C669330Q7c c669330Q7cLIZ = c0q8p2.LIZ();
                C0Q80 c0q803 = this.e;
                if (c0q803 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                    c0q803 = null;
                }
                multiLinkFeedDynamicWidget = new MultiLinkFeedDynamicWidgetNew(this, context, dataCenter, this, this, iLJJLIIIJLJLI, c669330Q7cLIZ, c0q803.getEnterFromMerge());
            } else {
                Context context2 = getContext();
                DataCenter dataCenter2 = this.E;
                Intrinsics.checkNotNull(dataCenter2);
                C0Q80 c0q804 = this.e;
                if (c0q804 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                    c0q804 = null;
                }
                int iLJJLIIIJLJLI2 = c0q804.LJJLIIIJLJLI();
                C0Q8P c0q8p3 = this.f;
                if (c0q8p3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("configInnerProvider");
                    c0q8p3 = null;
                }
                C669330Q7c c669330Q7cLIZ2 = c0q8p3.LIZ();
                C0Q80 c0q805 = this.e;
                if (c0q805 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                    c0q805 = null;
                }
                multiLinkFeedDynamicWidget = new MultiLinkFeedDynamicWidget(this, context2, dataCenter2, this, this, iLJJLIIIJLJLI2, c669330Q7cLIZ2, c0q805.getEnterFromMerge());
            }
            this.F = multiLinkFeedDynamicWidget;
            C0Q8P c0q8p4 = this.f;
            if (c0q8p4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configInnerProvider");
            } else {
                c0q8p = c0q8p4;
            }
            multiLinkFeedDynamicWidget.E8(c0q8p.LIZIZ());
        }
        C0Q8A c0q8a = this.F;
        if (c0q8a != null) {
            c0q8a.he(this.o);
        }
        IRoom iRoom = this.G;
        if (iRoom != null) {
            C0Q8A c0q8a2 = this.F;
            if (c0q8a2 != null) {
                c0q8a2.updateRoom(iRoom);
            }
            LJJJJI(iRoom);
        }
        if (C669130Q6i.LIZIZ(Integer.valueOf(this.w))) {
            C0Q3K c0q3k = this.C1;
            boolean z = false;
            if (c0q3k != null && c0q3k.LJIIIIZZ.get()) {
                z = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[sendRadioStageStateToLynx] state:");
            sb.append(z);
            ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb));
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("state", Boolean.valueOf(z));
            C664430Pv4 c664430Pv4 = new C664430Pv4("radio_stage_state", null, null, null, jsonObject, null, 94);
            C0Q8A c0q8a3 = this.F;
            if (c0q8a3 != null) {
                c0q8a3.te(c664430Pv4);
            }
        }
    }

    public final void setAnimRecyclerView(View view) {
        this.l = view;
    }

    public final void setBaseWindowView(AbstractC665900PxR abstractC665900PxR) {
        this.j = abstractC665900PxR;
    }

    public final void setDynamicWidget(C0Q8A c0q8a) {
        this.F = c0q8a;
    }

    public final void setFeedDataCenter(DataCenter dataCenter) {
        this.E = dataCenter;
    }

    public final void setMViewModelStore(ViewModelStore viewModelStore) {
        this.C = viewModelStore;
    }

    public final void setRecyclerView(View view) {
        this.k = view;
    }

    public final void setSubtitleIsOpen(boolean z) {
        this.N = z;
    }

    public final void setViewModelProvider(ViewModelProvider viewModelProvider) {
        this.D = viewModelProvider;
    }

    @Override // X.C0Q2G
    public final void LJFF(int i) {
        if (i == 0) {
            return;
        }
        LJIIZILJ();
    }

    @Override // X.InterfaceC668160Q2p
    public final void LIZLLL(boolean z) {
        this.f5854O = z;
        if (z) {
            HybridCard hybridCard = this.P;
            if (hybridCard != null) {
                hybridCard.release();
                ViewGroup viewGroup = (ViewGroup) LJIIJ(R.id.oxn);
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.P);
                }
                this.P = null;
            }
            UtilityKotlinExtentionsKt.LJIJI(getLinkmicSubtitleRootContainer());
            C0Q9F c0q9f = this.I;
            if (c0q9f != null) {
                c0q9f.LIZ();
            }
        }
        LJJJLIIL();
    }

    public final View LJIIJ(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.d.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.d.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LJJ(IOrderSingSyncData iOrderSingSyncData) {
        IVoiceLiveTheme voiceLiveTheme;
        IVoiceLiveTheme voiceLiveTheme2;
        if (iOrderSingSyncData != null && iOrderSingSyncData.getMvInfo() != null) {
            LJJJJJ(iOrderSingSyncData.getMvInfo(), false);
            IRoom iRoom = this.G;
            if (iRoom != null && (voiceLiveTheme2 = iRoom.getVoiceLiveTheme()) != null) {
                this.u1 = false;
                LiveThemeController liveThemeController = this.f5856t;
                if (liveThemeController != null) {
                    liveThemeController.unload(voiceLiveTheme2);
                    return;
                }
                return;
            }
            return;
        }
        IRoom iRoom2 = this.G;
        if (iRoom2 != null && (voiceLiveTheme = iRoom2.getVoiceLiveTheme()) != null) {
            this.u1 = true;
            LiveThemeController liveThemeController2 = this.f5856t;
            if (liveThemeController2 != null) {
                liveThemeController2.load(voiceLiveTheme);
            }
        }
        InteractiveSongMvManager interactiveSongMvManager = this.q;
        if (interactiveSongMvManager == null) {
            return;
        }
        interactiveSongMvManager.LIZIZ();
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJJJ(String sei) throws JSONException {
        JSONObject jSONObject;
        InteractiveSongMvManager interactiveSongMvManager;
        InteractiveSongMvManager interactiveSongMvManager2;
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "audio_mv_sei", false, 2, (Object) null)) {
            Object obj = new JSONObject(sei).get("audio_mv_sei");
            if ((obj instanceof JSONObject) && (jSONObject = (JSONObject) obj) != null && (interactiveSongMvManager = this.q) != null && interactiveSongMvManager.LJII(this.S, jSONObject) && (interactiveSongMvManager2 = this.q) != null) {
                interactiveSongMvManager2.LJ(true, false);
            }
        }
    }

    public final void LJJJJI(IRoom iRoom) {
        JsonObject jsonObject;
        IVoiceLiveTheme voiceLiveTheme;
        if (iRoom == null || (voiceLiveTheme = iRoom.getVoiceLiveTheme()) == null || (jsonObject = GsonProtectorUtils.toJsonTree(GsonHelper.get(), voiceLiveTheme).getAsJsonObject()) == null) {
            jsonObject = new JsonObject();
        }
        C0Q8A c0q8a = this.F;
        if (c0q8a != null) {
            c0q8a.X3("seat", jsonObject, "bg_theme", false);
        }
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJJJLI(JSONObject sei) {
        C668890Q5k c668890Q5k;
        RadioTextBoardView radioTextBoardView;
        Intrinsics.checkNotNullParameter(sei, "sei");
        C0Q80 c0q80 = this.e;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        if (C666900Pz3.LIZ(c0q80.LJJLIIIJLJLI()) && (c668890Q5k = this.B) != null && c668890Q5k.LIZLLL && (radioTextBoardView = c668890Q5k.LIZ) != null) {
            radioTextBoardView.D1(sei);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.fee91.fee36.mul116", "com_bytedance_android_live_liveinteract_feedv2_feedview_MultiLinkCommonVoiceFeedPreview_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIILLIIL(List<? extends AbstractC664820Pvh> list) {
        VoiceCommonLinkSeatWindowView voiceCommonLinkSeatWindowView;
        VoiceCommonLinkSeatWindowView voiceCommonLinkSeatWindowView2;
        boolean z = C668340Q3h.LIZ;
        Integer numValueOf = Integer.valueOf(this.a);
        C0Q80 c0q80 = this.e;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        int iLJJLIIIJLJLI = c0q80.LJJLIIIJLJLI();
        C0Q80 c0q802 = this.e;
        if (c0q802 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q802 = null;
        }
        if (!C668340Q3h.LJIIIIZZ(numValueOf, iLJJLIIIJLJLI, c0q802.getRoom())) {
            return;
        }
        if ((CollectionsKt___CollectionsKt.firstOrNull((List) list) instanceof C664570PvI) || (this.a == 30 && (CollectionsKt___CollectionsKt.firstOrNull((List) list) instanceof C664560PvH))) {
            if (!this.H1) {
                AbstractC665900PxR abstractC665900PxR = this.j;
                if ((abstractC665900PxR instanceof VoiceCommonLinkSeatWindowView) && (voiceCommonLinkSeatWindowView = (VoiceCommonLinkSeatWindowView) abstractC665900PxR) != null) {
                    voiceCommonLinkSeatWindowView.v2(this.g);
                }
                this.H1 = true;
                return;
            }
            return;
        }
        if (!this.H1) {
            return;
        }
        AbstractC665900PxR abstractC665900PxR2 = this.j;
        if ((abstractC665900PxR2 instanceof VoiceCommonLinkSeatWindowView) && (voiceCommonLinkSeatWindowView2 = (VoiceCommonLinkSeatWindowView) abstractC665900PxR2) != null) {
            voiceCommonLinkSeatWindowView2.z2();
        }
        this.H1 = false;
    }

    public final void LJIJJ(List<? extends AbstractC664820Pvh> list) {
        C664550PvG c664550PvG;
        C0CI6 c0ci6;
        Map<String, Object> map;
        Object anchorId;
        for (AbstractC664820Pvh abstractC664820Pvh : list) {
            C0Q80 c0q80 = null;
            if ((abstractC664820Pvh instanceof C664550PvG) && (c664550PvG = (C664550PvG) abstractC664820Pvh) != null && (c0ci6 = c664550PvG.LJIIJ) != null && (map = c0ci6.LIZLLL) != null) {
                C0Q80 c0q802 = this.e;
                if (c0q802 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                } else {
                    c0q80 = c0q802;
                }
                IRoom room = c0q80.getRoom();
                if (room == null || (anchorId = room.getAnchorId()) == null) {
                    anchorId = 0L;
                }
                map.put("EXT_KEY_ANCHOR_ID", anchorId);
            }
        }
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJIJIIJI(String sei) {
        InterfaceC644870PBa interfaceC644870PBaDl1;
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (!C0CIC.LIZ.getValue().booleanValue()) {
            return;
        }
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null && (interfaceC644870PBaDl1 = interactiveSongContextLIZIZ.dl1()) != null) {
            interfaceC644870PBaDl1.onSei(sei);
        }
        boolean z = true;
        if (LiveSeiUtil.INSTANCE.getRawSeiJsonObject(sei).optJSONObject("music_recognition_result").optInt("state") != 1) {
            z = false;
        }
        if (!Intrinsics.areEqual(this.p1, Boolean.valueOf(z))) {
            this.p1 = Boolean.valueOf(z);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("type", Integer.valueOf(SubtitleEventType.SHOW_LYRICS.ordinal()));
            jsonObject.addProperty("show_recognition_lyrics", Boolean.valueOf(z));
            C0Q8A c0q8a = this.F;
            if (c0q8a != null) {
                c0q8a.X3("audiochat_stage", jsonObject, "subtitle", false);
            }
        }
    }

    public final void LJJJ(IRoom iRoom) {
        IVoiceLiveTheme voiceLiveTheme;
        IVoiceLiveTheme voiceLiveTheme2;
        ClipImageView dynamicClipBg;
        ClipImageView themeBgView;
        this.u1 = true;
        AbstractC665900PxR abstractC665900PxR = this.j;
        if (abstractC665900PxR != null && (themeBgView = abstractC665900PxR.getThemeBgView()) != null) {
            UtilityKotlinExtentionsKt.LJIL(themeBgView);
        }
        AbstractC665900PxR abstractC665900PxR2 = this.j;
        if (abstractC665900PxR2 != null && (dynamicClipBg = abstractC665900PxR2.getDynamicClipBg()) != null) {
            UtilityKotlinExtentionsKt.LJIL(dynamicClipBg);
        }
        if (iRoom != null) {
            voiceLiveTheme = iRoom.getVoiceLiveTheme();
        } else {
            voiceLiveTheme = null;
        }
        LiveThemeController liveThemeController = this.f5856t;
        if (liveThemeController != null) {
            liveThemeController.load(voiceLiveTheme);
        }
        LJJJJI(iRoom);
        if (C0Q6W.LJLJJLL() && iRoom != null && (voiceLiveTheme2 = iRoom.getVoiceLiveTheme()) != null && voiceLiveTheme2.isUgcImage()) {
            RadioDarkMaskView radioDarkMaskView = this.r;
            if (radioDarkMaskView != null) {
                UtilityKotlinExtentionsKt.LJIL(radioDarkMaskView);
                return;
            }
            return;
        }
        RadioDarkMaskView radioDarkMaskView2 = this.r;
        if (radioDarkMaskView2 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(radioDarkMaskView2);
    }

    public final void LJJJJLL(IRoom iRoom) {
        IVoiceLiveTheme iVoiceLiveThemeDefaultVoiceLiveTheme;
        ClipImageView dynamicClipBg;
        ClipImageView themeBgView;
        this.u1 = false;
        if (iRoom == null || (iVoiceLiveThemeDefaultVoiceLiveTheme = iRoom.getVoiceLiveTheme()) == null || (2 != iVoiceLiveThemeDefaultVoiceLiveTheme.getBgType() && 5 != iVoiceLiveThemeDefaultVoiceLiveTheme.getBgType())) {
            iVoiceLiveThemeDefaultVoiceLiveTheme = LiveAudioBgConfig.defaultVoiceLiveTheme();
        }
        LiveThemeController liveThemeController = this.f5856t;
        if (liveThemeController != null) {
            liveThemeController.unload(iVoiceLiveThemeDefaultVoiceLiveTheme);
        }
        RadioDarkMaskView radioDarkMaskView = this.r;
        if (radioDarkMaskView != null) {
            UtilityKotlinExtentionsKt.LJIJI(radioDarkMaskView);
        }
        AbstractC665900PxR abstractC665900PxR = this.j;
        if (abstractC665900PxR != null && (themeBgView = abstractC665900PxR.getThemeBgView()) != null) {
            UtilityKotlinExtentionsKt.LJIJI(themeBgView);
        }
        AbstractC665900PxR abstractC665900PxR2 = this.j;
        if (abstractC665900PxR2 != null && (dynamicClipBg = abstractC665900PxR2.getDynamicClipBg()) != null) {
            UtilityKotlinExtentionsKt.LJIJI(dynamicClipBg);
        }
        this.u = null;
        this.f5856t = null;
    }

    public final void LJJJJZ(ClientUIInfo clientUIInfo) {
        List listSorted;
        List listSorted2;
        List<Integer> uiFeatureList;
        List<Integer> uiFeatureList2;
        if (!C0C5I.LIZ.getValue().booleanValue()) {
            return;
        }
        C0Q80 c0q80 = null;
        if (clientUIInfo != null && (uiFeatureList2 = clientUIInfo.getUiFeatureList()) != null) {
            listSorted = CollectionsKt___CollectionsKt.sorted(uiFeatureList2);
        } else {
            listSorted = null;
        }
        ClientUIInfo clientUIInfo2 = this.y;
        if (clientUIInfo2 != null && (uiFeatureList = clientUIInfo2.getUiFeatureList()) != null) {
            listSorted2 = CollectionsKt___CollectionsKt.sorted(uiFeatureList);
        } else {
            listSorted2 = null;
        }
        if (!Intrinsics.areEqual(listSorted, listSorted2)) {
            this.y = clientUIInfo;
            this.z = false;
            LJLILLLLZI(this.b, this.a);
            LJIIZILJ();
            RxBus rxBusLIZJ = RxBus.LIZJ();
            C0Q80 c0q802 = this.e;
            if (c0q802 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            } else {
                c0q80 = c0q802;
            }
            rxBusLIZJ.LIZ(new C670070Q9y(c0q80.getRoom().getId(), this.a, clientUIInfo));
        }
    }

    public final void LJJJJZI(int i) {
        float fLIZJ;
        float fLIZJ2;
        Path path;
        LinkWindowLayoutConfig linkWindowLayoutConfig;
        LinkWindowLayoutConfig linkWindowLayoutConfig2;
        Path path2 = new Path();
        if (C664310Pus.LIZ.getValue().booleanValue() && (((linkWindowLayoutConfig = this.g) != null && linkWindowLayoutConfig.LJIJJ() == 27) || ((linkWindowLayoutConfig2 = this.g) != null && linkWindowLayoutConfig2.LJIJJ() == 30))) {
            fLIZJ = C1621630sBy.LIZJ(8.0f);
            fLIZJ2 = C1621630sBy.LIZJ(8.0f);
        } else {
            fLIZJ = 0.0f;
            fLIZJ2 = 0.0f;
        }
        C666690Pyi c666690Pyi = this.s;
        if (c666690Pyi != null) {
            path = c666690Pyi.LIZ(fLIZJ, fLIZJ2, i);
        } else {
            path = new Path();
        }
        path2.addPath(path);
        if (C668970Q5s.LJJLI().LJFF()) {
            if (i >= 0) {
                C0Q72 c0q72 = this.u;
                if (c0q72 != null) {
                    c0q72.LIZLLL();
                }
            } else {
                C0Q72 c0q722 = this.u;
                if (c0q722 != null) {
                    c0q722.LJI();
                }
            }
        }
        C0Q72 c0q723 = this.u;
        if (c0q723 != null) {
            c0q723.LJII(path2);
        }
    }

    public final void LJJJLZIJ(LinkWindowLayoutConfig linkWindowLayoutConfig) {
        if (linkWindowLayoutConfig == null) {
            return;
        }
        boolean z = C668340Q3h.LIZ;
        Integer numValueOf = Integer.valueOf(linkWindowLayoutConfig.LJIJJ());
        C0Q80 c0q80 = this.e;
        C0Q80 c0q802 = null;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        int iLJJLIIIJLJLI = c0q80.LJJLIIIJLJLI();
        C0Q80 c0q803 = this.e;
        if (c0q803 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
        } else {
            c0q802 = c0q803;
        }
        if (C668340Q3h.LJIIIIZZ(numValueOf, iLJJLIIIJLJLI, c0q802.getRoom())) {
            View view = this.k;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIJJ(view);
            }
            View view2 = this.l;
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(view2);
                return;
            }
            return;
        }
        View view3 = this.k;
        if (view3 != null) {
            UtilityKotlinExtentionsKt.LJIL(view3);
        }
        View view4 = this.l;
        if (view4 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIL(view4);
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJLL(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (!C0Q6X.LJI()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSpeechRhythmSei, sei: ");
        sb.append(sei);
        ALogger.i("MultiLinkCommonVoiceFeedPreview", StringBuilderCache.release(sb));
        JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(sei);
        if (rawSeiJsonObject.has("music_beat_result")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(rawSeiJsonObject, "music_beat_result");
            float fOptDouble = (float) jSONObject.optDouble("beat");
            int iOptInt = jSONObject.optInt("aed");
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("type", Integer.valueOf(SpeechEffectEvent.TYPE_DEFAULT.getValue()));
            jsonObject.addProperty("beat", Float.valueOf(fOptDouble));
            jsonObject.addProperty("aed", Integer.valueOf(iOptInt));
            C0Q8A c0q8a = this.F;
            if (c0q8a != null) {
                c0q8a.X3("audiochat_stage", jsonObject, "speech_effect", false);
            }
        }
    }

    public final void LJIJJLI(ILinkmicPlaymodeMessage iLinkmicPlaymodeMessage) {
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C0Q80 c0q80 = this.e;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        c0q80.a8(hashCode(), "MultiLinkCommonVoiceFeedPreview", "consumeLinkmicPlaymodeMessage", false);
        if (StringsKt__StringsJVMKt.equals$default(iLinkmicPlaymodeMessage.getWrdsSubKeyFlex(), "SubtitleStatusSubSyncKey", false, 2, null)) {
            final LinkmicSubtitleSettingStatus linkmicSubtitleSettingStatus = iLinkmicPlaymodeMessage.getLinkmicSubtitleSettingStatus();
            if (linkmicSubtitleSettingStatus != null) {
                this.L = linkmicSubtitleSettingStatus;
                if (!this.f5853J) {
                    this.f5853J = true;
                    if (!this.K && this.G != null) {
                        this.K = true;
                        TimonTransmit.android_view_View_post(getLinkmicSubtitleRootContainer(), new Runnable() { // from class: X.0Q7i
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int i;
                                HybridCard hybridCard;
                                ViewGroup.MarginLayoutParams marginLayoutParams2;
                                if (linkmicSubtitleSettingStatus.getSubtitleStyle() == LinkmicSubtitleStyle.LONG.ordinal()) {
                                    i = C0Q9B.w;
                                } else {
                                    i = C0Q9B.x;
                                }
                                MultiLinkCommonVoiceFeedPreview multiLinkCommonVoiceFeedPreview = this;
                                if (multiLinkCommonVoiceFeedPreview.Q != i) {
                                    multiLinkCommonVoiceFeedPreview.Q = i;
                                    ViewGroup.LayoutParams layoutParams = multiLinkCommonVoiceFeedPreview.getLinkmicSubtitleRootContainer().getLayoutParams();
                                    if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                        MultiLinkCommonVoiceFeedPreview multiLinkCommonVoiceFeedPreview2 = this;
                                        marginLayoutParams2.width = multiLinkCommonVoiceFeedPreview2.Q;
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(multiLinkCommonVoiceFeedPreview2.getLinkmicSubtitleRootContainer(), marginLayoutParams2);
                                    }
                                    if (C0Q6X.LIZIZ().getSubtitlePatchLynxEnable() && (hybridCard = this.P) != null) {
                                        hybridCard.release();
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) this.LJIIJ(R.id.oxn), this.P);
                                        MultiLinkCommonVoiceFeedPreview multiLinkCommonVoiceFeedPreview3 = this;
                                        Context context = multiLinkCommonVoiceFeedPreview3.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                        multiLinkCommonVoiceFeedPreview3.P = C0Q99.LJFF(this.Q, context);
                                        MultiLinkCommonVoiceFeedPreview multiLinkCommonVoiceFeedPreview4 = this;
                                        HybridCard hybridCard2 = multiLinkCommonVoiceFeedPreview4.P;
                                        if (hybridCard2 != null) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hybridCard2, new ConstraintLayout.LayoutParams(multiLinkCommonVoiceFeedPreview4.Q, C0Q9B.u));
                                            ViewGroup viewGroup = (ViewGroup) multiLinkCommonVoiceFeedPreview4.LJIIJ(R.id.oxn);
                                            if (viewGroup != null) {
                                                viewGroup.addView(hybridCard2);
                                            }
                                        }
                                    }
                                }
                                double x = linkmicSubtitleSettingStatus.getX() * C1621630sBy.LJJI();
                                double y = linkmicSubtitleSettingStatus.getY() * this.getDragContainerStubHeight();
                                ConstraintLayout linkmicSubtitleRootContainer = this.getLinkmicSubtitleRootContainer();
                                linkmicSubtitleRootContainer.setTranslationX((float) x);
                                linkmicSubtitleRootContainer.setTranslationY((float) y);
                            }
                        });
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        this.I = new C0Q9F(context, this.G, getLinkmicSubtitleRecyclerView(), (TextView) LJIIJ(R.id.yrd));
                        ViewGroup.LayoutParams layoutParams = LJIIJ(R.id.zfs).getLayoutParams();
                        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            marginLayoutParams.height = getDragContainerStubHeight();
                        }
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        this.I = new C0Q9F(context2, this.G, getLinkmicSubtitleRecyclerView(), (TextView) LJIIJ(R.id.yrd));
                        int dragContainerStubHeight = getDragContainerStubHeight() - getLinkmicSubtitleHeight();
                        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(12);
                        ConstraintLayout linkmicSubtitleRootContainer = getLinkmicSubtitleRootContainer();
                        linkmicSubtitleRootContainer.setTranslationX(iLJIIJ);
                        linkmicSubtitleRootContainer.setTranslationY(dragContainerStubHeight);
                    }
                }
                TimonTransmit.android_view_View_post(getLinkmicSubtitleRootContainer(), new Runnable() { // from class: X.0Q7i
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        HybridCard hybridCard;
                        ViewGroup.MarginLayoutParams marginLayoutParams2;
                        if (linkmicSubtitleSettingStatus.getSubtitleStyle() == LinkmicSubtitleStyle.LONG.ordinal()) {
                            i = C0Q9B.w;
                        } else {
                            i = C0Q9B.x;
                        }
                        MultiLinkCommonVoiceFeedPreview multiLinkCommonVoiceFeedPreview = this;
                        if (multiLinkCommonVoiceFeedPreview.Q != i) {
                            multiLinkCommonVoiceFeedPreview.Q = i;
                            ViewGroup.LayoutParams layoutParams2 = multiLinkCommonVoiceFeedPreview.getLinkmicSubtitleRootContainer().getLayoutParams();
                            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                                MultiLinkCommonVoiceFeedPreview multiLinkCommonVoiceFeedPreview2 = this;
                                marginLayoutParams2.width = multiLinkCommonVoiceFeedPreview2.Q;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(multiLinkCommonVoiceFeedPreview2.getLinkmicSubtitleRootContainer(), marginLayoutParams2);
                            }
                            if (C0Q6X.LIZIZ().getSubtitlePatchLynxEnable() && (hybridCard = this.P) != null) {
                                hybridCard.release();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) this.LJIIJ(R.id.oxn), this.P);
                                MultiLinkCommonVoiceFeedPreview multiLinkCommonVoiceFeedPreview3 = this;
                                Context context3 = multiLinkCommonVoiceFeedPreview3.getContext();
                                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                multiLinkCommonVoiceFeedPreview3.P = C0Q99.LJFF(this.Q, context3);
                                MultiLinkCommonVoiceFeedPreview multiLinkCommonVoiceFeedPreview4 = this;
                                HybridCard hybridCard2 = multiLinkCommonVoiceFeedPreview4.P;
                                if (hybridCard2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hybridCard2, new ConstraintLayout.LayoutParams(multiLinkCommonVoiceFeedPreview4.Q, C0Q9B.u));
                                    ViewGroup viewGroup = (ViewGroup) multiLinkCommonVoiceFeedPreview4.LJIIJ(R.id.oxn);
                                    if (viewGroup != null) {
                                        viewGroup.addView(hybridCard2);
                                    }
                                }
                            }
                        }
                        double x = linkmicSubtitleSettingStatus.getX() * C1621630sBy.LJJI();
                        double y = linkmicSubtitleSettingStatus.getY() * this.getDragContainerStubHeight();
                        ConstraintLayout linkmicSubtitleRootContainer2 = this.getLinkmicSubtitleRootContainer();
                        linkmicSubtitleRootContainer2.setTranslationX((float) x);
                        linkmicSubtitleRootContainer2.setTranslationY((float) y);
                    }
                });
            }
            if (iLinkmicPlaymodeMessage.getLinkmicSubtitleSettingStatus() != null) {
                z = true;
            } else {
                z = false;
            }
            if (z != this.N) {
                this.N = z;
                LJJJLIIL();
                if (LJJIFFI()) {
                    if (this.N) {
                        this.y1 = true;
                        C0Q3K c0q3k = this.C1;
                        if (c0q3k != null) {
                            c0q3k.LIZJ();
                            return;
                        }
                        return;
                    }
                    this.y1 = false;
                    C0Q3K c0q3k2 = this.C1;
                    if (c0q3k2 == null) {
                        return;
                    }
                    c0q3k2.LIZLLL();
                }
            }
        }
    }

    public final void LJJIIZ(C12M5<IPlayModeInfoResponse> c12m5) {
        LinkmicPlayModeInfo linkmicPlayModeInfo;
        IOrderSingInfoV2 orderSingInfo;
        LinkmicPlayModeInfo linkmicPlayModeInfo2;
        IOrderSingInfoV2 orderSingInfo2;
        List<IUserMicrophoneItem> userMicrophoneList;
        String idString;
        int microPhoneNum;
        InteractiveSongContext interactiveSongContextLIZIZ;
        InterfaceC1162204Zt<String> interfaceC1162204ZtHl1;
        String idString2;
        ConcurrentHashMap<String, C0CIO> concurrentHashMapBl1;
        String idString3;
        if (LJJIZ()) {
            InteractiveSongContext.x.getClass();
            C0CID.LJI("19", true, true);
            IPlayModeInfoResponse iPlayModeInfoResponse = c12m5.LIZJ;
            IOrderSingMVInfo mvInfo = null;
            if (iPlayModeInfoResponse != null && (linkmicPlayModeInfo2 = iPlayModeInfoResponse.getLinkmicPlayModeInfo()) != null && (orderSingInfo2 = linkmicPlayModeInfo2.getOrderSingInfo()) != null && (userMicrophoneList = orderSingInfo2.getUserMicrophoneList()) != null) {
                for (IUserMicrophoneItem iUserMicrophoneItem : userMicrophoneList) {
                    IBaseUser orderUser = iUserMicrophoneItem.getOrderUser();
                    if (orderUser != null) {
                        idString = orderUser.getIdString();
                    } else {
                        idString = null;
                    }
                    IMicrophoneItem iMicrophoneItemLIZ = C260980A4n.LIZ(iUserMicrophoneItem.getMicrophoneList());
                    if (iMicrophoneItemLIZ != null) {
                        microPhoneNum = iMicrophoneItemLIZ.getMicroPhoneNum();
                    } else {
                        microPhoneNum = 0;
                    }
                    C0CIO c0cio = new C0CIO(idString, microPhoneNum, null, null, null, 28);
                    InteractiveSongContext.x.getClass();
                    InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
                    String str = "";
                    if (interactiveSongContextLIZIZ2 != null && (concurrentHashMapBl1 = interactiveSongContextLIZIZ2.bl1()) != null) {
                        IBaseUser orderUser2 = iUserMicrophoneItem.getOrderUser();
                        if (orderUser2 == null || (idString3 = orderUser2.getIdString()) == null) {
                            idString3 = "";
                        }
                        concurrentHashMapBl1.put(idString3, c0cio);
                    }
                    if (iUserMicrophoneItem.isSinging() && (interactiveSongContextLIZIZ = C0CID.LIZIZ()) != null && (interfaceC1162204ZtHl1 = interactiveSongContextLIZIZ.hl1()) != null) {
                        IBaseUser orderUser3 = iUserMicrophoneItem.getOrderUser();
                        if (orderUser3 != null && (idString2 = orderUser3.getIdString()) != null) {
                            str = idString2;
                        }
                        interfaceC1162204ZtHl1.setValue(str);
                    }
                }
            }
            IPlayModeInfoResponse iPlayModeInfoResponse2 = c12m5.LIZJ;
            if (iPlayModeInfoResponse2 != null && (linkmicPlayModeInfo = iPlayModeInfoResponse2.getLinkmicPlayModeInfo()) != null && (orderSingInfo = linkmicPlayModeInfo.getOrderSingInfo()) != null) {
                mvInfo = orderSingInfo.getMvInfo();
            }
            LJJJJJ(mvInfo, false);
        }
    }

    public final void LJJIIZI(IRoomTextBgMessage iRoomTextBgMessage) {
        Integer numValueOf;
        LinkMicRecyclerView recyclerView;
        AbstractC665900PxR abstractC665900PxR;
        InterfaceC666280Py3 rvLayoutManager;
        LinkMicRecyclerView recyclerView2;
        LinkMicRecyclerViewContainer recyclerViewContainer;
        C667060PzJ c667060PzJ;
        List<C664340Puv> list;
        int i;
        int i2;
        int i3;
        int i4;
        ConstraintLayout.LayoutParams curRvLayoutParams;
        C667060PzJ c667060PzJ2;
        List<C664340Puv> list2;
        RadioTextBoardView radioTextBoardView;
        C668890Q5k c668890Q5k = this.B;
        C664340Puv c664340Puv = null;
        if (c668890Q5k == null) {
            AbstractC665900PxR abstractC665900PxR2 = this.j;
            if (abstractC665900PxR2 != null) {
                radioTextBoardView = (RadioTextBoardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC665900PxR2, R.id.vb__res_0x7f0a8c27);
            } else {
                radioTextBoardView = null;
            }
            if (!(radioTextBoardView instanceof RadioTextBoardView)) {
                radioTextBoardView = null;
            }
            C0Q80 c0q80 = this.e;
            if (c0q80 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q80 = null;
            }
            c668890Q5k = new C668890Q5k(radioTextBoardView, c0q80.S6(), this.E);
        }
        this.B = c668890Q5k;
        boolean zLIZIZ = c668890Q5k.LIZIZ();
        int top = 0;
        if (zLIZIZ) {
            if (this.B != null && C668890Q5k.LIZJ(iRoomTextBgMessage)) {
                boolean z = C668340Q3h.LIZ;
                LinkWindowLayoutConfig linkWindowLayoutConfig = this.g;
                if (linkWindowLayoutConfig != null) {
                    numValueOf = Integer.valueOf(linkWindowLayoutConfig.LJIJJ());
                } else {
                    numValueOf = null;
                }
                C0Q80 c0q802 = this.e;
                if (c0q802 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                    c0q802 = null;
                }
                int iLJJLIIIJLJLI = c0q802.LJJLIIIJLJLI();
                C0Q80 c0q803 = this.e;
                if (c0q803 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                    c0q803 = null;
                }
                if (C668340Q3h.LJIIIIZZ(numValueOf, iLJJLIIIJLJLI, c0q803.getRoom())) {
                    LinkWindowLayoutConfig linkWindowLayoutConfig2 = this.g;
                    if (linkWindowLayoutConfig2 != null && (c667060PzJ = linkWindowLayoutConfig2.LJIILL) != null && (list = c667060PzJ.LIZLLL) != null && list.size() > 0) {
                        LinkWindowLayoutConfig linkWindowLayoutConfig3 = this.g;
                        if (linkWindowLayoutConfig3 != null && (c667060PzJ2 = linkWindowLayoutConfig3.LJIILL) != null && (list2 = c667060PzJ2.LIZLLL) != null && (c664340Puv = (C664340Puv) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                            i = c664340Puv.LIZJ;
                        } else {
                            i = 0;
                        }
                        Integer numValueOf2 = Integer.valueOf(i);
                        if (c664340Puv != null) {
                            i2 = c664340Puv.LIZLLL;
                        } else {
                            i2 = 0;
                        }
                        Pair pair = TuplesKt.to(numValueOf2, Integer.valueOf(i2));
                        if (c664340Puv != null) {
                            i3 = c664340Puv.LJ;
                        } else {
                            i3 = 0;
                        }
                        Integer numValueOf3 = Integer.valueOf(i3);
                        if (c664340Puv != null) {
                            i4 = c664340Puv.LJFF;
                        } else {
                            i4 = 0;
                        }
                        Pair pair2 = TuplesKt.to(numValueOf3, Integer.valueOf(i4));
                        AbstractC665900PxR abstractC665900PxR3 = this.j;
                        if (abstractC665900PxR3 != null && (curRvLayoutParams = abstractC665900PxR3.getCurRvLayoutParams()) != null) {
                            top = ((ViewGroup.MarginLayoutParams) curRvLayoutParams).topMargin;
                        }
                        C668890Q5k c668890Q5k2 = this.B;
                        if (c668890Q5k2 != null) {
                            c668890Q5k2.LIZ(top + ((Number) pair.getSecond()).intValue() + ((Number) pair2.getSecond()).intValue(), iRoomTextBgMessage);
                            return;
                        }
                        return;
                    }
                    return;
                }
                AbstractC665900PxR abstractC665900PxR4 = this.j;
                if (abstractC665900PxR4 != null && (recyclerView = abstractC665900PxR4.getRecyclerView()) != null && recyclerView.getChildCount() > 0 && (abstractC665900PxR = this.j) != null && (rvLayoutManager = abstractC665900PxR.getRvLayoutManager()) != null) {
                    Pair<Integer, Integer> pairLJIIJ = rvLayoutManager.LJIIJ(0);
                    Pair<Integer, Integer> pairLJIIIZ = rvLayoutManager.LJIIIZ(0);
                    if (C668970Q5s.LJJJJ().LJFF()) {
                        AbstractC665900PxR abstractC665900PxR5 = this.j;
                        if (abstractC665900PxR5 != null && (recyclerViewContainer = abstractC665900PxR5.getRecyclerViewContainer()) != null) {
                            top = recyclerViewContainer.getTop();
                        }
                    } else {
                        AbstractC665900PxR abstractC665900PxR6 = this.j;
                        if (abstractC665900PxR6 != null && (recyclerView2 = abstractC665900PxR6.getRecyclerView()) != null) {
                            top = recyclerView2.getTop();
                        }
                    }
                    C668890Q5k c668890Q5k3 = this.B;
                    if (c668890Q5k3 != null) {
                        c668890Q5k3.LIZ(top + pairLJIIJ.getSecond().intValue() + pairLJIIIZ.getSecond().intValue(), iRoomTextBgMessage);
                        return;
                    }
                    return;
                }
                return;
            }
            C668890Q5k c668890Q5k4 = this.B;
            if (c668890Q5k4 != null) {
                c668890Q5k4.LIZLLL(iRoomTextBgMessage);
            }
        }
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJIL(String sei) {
        int i;
        String string;
        Intrinsics.checkNotNullParameter(sei, "sei");
        C0Q8P c0q8p = null;
        boolean z = true;
        if (LJJIFFI() && this.f5853J && this.N) {
            if (!this.y1) {
                this.y1 = true;
                C0Q3K c0q3k = this.C1;
                if (c0q3k != null) {
                    c0q3k.LIZJ();
                }
            }
        } else {
            C0Q80 c0q80 = this.e;
            if (c0q80 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q80 = null;
            }
            if (C666900Pz3.LIZ(c0q80.LJJLIIIJLJLI()) && this.f5853J && C0Q6X.LIZIZ().getAudioSubtitleGuestEnable() && this.N && getLinkmicSubtitleRootContainer().getVisibility() == 8 && !this.f5854O) {
                UtilityKotlinExtentionsKt.LJIL(getLinkmicSubtitleRootContainer());
                LinkmicSubtitleSettingStatus linkmicSubtitleSettingStatus = this.L;
                if (linkmicSubtitleSettingStatus != null && linkmicSubtitleSettingStatus.getSubtitleStyle() == LinkmicSubtitleStyle.LONG.ordinal()) {
                    i = C0Q9B.w;
                } else {
                    i = C0Q9B.x;
                }
                this.Q = i;
                if (C0Q6X.LIZIZ().getSubtitlePatchLynxEnable()) {
                    if (this.P == null) {
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        HybridCard hybridCardLJFF = C0Q99.LJFF(this.Q, context);
                        this.P = hybridCardLJFF;
                        if (hybridCardLJFF != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hybridCardLJFF, new ConstraintLayout.LayoutParams(this.Q, C0Q9B.u));
                            ViewGroup viewGroup = (ViewGroup) LJIIJ(R.id.oxn);
                            if (viewGroup != null) {
                                viewGroup.addView(hybridCardLJFF);
                            }
                        }
                    }
                } else {
                    C0Q9F c0q9f = this.I;
                    if (c0q9f != null) {
                        QmiHandler.removeCallbacksAndMessages2(c0q9f.LJII, null);
                        c0q9f.LJII.sendEmptyMessage(1);
                    }
                }
            }
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "audio_subtitle", false, 2, (Object) null)) {
            LiveSeiUtil liveSeiUtil = LiveSeiUtil.INSTANCE;
            if (!liveSeiUtil.checkSeiValid(sei) || (C0Q6W.LJIJJLI() && !C0Q99.LIZLLL(sei))) {
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                TalkRoomBusinessFullLinkMonitor.LJFF(sei);
                return;
            }
            try {
                String string2 = JSONObjectProtectorUtils.getString(liveSeiUtil.getRawSeiJsonObject(sei), "audio_subtitle");
                if (string2 == null || (string = JSONObjectProtectorUtils.getString(new JSONObject(string2), "subtitles")) == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                C0Q8P c0q8p2 = this.f;
                if (c0q8p2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("configInnerProvider");
                } else {
                    c0q8p = c0q8p2;
                }
                List<C0CI6> value = c0q8p.LIZ().LJ.getValue();
                if (value != null) {
                    Iterator<T> it = value.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((C0CI6) it.next()).LIZ);
                    }
                }
                List<C666310Py6> listLJ = C0Q99.LJ(string, arrayList);
                if (!((ArrayList) listLJ).isEmpty()) {
                    if (!this.f5854O && !this.y1) {
                        z = false;
                    }
                    if (!C0Q93.LIZ(listLJ, z)) {
                        C0Q93.LIZIZ(listLJ);
                        if (this.f5854O) {
                            JsonObject jsonObjectLJIIIIZZ = C666200Pxv.LJIIIIZZ(listLJ);
                            jsonObjectLJIIIIZZ.addProperty("type", Integer.valueOf(SubtitleEventType.CONTENT.ordinal()));
                            C0Q8A c0q8a = this.F;
                            if (c0q8a == null) {
                                return;
                            }
                            c0q8a.X3("audiochat_stage", jsonObjectLJIIIIZZ, "subtitle", false);
                            return;
                        }
                        if (this.y1) {
                            JsonObject jsonObjectLJIIIIZZ2 = C666200Pxv.LJIIIIZZ(listLJ);
                            jsonObjectLJIIIIZZ2.addProperty("type", Integer.valueOf(SubtitleEventType.CONTENT.ordinal()));
                            C0Q3K c0q3k2 = this.C1;
                            if (c0q3k2 == null) {
                                return;
                            }
                            c0q3k2.LJ(jsonObjectLJIIIIZZ2);
                            return;
                        }
                        if (C0Q6X.LIZIZ().getSubtitlePatchLynxEnable()) {
                            JsonObject jsonObjectLJIIIIZZ3 = C666200Pxv.LJIIIIZZ(listLJ);
                            jsonObjectLJIIIIZZ3.addProperty("type", Integer.valueOf(SubtitleEventType.CONTENT.ordinal()));
                            jsonObjectLJIIIIZZ3.addProperty("biz_id", "audiochat_stage");
                            JsonObject jsonObject = new JsonObject();
                            jsonObject.add("data", jsonObjectLJIIIIZZ3);
                            jsonObject.addProperty("type", "subtitle");
                            HybridCard hybridCard = this.P;
                            if (hybridCard == null) {
                                return;
                            }
                            hybridCard.sendJsEvent("onLinkmicStatusChange", jsonObject);
                            return;
                        }
                        C0Q9F c0q9f2 = this.I;
                        if (c0q9f2 == null) {
                            return;
                        }
                        c0q9f2.LIZJ(listLJ);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.fee91.fee36.mul116", "usub2sei", "java/lang/Exception", ProfileManager.VERSION);
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                TalkRoomBusinessFullLinkMonitor.LJFF(sei);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x010b  */
    @Override // X.InterfaceC669510Q7u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJZZIII(com.bytedance.android.livesdkapi.model.SeiAppData r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.feedv2.feedview.MultiLinkCommonVoiceFeedPreview.LJJZZIII(com.bytedance.android.livesdkapi.model.SeiAppData):void");
    }

    @Override // X.InterfaceC668160Q2p
    public final void audioStageUpdateSeatLocation(List<C0Q36> seatLocationList) {
        int size;
        Intrinsics.checkNotNullParameter(seatLocationList, "seatLocationList");
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.g;
        if (linkWindowLayoutConfig != null) {
            int size2 = 0;
            if (C0Q35.LIZ(Integer.valueOf(linkWindowLayoutConfig.LJIJJ()), false)) {
                Pair<Boolean, LinkWindowLayoutConfig> pairLIZIZ = C0Q35.LIZIZ(linkWindowLayoutConfig, seatLocationList, this.h);
                if (pairLIZIZ.getFirst().booleanValue()) {
                    LinkWindowLayoutConfig second = pairLIZIZ.getSecond();
                    LinkWindowLayoutConfig linkWindowLayoutConfig2 = this.g;
                    this.g = second;
                    if (second != null) {
                        if (this.f5854O) {
                            LJJIJLIJ();
                        }
                        this.g = second;
                    }
                    LinkWindowLayoutConfig linkWindowLayoutConfig3 = this.g;
                    if (linkWindowLayoutConfig3 != null) {
                        Intrinsics.checkNotNull(linkWindowLayoutConfig3);
                        C0Q8P c0q8p = this.f;
                        if (c0q8p == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("configInnerProvider");
                            c0q8p = null;
                        }
                        int iLJIJJLI = c0q8p.LJIJJLI();
                        C0Q8P c0q8p2 = this.f;
                        if (c0q8p2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("configInnerProvider");
                            c0q8p2 = null;
                        }
                        LJJJLL(linkWindowLayoutConfig3, iLJIJJLI, c0q8p2.getContainerHeight());
                        LinkWindowLayoutConfig linkWindowLayoutConfig4 = this.g;
                        Intrinsics.checkNotNull(linkWindowLayoutConfig4);
                        List<C666830Pyw> listLJIIIIZZ = linkWindowLayoutConfig4.LJIIIIZZ();
                        if (listLJIIIIZZ != null) {
                            size = listLJIIIIZZ.size();
                        } else {
                            size = 0;
                        }
                        LinkWindowLayoutConfig linkWindowLayoutConfig5 = this.g;
                        Intrinsics.checkNotNull(linkWindowLayoutConfig5);
                        List<C668640Q4l> listLJIIJJI = linkWindowLayoutConfig5.LJIIJJI();
                        if (listLJIIJJI != null) {
                            size2 = listLJIIJJI.size();
                        }
                        C666250Py0 c666250Py0 = new C666250Py0(size + size2);
                        FeedViewWindowListHelper feedViewWindowListHelper = this.o;
                        if (feedViewWindowListHelper != null) {
                            LinkWindowLayoutConfig linkWindowLayoutConfig6 = this.g;
                            Intrinsics.checkNotNull(linkWindowLayoutConfig6);
                            feedViewWindowListHelper.LJIJJLI(c666250Py0, linkWindowLayoutConfig6);
                        }
                        LinkWindowLayoutConfig linkWindowLayoutConfig7 = this.g;
                        Intrinsics.checkNotNull(linkWindowLayoutConfig7);
                        int iLJIILIIL = linkWindowLayoutConfig7.LJIILIIL();
                        LinkWindowLayoutConfig linkWindowLayoutConfig8 = this.g;
                        Intrinsics.checkNotNull(linkWindowLayoutConfig8);
                        int iLJIJJ = linkWindowLayoutConfig8.LJIJJ();
                        C0Q8P c0q8p3 = this.f;
                        if (c0q8p3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("configInnerProvider");
                            c0q8p3 = null;
                        }
                        int iLJIJJLI2 = c0q8p3.LJIJJLI();
                        C0Q8P c0q8p4 = this.f;
                        if (c0q8p4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("configInnerProvider");
                            c0q8p4 = null;
                        }
                        Pair<Integer, Integer> pairLJJIII = LJJIII(iLJIILIIL, iLJIJJ, iLJIJJLI2, c0q8p4.getContainerHeight());
                        AbstractC665900PxR abstractC665900PxR = this.j;
                        if (abstractC665900PxR != null) {
                            LinkWindowLayoutConfig linkWindowLayoutConfig9 = this.g;
                            Intrinsics.checkNotNull(linkWindowLayoutConfig9);
                            abstractC665900PxR.d2(linkWindowLayoutConfig9, pairLJJIII.getFirst().intValue(), pairLJJIII.getSecond().intValue());
                        }
                        AbstractC665900PxR abstractC665900PxR2 = this.j;
                        if (abstractC665900PxR2 != null) {
                            abstractC665900PxR2.e2();
                        }
                        int containerWidth = getContainerWidth();
                        int containerHeight = getContainerHeight();
                        LinkWindowLayoutConfig linkWindowLayoutConfig10 = this.g;
                        Intrinsics.checkNotNull(linkWindowLayoutConfig10);
                        this.s = LJJI(linkWindowLayoutConfig10, containerWidth, containerHeight);
                        LinkWindowLayoutConfig linkWindowLayoutConfig11 = this.g;
                        Intrinsics.checkNotNull(linkWindowLayoutConfig11);
                        LJJJI(linkWindowLayoutConfig2, linkWindowLayoutConfig11);
                    }
                } else {
                    FeedViewWindowListHelper feedViewWindowListHelper2 = this.o;
                    if (feedViewWindowListHelper2 != null) {
                        feedViewWindowListHelper2.LJIILLIIL();
                    }
                }
                this.p1 = null;
            }
        }
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJLIIL(Object obj, String syncKey) {
        Intrinsics.checkNotNullParameter(syncKey, "syncKey");
    }

    public final void LJJJJJ(IOrderSingMVInfo iOrderSingMVInfo, boolean z) {
        InteractiveSongMvManager interactiveSongMvManager = this.q;
        if (interactiveSongMvManager != null) {
            interactiveSongMvManager.LJIIIZ(iOrderSingMVInfo, false, z, null, null);
        }
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJLILLLLZI(int i, int i2) {
        this.b = i;
        this.a = i2;
        LJJIJIIJIL(i2, i, false, false);
    }

    public final void LJJJI(LinkWindowLayoutConfig linkWindowLayoutConfig, LinkWindowLayoutConfig linkWindowLayoutConfig2) {
        if (linkWindowLayoutConfig != null && linkWindowLayoutConfig.LJIIJ() == linkWindowLayoutConfig2.LJIIJ() && linkWindowLayoutConfig.LJIJJ() == linkWindowLayoutConfig2.LJIJJ()) {
            return;
        }
        LJJJJIZL(linkWindowLayoutConfig, linkWindowLayoutConfig2);
    }

    public final void LJJJJIZL(LinkWindowLayoutConfig linkWindowLayoutConfig, LinkWindowLayoutConfig linkWindowLayoutConfig2) {
        int iLJIIJ;
        int iLJIJJ;
        int iLJIIJ2 = linkWindowLayoutConfig2.LJIIJ();
        int iLJIJJ2 = linkWindowLayoutConfig2.LJIJJ();
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        if (linkWindowLayoutConfig != null) {
            iLJIIJ = linkWindowLayoutConfig.LJIIJ();
            iLJIJJ = linkWindowLayoutConfig.LJIJJ();
        } else {
            iLJIIJ = -1;
            iLJIJJ = -1;
        }
        C664430Pv4 c664430Pv4 = new C664430Pv4("linkmic", new C664440Pv5(iLJIIJ2, iLJIJJ2, iLJIIJ, iLJIJJ, listEmptyList, CollectionsKt__CollectionsKt.emptyList()), null, null, null, null, 96);
        DataCenter dataCenter = this.E;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_multi_lick_dynamic_event_change", c664430Pv4);
        }
    }

    public final int LJJII(int i, int i2) {
        IRoom iRoom;
        ILinkerDetail linkerDetail;
        List<Long> playModes;
        ILinkerDetail linkerDetail2;
        List<Long> playModes2;
        if (getPlayModes().contains(7L) && !this.W) {
            return 21;
        }
        if (i > 0) {
            return i;
        }
        IRoom iRoom2 = this.G;
        if ((iRoom2 != null && (linkerDetail2 = iRoom2.getLinkerDetail()) != null && (playModes2 = linkerDetail2.getPlayModes()) != null && playModes2.contains(24L)) || (iRoom = this.G) == null || (linkerDetail = iRoom.getLinkerDetail()) == null || (playModes = linkerDetail.getPlayModes()) == null || !playModes.contains(26L)) {
            return 21;
        }
        return 22;
    }

    public final void LJJJIL(LinkWindowLayoutConfig linkWindowLayoutConfig, int i) {
        ClipImageView themeBgView;
        ClipImageView dynamicClipBg;
        IRoomBasisData basisRoomData;
        int size;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject2;
        Observable observableLJ;
        Disposable disposableSubscribe;
        LinkWindowLayoutConfig linkWindowLayoutConfig2 = this.g;
        this.g = linkWindowLayoutConfig;
        if (linkWindowLayoutConfig != null) {
            if (this.f5854O) {
                LJJIJLIJ();
            }
            this.g = linkWindowLayoutConfig;
        }
        LinkWindowLayoutConfig linkWindowLayoutConfig3 = this.g;
        if (linkWindowLayoutConfig3 != null) {
            this.g = linkWindowLayoutConfig3;
        }
        LinkWindowLayoutConfig linkWindowLayoutConfig4 = this.g;
        Intrinsics.checkNotNull(linkWindowLayoutConfig4);
        LJJJLL(linkWindowLayoutConfig4, getContainerWidth(), getContainerHeight());
        if (this.g == null) {
            return;
        }
        C0Q80 c0q80 = this.e;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        IRoom room = c0q80.getRoom();
        LinkWindowLayoutConfig linkWindowLayoutConfig5 = this.g;
        Intrinsics.checkNotNull(linkWindowLayoutConfig5);
        int containerWidth = getContainerWidth();
        int containerHeight = getContainerHeight();
        int size2 = 0;
        if (this.u == null || !C0C5I.LIZ.getValue().booleanValue()) {
            AbstractC665900PxR abstractC665900PxR = this.j;
            if (abstractC665900PxR != null) {
                themeBgView = abstractC665900PxR.getThemeBgView();
            } else {
                themeBgView = null;
            }
            AbstractC665900PxR abstractC665900PxR2 = this.j;
            if (abstractC665900PxR2 != null) {
                dynamicClipBg = abstractC665900PxR2.getDynamicClipBg();
            } else {
                dynamicClipBg = null;
            }
            this.u = new C0Q72(themeBgView, dynamicClipBg, new BackgroundLoadCallback() { // from class: X.0Q86
                @Override // com.bytedance.android.live.ui.BackgroundLoadCallback
                public final void onStart(IVoiceLiveTheme iVoiceLiveTheme, IImageModel iImageModel) {
                    BackgroundLoadCallback.DefaultImpls.onStart(this, iVoiceLiveTheme, iImageModel);
                }

                @Override // com.bytedance.android.live.ui.BackgroundLoadCallback
                public final void onComplete(boolean z, IVoiceLiveTheme theme, IImageModel iImageModel) {
                    Intrinsics.checkNotNullParameter(theme, "theme");
                    C0Q8P c0q8p = this.LIZ.f;
                    if (c0q8p == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("configInnerProvider");
                        c0q8p = null;
                    }
                    IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(c0q8p.LIZIZ(), "background_Load", 0L, 2, null);
                }
            });
            C662690PsG c662690PsG = new C662690PsG();
            C0Q72 c0q72 = this.u;
            Intrinsics.checkNotNull(c0q72);
            c662690PsG.setBackground(c0q72);
            this.f5856t = c662690PsG.create();
            int i2 = this.w;
            if (i2 == 25 || (Intrinsics.areEqual(this.L0, Boolean.TRUE) && i2 == 28)) {
                LJJJJLL(room);
            } else {
                LJJJ(room);
            }
            this.s = LJJI(linkWindowLayoutConfig5, containerWidth, containerHeight);
            if (room != null && (basisRoomData = room.getBasisRoomData()) != null && Intrinsics.areEqual(basisRoomData.isCustomizeAudioRoom(), Boolean.TRUE)) {
                LJJJJLL(room);
            }
        }
        LJJIIJ();
        C0Q80 c0q802 = this.e;
        if (c0q802 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q802 = null;
        }
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realInit ");
        sb.append(this.E);
        c0q802.a8(iHashCode, "MultiLinkCommonVoiceFeedPreview", StringBuilderCache.release(sb), false);
        C0Q80 c0q803 = this.e;
        if (c0q803 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q803 = null;
        }
        IRoom room2 = c0q803.getRoom();
        LinkWindowLayoutConfig linkWindowLayoutConfig6 = this.g;
        Intrinsics.checkNotNull(linkWindowLayoutConfig6);
        int containerWidth2 = getContainerWidth();
        int containerHeight2 = getContainerHeight();
        C0BRU c0bru = new C0BRU(linkWindowLayoutConfig6, C1621630sBy.LIZJ(2.0f), new ColorDrawable(C1621630sBy.LJ(R.color.__res_0x7f06231e)));
        AbstractC665900PxR abstractC665900PxR3 = this.j;
        if (abstractC665900PxR3 != null) {
            DataCenter dataCenter = this.E;
            C0Q80 c0q804 = this.e;
            if (c0q804 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q804 = null;
            }
            AbstractC665900PxR.Q1(abstractC665900PxR3, room2, dataCenter, linkWindowLayoutConfig6, c0bru, null, null, containerWidth2, containerHeight2, c0q804.LJJLIIIJLJLI(), null, null, false, 3584);
        }
        LJIJ(linkWindowLayoutConfig6, containerWidth2, containerHeight2);
        AbstractC665900PxR abstractC665900PxR4 = this.j;
        if (abstractC665900PxR4 != null) {
            C2238731Cd2.LIZ(abstractC665900PxR4, new ALambdaS846S0100000_15(this, 169));
        }
        LinkWindowLayoutConfig linkWindowLayoutConfig7 = this.g;
        Intrinsics.checkNotNull(linkWindowLayoutConfig7);
        List<C666830Pyw> listLJIIIIZZ = linkWindowLayoutConfig7.LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            size = listLJIIIIZZ.size();
        } else {
            size = 0;
        }
        List<C668640Q4l> listLJIIJJI = linkWindowLayoutConfig7.LJIIJJI();
        if (listLJIIJJI != null) {
            size2 = listLJIIJJI.size();
        }
        C666250Py0 c666250Py0 = new C666250Py0(size + size2);
        FeedViewWindowListHelper feedViewWindowListHelper = this.o;
        if (feedViewWindowListHelper != null) {
            feedViewWindowListHelper.LIZJ();
        }
        C0Q8P c0q8p = this.f;
        if (c0q8p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configInnerProvider");
            c0q8p = null;
        }
        C669330Q7c c669330Q7cLIZ = c0q8p.LIZ();
        C0Q80 c0q805 = this.e;
        if (c0q805 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q805 = null;
        }
        FeedViewWindowListHelper feedViewWindowListHelper2 = new FeedViewWindowListHelper(c0q805.getRoom(), linkWindowLayoutConfig7, c666250Py0, c669330Q7cLIZ);
        this.o = feedViewWindowListHelper2;
        C0Q80 c0q806 = this.e;
        if (c0q806 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q806 = null;
        }
        feedViewWindowListHelper2.LJIIZILJ(c0q806.getRoom());
        C0Q8A c0q8a = this.F;
        if (c0q8a != null) {
            c0q8a.he(this.o);
        }
        FeedViewWindowListHelper feedViewWindowListHelper3 = this.o;
        if (feedViewWindowListHelper3 != null && (behaviorSubject2 = feedViewWindowListHelper3.LJ) != null && (observableLJ = RxUtilKt.LJ(behaviorSubject2)) != null && (disposableSubscribe = observableLJ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 155), 76))) != null) {
            this.T.add(disposableSubscribe);
        }
        FeedViewWindowListHelper feedViewWindowListHelper4 = this.o;
        if (feedViewWindowListHelper4 != null && (behaviorSubject = feedViewWindowListHelper4.LJ) != null && (value = behaviorSubject.getValue()) != null) {
            LJIJJ(value);
            AbstractC665900PxR abstractC665900PxR5 = this.j;
            if (abstractC665900PxR5 != null) {
                abstractC665900PxR5.g2(value);
            }
            LJIILLIIL(value);
        }
        AbstractC665900PxR abstractC665900PxR6 = this.j;
        if (abstractC665900PxR6 != null) {
            abstractC665900PxR6.z = this.o;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InteractiveSongMvManager interactiveSongMvManager = new InteractiveSongMvManager(context, null);
        this.q = interactiveSongMvManager;
        FrameLayout frameLayout = this.p;
        if (frameLayout != null) {
            interactiveSongMvManager.LJIIIIZZ(frameLayout);
        }
        LinkWindowLayoutConfig linkWindowLayoutConfig8 = this.g;
        Intrinsics.checkNotNull(linkWindowLayoutConfig8);
        LJJJI(linkWindowLayoutConfig2, linkWindowLayoutConfig8);
        if (this.f5855m != null && C0C5I.LIZ.getValue().booleanValue()) {
            LJJ(this.f5855m);
        }
        C0Q8P c0q8p2 = this.f;
        if (c0q8p2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configInnerProvider");
            c0q8p2 = null;
        }
        this.T.add(RxUtilKt.LJ(c0q8p2.LIZ().LJIIJ).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 154), 76)));
        C0Q8P c0q8p3 = this.f;
        if (c0q8p3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configInnerProvider");
            c0q8p3 = null;
        }
        this.T.add(RxUtilKt.LJ(c0q8p3.LIZ().LJIIJJI).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 153), 76)));
        LJJJLZIJ(linkWindowLayoutConfig);
        LinkWindowLayoutConfig linkWindowLayoutConfig9 = this.g;
        if (linkWindowLayoutConfig9 != null) {
            LJJJJIZL(null, linkWindowLayoutConfig9);
        }
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJL(C0Q80 configOuterProvider, C0Q8P configInnerProvider) {
        String clientUiInfo;
        List<Integer> uiFeatureList;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        IRenderView renderView;
        boolean z;
        Integer numValueOf;
        IWRDSMessageManager iWRDSMessageManager;
        int size;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        FrameLayout.LayoutParams layoutParams;
        LifecycleRegistry lifecycleRegistry;
        Intrinsics.checkNotNullParameter(configOuterProvider, "configOuterProvider");
        Intrinsics.checkNotNullParameter(configInnerProvider, "configInnerProvider");
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init configOuterProvider=");
        sb.append(configOuterProvider);
        sb.append(", configInnerProvider=");
        sb.append(configInnerProvider);
        boolean z2 = false;
        configOuterProvider.a8(iHashCode, "MultiLinkCommonVoiceFeedPreview", StringBuilderCache.release(sb), false);
        this.e = configOuterProvider;
        this.f = configInnerProvider;
        this.G = configOuterProvider.getRoom();
        ILinkerDetail linkerDetail = configOuterProvider.getRoom().getLinkerDetail();
        C0Q80 c0q80 = null;
        if (linkerDetail != null) {
            clientUiInfo = linkerDetail.getClientUiInfo();
        } else {
            clientUiInfo = null;
        }
        this.y = C666000Pxb.LIZ(clientUiInfo);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init, use room clientUiInfo#uiFeatureList data: ");
        ClientUIInfo clientUIInfo = this.y;
        if (clientUIInfo != null) {
            uiFeatureList = clientUIInfo.getUiFeatureList();
        } else {
            uiFeatureList = null;
        }
        sb2.append(uiFeatureList);
        ALogger.d("MultiLinkCommonVoiceFeedPreview", StringBuilderCache.release(sb2));
        RxBus.LIZJ().LIZ(new C670070Q9y(configOuterProvider.getRoom().getId(), this.a, this.y));
        AbstractC665900PxR abstractC665900PxR = (AbstractC665900PxR) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.owp);
        this.j = abstractC665900PxR;
        if (abstractC665900PxR != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC665900PxR, R.id.owl);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        AbstractC665900PxR abstractC665900PxR2 = this.j;
        if (abstractC665900PxR2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC665900PxR2, R.id.owk);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.p = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l4t);
        this.r = (RadioDarkMaskView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vbv);
        this.w = this.a;
        this.x = configInnerProvider.LIZJ();
        AbstractC665900PxR abstractC665900PxR3 = this.j;
        if (abstractC665900PxR3 != null) {
            abstractC665900PxR3.w = this.c;
        }
        C0Q8A c0q8a = this.F;
        if (c0q8a != null) {
            c0q8a.z3(this.c);
        }
        LJJJJJL();
        if (C669150Q6k.LIZ.getValue().booleanValue() && (lifecycleRegistry = this.L1) != null) {
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        }
        LJJIJIL();
        C0Q80 c0q802 = this.e;
        if (c0q802 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q802 = null;
        }
        LivePlayerView livePlayerView = c0q802.getLivePlayerView();
        if (livePlayerView != null) {
            renderView = livePlayerView.getRenderView();
        } else {
            renderView = null;
        }
        this.i = renderView;
        LJIILJJIL();
        if (C0BP5.LIZ(0, Integer.valueOf(this.w))) {
            C0Q80 c0q803 = this.e;
            if (c0q803 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                c0q803 = null;
            }
            InterfaceC669630Q8g interfaceC669630Q8gLJJIIJZLJL = c0q803.LJJIIJZLJL();
            if (interfaceC669630Q8gLJJIIJZLJL != null) {
                ViewGroup.LayoutParams layoutParams2 = interfaceC669630Q8gLJJIIJZLJL.getLayoutParams();
                if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null && layoutParams.topMargin != 0) {
                    layoutParams.topMargin = 0;
                }
            }
        }
        LJJIJIIJIL(this.a, this.b, false, true);
        C0Q8P c0q8p = this.f;
        if (c0q8p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configInnerProvider");
            c0q8p = null;
        }
        this.T.add(RxUtilKt.LJ(c0q8p.LIZ().LIZLLL).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 151), 76)));
        C0Q8P c0q8p2 = this.f;
        if (c0q8p2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configInnerProvider");
            c0q8p2 = null;
        }
        this.T.add(c0q8p2.LIZ().LJFF.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 152), 76)));
        C0Q80 c0q804 = this.e;
        if (c0q804 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q804 = null;
        }
        if (C666900Pz3.LIZ(c0q804.LJJLIIIJLJLI()) && C669130Q6i.LIZIZ(Integer.valueOf(this.a))) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ViewGroup viewGroup = (ViewGroup) LJIIJ(R.id.rmz);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            IRoom iRoom = this.G;
            DataCenter dataCenter = this.E;
            FeedViewWindowListHelper feedViewWindowListHelper = this.o;
            if (feedViewWindowListHelper != null && (behaviorSubject = feedViewWindowListHelper.LJ) != null && (value = behaviorSubject.getValue()) != null) {
                size = value.size();
            } else {
                size = 0;
            }
            C0Q3K c0q3k = new C0Q3K(context, iRoom, dataCenter, viewGroup, this, size);
            this.C1 = c0q3k;
            c0q3k.LJI = new C0Q3O() { // from class: X.0Q3V
                @Override // X.C0Q3O
                public final void onStart() {
                    C1486630ogE c1486630ogE;
                    if (C669130Q6i.LIZIZ(Integer.valueOf(this.LIZ.w))) {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("state", Boolean.TRUE);
                        C0Q8A dynamicWidget = this.LIZ.getDynamicWidget();
                        if (dynamicWidget != null) {
                            dynamicWidget.X3("root", jsonObject, "radio_stage_state", false);
                        }
                        C0Q8A dynamicWidget2 = this.LIZ.getDynamicWidget();
                        if (dynamicWidget2 != null) {
                            C0Q3K c0q3k2 = this.LIZ.C1;
                            if (c0q3k2 != null) {
                                c1486630ogE = c0q3k2.LJII;
                            } else {
                                c1486630ogE = null;
                            }
                            dynamicWidget2.h4(c1486630ogE);
                        }
                    }
                }

                @Override // X.C0Q3O
                public final void onStop() {
                    C1486630ogE c1486630ogE;
                    if (C669130Q6i.LIZIZ(Integer.valueOf(this.LIZ.w))) {
                        C0Q8A dynamicWidget = this.LIZ.getDynamicWidget();
                        if (dynamicWidget != null) {
                            C0Q3K c0q3k2 = this.LIZ.C1;
                            if (c0q3k2 != null) {
                                c1486630ogE = c0q3k2.LJII;
                            } else {
                                c1486630ogE = null;
                            }
                            dynamicWidget.Na(c1486630ogE);
                        }
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("state", Boolean.FALSE);
                        C0Q8A dynamicWidget2 = this.LIZ.getDynamicWidget();
                        if (dynamicWidget2 != null) {
                            dynamicWidget2.X3("root", jsonObject, "radio_stage_state", false);
                        }
                    }
                }
            };
        }
        LJJJJL();
        C0Q80 c0q805 = this.e;
        if (c0q805 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q805 = null;
        }
        MessageHub messageHub = c0q805.getMessageHub();
        if ((messageHub instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) messageHub) != null) {
            iWRDSMessageManager.addWRDSMessageListener(MessageType.LINK_MIC_PLAYMODE.getIntType(), this.R, "SubtitleStatusSubSyncKey");
        }
        C0Q80 c0q806 = this.e;
        if (c0q806 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q806 = null;
        }
        MessageHub messageHub2 = c0q806.getMessageHub();
        if (messageHub2 != null) {
            MessageHub.DefaultImpls.addWRDSListener$default(messageHub2, MultiPreviewSyncDataType.ORDER_SING_SYNC_DATA, this.M, false, 4, null);
        }
        C0Q80 c0q807 = this.e;
        if (c0q807 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q807 = null;
        }
        MessageHub messageHub3 = c0q807.getMessageHub();
        if (messageHub3 != null) {
            MessageHub.DefaultImpls.addWRDSListener$default(messageHub3, MultiPreviewSyncDataType.ROOM_LINK_MIC_SYNC_DATA, this.M, false, 4, null);
        }
        IRoom iRoom2 = this.G;
        if (iRoom2 != null) {
            if (C0Q35.LIZLLL(iRoom2)) {
                ILinkerDetail linkerDetail2 = iRoom2.getLinkerDetail();
                if (linkerDetail2 != null) {
                    numValueOf = Integer.valueOf(linkerDetail2.getUiLayout());
                } else {
                    numValueOf = null;
                }
                if (C0Q35.LIZ(numValueOf, false) && getPlayModes().contains(32L)) {
                    C0Q80 c0q808 = this.e;
                    if (c0q808 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                    } else {
                        c0q80 = c0q808;
                    }
                    if (C666900Pz3.LIZ(c0q80.S6()) && !PadConfigUtils.LIZJ() && !FoldScreenUtils.LJFF()) {
                        z2 = true;
                    }
                }
            }
            this.f5854O = z2;
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.x1 = new C0Q3B(context2, this.E, new C0C6U() { // from class: X.0Q8d
            @Override // X.C0C6U
            public final View LLILL() {
                AbstractC665900PxR baseWindowView = this.LIZ.getBaseWindowView();
                if (baseWindowView != null) {
                    return baseWindowView.getDynamicBgContainer();
                }
                return null;
            }
        });
    }

    @Override // X.C0Q2G
    public final void updateViewInLiveBg(String type, JsonObject data, C0C3W updateCallback) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        C0Q3B c0q3b = this.x1;
        if (c0q3b != null) {
            c0q3b.LIZIZ(type, data, updateCallback);
        }
    }

    public final C666690Pyi LJJI(LinkWindowLayoutConfig linkWindowLayoutConfig, int i, int i2) {
        int i3;
        linkWindowLayoutConfig.LJIIZILJ(i2);
        C315230CHe c315230CHe = C0C3A.LIZ;
        C0Q80 c0q80 = this.e;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        if (C0C3A.LJIIJ(c0q80.LJJLIIIJLJLI(), i, i2)) {
            i3 = (int) (i2 * 0.5625f);
        } else {
            i3 = i;
        }
        linkWindowLayoutConfig.LJIJ(i3, i2);
        return C666700Pyj.LIZ(i, i2, linkWindowLayoutConfig);
    }

    public final void LJJJLL(LinkWindowLayoutConfig linkWindowLayoutConfig, int i, int i2) {
        Pair<Integer, Integer> pairLJJIII = LJJIII(linkWindowLayoutConfig.LJIILIIL(), linkWindowLayoutConfig.LJIJJ(), i, i2);
        Triple triple = new Triple(pairLJJIII.getFirst(), pairLJJIII.getSecond(), "MultiLinkCommonVoiceFeedPreview#updateLayoutConfigResultIfNeed");
        Pair<Integer, Integer> livePlayerVideoSize = getLivePlayerVideoSize();
        C670840QCx c670840QCx = C668690Q4q.LIZ;
        linkWindowLayoutConfig.LJIILL = C668690Q4q.LIZ(linkWindowLayoutConfig, triple, livePlayerVideoSize);
    }

    public final void LJIJ(final LinkWindowLayoutConfig linkWindowLayoutConfig, int i, int i2) {
        LinkMicRecyclerView recyclerView;
        Pair<Integer, Integer> pairLJJIII = LJJIII(linkWindowLayoutConfig.LJIILIIL(), linkWindowLayoutConfig.LJIJJ(), i, i2);
        final int iIntValue = pairLJJIII.getFirst().intValue();
        final int iIntValue2 = pairLJJIII.getSecond().intValue();
        LJJJLL(linkWindowLayoutConfig, i, i2);
        AbstractC665900PxR abstractC665900PxR = this.j;
        if (abstractC665900PxR != null) {
            abstractC665900PxR.h2(linkWindowLayoutConfig, iIntValue, iIntValue2);
        }
        AbstractC665900PxR abstractC665900PxR2 = this.j;
        if (abstractC665900PxR2 != null) {
            abstractC665900PxR2.f2(linkWindowLayoutConfig, iIntValue, iIntValue2);
        }
        AbstractC665900PxR abstractC665900PxR3 = this.j;
        if (abstractC665900PxR3 != null && (recyclerView = abstractC665900PxR3.getRecyclerView()) != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0Q8V
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MultiLinkCommonVoiceFeedPreview multiLinkCommonVoiceFeedPreview = this.a;
                    multiLinkCommonVoiceFeedPreview.s = multiLinkCommonVoiceFeedPreview.LJJI(linkWindowLayoutConfig, iIntValue, iIntValue2);
                }
            });
        }
    }

    public final Pair<Integer, Integer> LJJIII(int i, int i2, int i3, int i4) {
        Pair<Integer, Integer> pairLIZIZ = C311790C3y.LIZIZ(i, i2, i3, i4);
        C0Q80 c0q80 = this.e;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSizeForScreenAdjust, containerWH[");
        sb.append(i3);
        sb.append(", ");
        sb.append(i4);
        sb.append("], adjustWH[");
        sb.append(pairLIZIZ.getFirst().intValue());
        sb.append(", ");
        sb.append(pairLIZIZ.getSecond().intValue());
        sb.append(']');
        c0q80.a8(iHashCode, "MultiLinkCommonVoiceFeedPreview", StringBuilderCache.release(sb), false);
        return pairLIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJIL(final int r23, int r24, final boolean r25, final boolean r26) {
        /*
            r22 = this;
            r5 = r24
            r1 = r23
            r2 = r22
            int r7 = r2.LJJII(r1, r5)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.List r0 = r2.getPlayModes()
            java.util.Iterator r6 = r0.iterator()
        L17:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L30
            java.lang.Object r0 = r6.next()
            java.lang.Number r0 = (java.lang.Number) r0
            long r3 = r0.longValue()
            int r0 = (int) r3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.add(r0)
            goto L17
        L30:
            boolean r0 = r2.W
            if (r0 == 0) goto L3c
            r0 = 7
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.remove(r0)
        L3c:
            X.0Q8P r0 = r2.f
            java.lang.String r4 = "configInnerProvider"
            r15 = 0
            if (r0 != 0) goto L47
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r15
        L47:
            int r3 = r0.LJIJJLI()
            X.0Q8P r0 = r2.f
            if (r0 != 0) goto L53
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r15
        L53:
            int r0 = r0.LJIJJLI()
            kotlin.Pair r0 = r2.LJJIII(r5, r7, r3, r0)
            kotlin.Triple r14 = new kotlin.Triple
            java.lang.Object r4 = r0.getFirst()
            java.lang.Object r3 = r0.getSecond()
            java.lang.String r0 = "MultiLinkCommonVoiceFeedPreview#initLoadLayoutConfig"
            r14.<init>(r4, r3, r0)
            long r17 = java.lang.System.currentTimeMillis()
            X.0CCt r0 = X.C314080CCt.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lc3
            X.0Q80 r0 = r2.e
            if (r0 != 0) goto L86
            java.lang.String r0 = "configOuterProvider"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r15
        L86:
            int r0 = r0.LJJLIIIJLJLI()
            boolean r0 = X.C670250QAq.LJ(r0)
            if (r0 == 0) goto Lc3
            boolean r0 = X.C1503405np.LIZJ()
            if (r0 == 0) goto Lc3
            r10 = 0
        L97:
            X.0QCx r0 = X.C668690Q4q.LIZ
            X.0Q54 r6 = new X.0Q54
            r9 = 0
            int r11 = r2.x
            X.0CD0 r13 = r2.getLayoutConfigRequestExtra()
            com.bytedance.android.livesdkapi.depend.message.ClientUIInfo r0 = r2.y
            if (r0 == 0) goto Laa
            java.util.List r15 = r0.getUiFeatureList()
        Laa:
            r16 = 12
            r12 = r9
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            X.0Q7f r14 = new X.0Q7f
            r20 = r26
            r15 = r25
            r19 = r7
            r21 = r1
            r16 = r2
            r14.<init>()
            X.C668690Q4q.LJIIJ(r6, r14)
            return
        Lc3:
            r10 = 1
            goto L97
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.feedv2.feedview.MultiLinkCommonVoiceFeedPreview.LJJIJIIJIL(int, int, boolean, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Q7r] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Q8e] */
    public MultiLinkCommonVoiceFeedPreview(Context context, int i, int i2, Boolean bool, Integer num) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i;
        this.b = i2;
        this.c = num;
        this.d = new LinkedHashMap();
        this.h = new LinkedHashMap();
        this.v = new JSONObject();
        this.z = true;
        this.M = new OnWRDSDataUpdateListener() { // from class: X.0Q7r
            public OnRoomDataSyncListener a;

            @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
            public final OnRoomDataSyncListener getDataSyncListener() {
                return this.a;
            }

            @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
            public final void setDataSyncListener(OnRoomDataSyncListener onRoomDataSyncListener) {
                this.a = onRoomDataSyncListener;
            }

            @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
            public final void LIZLLL(Object obj, String syncKey) {
                ClientUIInfo clientUIInfo;
                RoomLinkMicSyncData roomLinkMicSyncData;
                ClientUIInfo clientUIInfo2;
                RoomLinkMicSyncData roomLinkMicSyncData2;
                IOrderSingSyncData iOrderSingSyncData;
                Intrinsics.checkNotNullParameter(syncKey, "syncKey");
                C0Q80 c0q80 = this.b.e;
                List<Integer> uiFeatureList = null;
                IOrderSingSyncData iOrderSingSyncData2 = null;
                uiFeatureList = null;
                uiFeatureList = null;
                if (c0q80 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                    c0q80 = null;
                }
                int iHashCode = this.b.hashCode();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onWRDSDataUpdate  ");
                sb.append(syncKey);
                c0q80.a8(iHashCode, "MultiLinkCommonVoiceFeedPreview", StringBuilderCache.release(sb), false);
                if (Intrinsics.areEqual(syncKey, MultiPreviewSyncDataType.ORDER_SING_SYNC_DATA.getSyncKey())) {
                    MultiLinkCommonVoiceFeedPreview multiLinkCommonVoiceFeedPreview = this.b;
                    boolean z = obj instanceof IOrderSingSyncData;
                    if (z) {
                        iOrderSingSyncData = (IOrderSingSyncData) obj;
                    } else {
                        iOrderSingSyncData = null;
                    }
                    multiLinkCommonVoiceFeedPreview.f5855m = iOrderSingSyncData;
                    if (z) {
                        iOrderSingSyncData2 = (IOrderSingSyncData) obj;
                    }
                    multiLinkCommonVoiceFeedPreview.LJJ(iOrderSingSyncData2);
                    return;
                }
                if (!Intrinsics.areEqual(syncKey, MultiPreviewSyncDataType.ROOM_LINK_MIC_SYNC_DATA.getSyncKey())) {
                    return;
                }
                MultiLinkCommonVoiceFeedPreview multiLinkCommonVoiceFeedPreview2 = this.b;
                boolean z2 = obj instanceof RoomLinkMicSyncData;
                if (z2 && (roomLinkMicSyncData2 = (RoomLinkMicSyncData) obj) != null) {
                    clientUIInfo = roomLinkMicSyncData2.clientUIInfo;
                } else {
                    clientUIInfo = null;
                }
                multiLinkCommonVoiceFeedPreview2.LJJJJZ(clientUIInfo);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onWRDSDataUpdate, clientUIInfo update, data: ");
                if (z2 && (roomLinkMicSyncData = (RoomLinkMicSyncData) obj) != null && (clientUIInfo2 = roomLinkMicSyncData.clientUIInfo) != null) {
                    uiFeatureList = clientUIInfo2.getUiFeatureList();
                }
                sb2.append(uiFeatureList);
                ALogger.d("MultiLinkCommonVoiceFeedPreview", StringBuilderCache.release(sb2));
            }
        };
        this.R = new OnMessageListener() { // from class: X.0Q8e
            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage iMessage) {
                if (iMessage instanceof ILinkmicPlaymodeMessage) {
                    this.a.LJIJJLI((ILinkmicPlaymodeMessage) iMessage);
                }
            }
        };
        this.S = new ALambdaS899S0100000_15(this, 158);
        this.T = new CompositeDisposable();
        this.L0 = bool;
        this.V0 = Boolean.FALSE;
        KtvComponentSetting ktvComponentSetting = new KtvComponentSetting();
        ktvComponentSetting.e = true;
        this.v1 = ktvComponentSetting;
        C0C3V.LIZ.LIZ(hashCode(), this.b);
        VerticalNitaInflate.LIZ(R.layout.__res_0x7f0d382d, context, this, "CommonMultiLinkFeedView_container", true);
    }
}
