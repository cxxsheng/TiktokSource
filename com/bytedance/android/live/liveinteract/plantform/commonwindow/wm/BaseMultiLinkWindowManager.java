package com.bytedance.android.live.liveinteract.plantform.commonwindow.wm;

import X.AbstractC664820Pvh;
import X.AbstractC665900PxR;
import X.C061G;
import X.C0BP5;
import X.C0BRS;
import X.C0BRT;
import X.C0BRU;
import X.C0C2Z;
import X.C0C3A;
import X.C0C3Q;
import X.C0C71;
import X.C0C8C;
import X.C0C8L;
import X.C0C8M;
import X.C0CAT;
import X.C0CAV;
import X.C0CAX;
import X.C0CBI;
import X.C0CCV;
import X.C0CDQ;
import X.C0CDV;
import X.C0CFJ;
import X.C0CFM;
import X.C0CFS;
import X.C0CHZ;
import X.C0CI6;
import X.C0CID;
import X.C0CKT;
import X.C0PP1;
import X.C0Q4F;
import X.C0Q6W;
import X.C0Q70;
import X.C0Q7B;
import X.C0Q7C;
import X.C1503405np;
import X.C1593530rSe;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C294310BYs;
import X.C306630BtK;
import X.C307120Bu7;
import X.C307130Bu8;
import X.C307960BvT;
import X.C307980BvV;
import X.C308300Bw1;
import X.C308410BwC;
import X.C308420BwD;
import X.C308470BwI;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C311230C1u;
import X.C311630C3i;
import X.C311790C3y;
import X.C314360CDv;
import X.C314710CFe;
import X.C315230CHe;
import X.C641740OzZ;
import X.C641810Ozg;
import X.C641840Ozj;
import X.C659270Pmk;
import X.C662690PsG;
import X.C662760PsN;
import X.C662830PsU;
import X.C662940Psf;
import X.C663070Pss;
import X.C663430PtS;
import X.C663570Ptg;
import X.C663620Ptl;
import X.C663830Pu6;
import X.C664350Puw;
import X.C664400Pv1;
import X.C664430Pv4;
import X.C664550PvG;
import X.C665940PxV;
import X.C666080Pxj;
import X.C666140Pxp;
import X.C666150Pxq;
import X.C666190Pxu;
import X.C666200Pxv;
import X.C666250Py0;
import X.C666410PyG;
import X.C666420PyH;
import X.C666450PyK;
import X.C666540PyT;
import X.C666690Pyi;
import X.C666700Pyj;
import X.C666830Pyw;
import X.C666920Pz5;
import X.C667060PzJ;
import X.C667990Q1y;
import X.C668000Q1z;
import X.C668030Q2c;
import X.C668270Q3a;
import X.C668340Q3h;
import X.C668640Q4l;
import X.C668690Q4q;
import X.C668970Q5s;
import X.C670840QCx;
import X.C849740XEz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1419010mvA;
import X.InterfaceC1429805bx;
import X.InterfaceC1591810rPs;
import X.InterfaceC304490Bps;
import X.InterfaceC308020BvZ;
import X.InterfaceC309910Byc;
import X.InterfaceC309940Byf;
import X.InterfaceC311130C1k;
import X.InterfaceC311300C2b;
import X.InterfaceC311380C2j;
import X.InterfaceC314510CEk;
import X.InterfaceC639450Ovs;
import X.InterfaceC659280Pml;
import X.InterfaceC665780PxF;
import X.InterfaceC665890PxQ;
import X.InterfaceC666120Pxn;
import X.InterfaceC666280Py3;
import X.InterfaceC668390Q3m;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineLikeContent;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkMicRecyclerView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.dynamicelement.MultiLinkMicSeatGiftIconElement;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.theme.MultiLinkThemedCompetitionBusinessLayer;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.seatanim.SeatAnimEngineWrapper;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager;
import com.bytedance.android.live.liveinteract.plantform.datamerge.WindowListHelper;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.SeatClickType;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import com.bytedance.android.live.liveinteract.plantform.spatial.SpatialAudioStrategyManager;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractTask;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView;
import com.bytedance.android.live.liveinteract.videotalk.themecompetition.ThemedCompetitionViewManager;
import com.bytedance.android.live.liveinteract.videotalk.ui.theme.VideoLiveThemeReporter;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.ui.BackgroundLoadCallback;
import com.bytedance.android.live.ui.ClipImageView;
import com.bytedance.android.live.ui.LiveThemeController;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.event.EqualTalkRoomEvent;
import com.bytedance.android.livesdk.chatroom.interact.IVideoTalkLayoutConfig;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicUILayout;
import com.bytedance.android.livesdk.config.MULTI_LINK_MATCH_SCREEN_RIGHT_MARGIN_OPT;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.message.model.IGiftIconFlashMessage;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.bytedance.android.livesdk.model.SpatialPosition;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.model.MultiLinkMatchScreenConfig;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.xiaomi.push.BuildConfig;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS228S0300000_5;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public abstract class BaseMultiLinkWindowManager implements C0CAV, InterfaceC666120Pxn, InterfaceC1429805bx, InterfaceC665890PxQ, Observer<KVData> {
    public static final /* synthetic */ int G = 0;
    public final HSImageView A;
    public Pair<Integer, Integer> B;
    public Pair<Integer, Integer> C;
    public boolean D;
    public C0BRT E;
    public final AObjectS153S0100000_15 F;
    public final Context a;
    public final ConstraintLayout b;
    public LinkWindowLayoutConfig c;
    public final C0CCV d;
    public final C0CHZ e;
    public final DataCenter f;
    public final C0CFM g;
    public final LifecycleOwner h;
    public final InterfaceC639450Ovs i;
    public final C0C8C j;
    public C0Q70 k;
    public C0Q7C l;

    /* renamed from: m, reason: collision with root package name */
    public AbstractC665900PxR f5922m;
    public final CompositeDisposable n;
    public Disposable o;
    public C0CFJ p;
    public WindowListHelper q;
    public C659270Pmk r;
    public C666150Pxq s;

    /* renamed from: t, reason: collision with root package name */
    public ThemedCompetitionViewManager f5923t;
    public SeatAnimEngineWrapper u;
    public LiveThemeController v;
    public final boolean w;
    public boolean x;
    public int y;
    public final ViewGroup z;

    @Override // X.C0CAV
    public void A(View view) {
    }

    @Override // X.C0CAV
    public final /* synthetic */ void D() {
    }

    @Override // X.C0CAV
    public final /* synthetic */ void H() {
    }

    @Override // X.C0CAV
    public final /* synthetic */ void L() {
    }

    public abstract C0CAX LJIIJJI();

    public abstract int LJIILJJIL();

    public abstract void LJIILLIIL();

    @Override // X.InterfaceC666120Pxn
    public void LJJ(boolean z) {
    }

    public abstract boolean LJJIII();

    public void LJJIIJZLJL(C663570Ptg itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
    }

    public abstract boolean LJJIIZ();

    public void LJJIIZI(C663070Pss itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
    }

    public int LJJIJIIJIL(List<C641740OzZ> list, Map<String, Integer> posMap, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(posMap, "posMap");
        return 0;
    }

    public abstract void LJJIJL();

    public abstract void LJJIL(List<? extends AbstractC664820Pvh> list);

    public abstract void LJJIZ(List<? extends AbstractC664820Pvh> list);

    public abstract void LJJJJI();

    public void LJJL(C663070Pss itemData, boolean z) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
    }

    public void LJJLI(C663620Ptl itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
    }

    public void LJJLIIIJ() {
    }

    public void LJJLIIJ(C664550PvG itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
    }

    @Override // X.C0CAV
    @Deprecated(message = "should be deprecated")
    public final void LLZZZIL(Map<String, Long> map) {
    }

    @Override // X.C0CAV
    public /* synthetic */ void LLZZZZ(LiveCore liveCore) {
    }

    @Override // X.C0CAV
    public final /* synthetic */ void M() {
    }

    @Override // X.C0CAV
    public /* synthetic */ List N(boolean z) {
        return null;
    }

    @Override // X.C0CAV
    @Deprecated(message = "should be deprecated", replaceWith = @ReplaceWith(expression = "false", imports = {}))
    public final boolean O() {
        return false;
    }

    @Override // X.C0CAV
    public void P() {
        this.x = false;
    }

    @Override // X.C0CAV
    public /* synthetic */ void Q() {
    }

    @Override // X.C0CAV
    @Deprecated(message = "should replace by LinkUserDataMergeCenter")
    public final void b() {
    }

    @Override // X.C0CAV
    @Deprecated(message = "should be deprecated")
    public final void f() {
    }

    @Override // X.C0CAV
    @Deprecated(message = "should be deprecated, pipMode already useless.", replaceWith = @ReplaceWith(expression = "null", imports = {}))
    public final void getAnchorView() {
    }

    @Override // X.C0CAV
    public /* synthetic */ List getHeadPointList() {
        return null;
    }

    @Override // X.C0CAV
    public /* synthetic */ RecyclerView getMicSeatRecyclerView() {
        return null;
    }

    @Override // X.C0CAV
    public /* synthetic */ C666190Pxu getTopLeftSeatFrameInfo() {
        return null;
    }

    @Override // X.C0CAV
    public /* synthetic */ int getUserCount() {
        return 0;
    }

    @Override // X.C0CAV
    public /* synthetic */ boolean isDynamicAnimating() {
        return false;
    }

    @Override // X.C0CAV
    public /* synthetic */ FrameLayout j() {
        return null;
    }

    @Override // X.C0CAV
    public /* synthetic */ FrameLayout m() {
        return null;
    }

    @Override // X.C0CAV
    public /* synthetic */ void o(boolean z, String str, int i) {
    }

    @Override // X.C0CAV
    public final void onResume() {
    }

    @Override // X.C0CAV
    public /* bridge */ /* synthetic */ void onRoomRootViewTouchEvent(View view, MotionEvent motionEvent) {
        C0CDQ.LIZ(this, view, motionEvent);
    }

    @Override // X.C0CAV
    @Deprecated(message = "replace by LinkUserDataMergeCenter")
    public final void onTalkStateUpdated(String[] strArr, boolean[] zArr) {
    }

    @Override // X.C0CAV
    public final /* synthetic */ void p() {
    }

    @Override // X.C0CAV
    public void q() {
    }

    @Override // X.C0CAV
    public final void s() {
    }

    @Override // X.C0CAV
    public /* synthetic */ void setDynamicAnimatorListener(Function0 function0) {
    }

    @Override // X.C0CAV
    @Deprecated(message = "should be deprecated")
    public final void t() {
    }

    @Override // X.C0CAV
    @Deprecated(message = "should be deprecated")
    public final void x() {
    }

    @Override // X.C0CAV
    public final /* synthetic */ boolean y(String str) {
        return false;
    }

    @Override // X.C0CAV
    public final InterfaceC665780PxF getLinkWindowLayoutConfig() {
        return this.c;
    }

    @Override // X.C0CAV
    public final InterfaceC665780PxF n() {
        return this.c;
    }

    @Override // X.C0CAV
    public final int C() {
        return LJII();
    }

    @Override // X.C0CAV
    public final IVideoTalkLayoutConfig J() {
        return LJIIJJI();
    }

    @Override // X.C0CAV
    public final int LJLLILLLL() {
        return this.c.LJIILJJIL();
    }

    @Override // X.C0CAV
    public final void a() {
        WindowListHelper windowListHelper = this.q;
        if (windowListHelper != null) {
            windowListHelper.LJIILLIIL();
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return this.h.getLifecycle();
    }

    @Override // X.C0CAV
    public final void i() {
        C668970Q5s.LJJIJLIJ().LIZJ();
    }

    @Override // X.C0CAV
    public final ViewGroup F() {
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null) {
            return abstractC665900PxR.getFirstSeatVHShadowFloatContainer();
        }
        return null;
    }

    public final void LJJJZ() {
        TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: X.0Pxt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BaseMultiLinkWindowManager baseMultiLinkWindowManager = this.a;
                int iLJIIIIZZ = baseMultiLinkWindowManager.LJIIIIZZ();
                int iLJII = baseMultiLinkWindowManager.LJII();
                baseMultiLinkWindowManager.LIZLLL(iLJIIIIZZ, iLJII, true);
                baseMultiLinkWindowManager.LJJIJIL(iLJIIIIZZ, iLJII, true);
                BaseMultiLinkWindowManager baseMultiLinkWindowManager2 = this.a;
                AbstractC665900PxR abstractC665900PxR = baseMultiLinkWindowManager2.f5922m;
                if (abstractC665900PxR != null) {
                    abstractC665900PxR.d2(baseMultiLinkWindowManager2.c, baseMultiLinkWindowManager2.LJIIIIZZ(), this.a.LJII());
                }
            }
        });
    }

    @Override // X.C0CAV
    public final ViewGroup e() {
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null) {
            return abstractC665900PxR.getFirstSeatVHShadowContainer();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0CJG] */
    public final void LJIJJLI() {
        ?? r1 = new InterfaceC311300C2b() { // from class: X.0CJG
            @Override // X.InterfaceC311300C2b
            public final void LIZIZ(IGiftIconFlashMessage message) {
                Intrinsics.checkNotNullParameter(message, "message");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onGiftIconFlashMessage: ");
                sb.append(message);
                ALogger.d("BaseMultiLinkWindowManager", StringBuilderCache.release(sb));
                C307980BvV c307980BvV = C311230C1u.LIZ;
                if (c307980BvV != null) {
                    c307980BvV.LJLLL(C0CAS.LIZIZ, new C0CAQ(message));
                }
            }

            @Override // X.InterfaceC311300C2b
            public final void LIZ(QuickInteractTask task) {
                C664400Pv1 multiAdapterWrapper;
                C664680PvT c664680PvTLJIIJJI;
                LinkMicRecyclerView recyclerView;
                Intrinsics.checkNotNullParameter(task, "task");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceiveInteractTask: ");
                sb.append(task);
                ALogger.d("BaseMultiLinkWindowManager", StringBuilderCache.release(sb));
                if (C311630C3i.LJ(this.LIZ.c.LJIJJ())) {
                    AbstractC665900PxR abstractC665900PxR = this.LIZ.f5922m;
                    if (abstractC665900PxR != null && (multiAdapterWrapper = abstractC665900PxR.getMultiAdapterWrapper()) != null) {
                        Object objFindViewHolderForAdapterPosition = null;
                        int iLIZ = multiAdapterWrapper.LIZ(task.LIZ, null);
                        AbstractC665900PxR abstractC665900PxR2 = this.LIZ.f5922m;
                        if (abstractC665900PxR2 != null && (recyclerView = abstractC665900PxR2.getRecyclerView()) != null) {
                            objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iLIZ);
                        }
                        if ((objFindViewHolderForAdapterPosition instanceof InterfaceC659280Pml) && (c664680PvTLJIIJJI = ((InterfaceC659280Pml) objFindViewHolderForAdapterPosition).LJJJJJL().LJIIJJI()) != null) {
                            ALogger.d("MultiLinkGuestMicSeatBasicLayer", "onReceiveInteractTask");
                            MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement = c664680PvTLJIIJJI.f1981m;
                            if (multiLinkMicSeatGiftIconElement != null) {
                                multiLinkMicSeatGiftIconElement.LIZ(task);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                C307980BvV c307980BvV = C311230C1u.LIZ;
                if (c307980BvV == null) {
                    return;
                }
                c307980BvV.LJLLL(C0CJE.LIZIZ, new C0CJF(task));
            }

            @Override // X.InterfaceC311300C2b
            public final int LIZJ(QuickInteractTask task) {
                int iLJIJI;
                C659270Pmk c659270Pmk;
                int iIntValue;
                Integer numValueOf;
                LinkMicQuickInteractView linkMicQuickInteractView;
                Integer numValueOf2;
                Intrinsics.checkNotNullParameter(task, "task");
                WindowListHelper windowListHelper = this.LIZ.q;
                if (windowListHelper == null || (iLJIJI = windowListHelper.LJIJI(task.LIZ)) < 0 || (c659270Pmk = this.LIZ.r) == null) {
                    return -1;
                }
                RecyclerView recyclerView = c659270Pmk.LIZ;
                Object objFindViewHolderForAdapterPosition = null;
                if (recyclerView != null) {
                    objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iLJIJI);
                }
                if (!(objFindViewHolderForAdapterPosition instanceof InterfaceC659280Pml)) {
                    return -1;
                }
                C663830Pu6 c663830Pu6LJJJJJL = ((InterfaceC659280Pml) objFindViewHolderForAdapterPosition).LJJJJJL();
                c663830Pu6LJJJJJL.getClass();
                int i = task.LJI;
                if (i != 0) {
                    if (i != 4) {
                        numValueOf = -1;
                    } else {
                        MultiLinkThemedCompetitionBusinessLayer multiLinkThemedCompetitionBusinessLayerLJIJJ = c663830Pu6LJJJJJL.LJIJJ();
                        if (multiLinkThemedCompetitionBusinessLayerLJIJJ == null) {
                            return -1;
                        }
                        numValueOf = Integer.valueOf(multiLinkThemedCompetitionBusinessLayerLJIJJ.LJIIJJI().getState());
                    }
                } else {
                    C664680PvT c664680PvTLJIIJJI = c663830Pu6LJJJJJL.LJIIJJI();
                    if (c664680PvTLJIIJJI == null) {
                        return -1;
                    }
                    MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement = c664680PvTLJIIJJI.f1981m;
                    if (multiLinkMicSeatGiftIconElement != null && (linkMicQuickInteractView = multiLinkMicSeatGiftIconElement.LIZIZ) != null && (numValueOf2 = Integer.valueOf(linkMicQuickInteractView.getState())) != null) {
                        iIntValue = numValueOf2.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    numValueOf = Integer.valueOf(iIntValue);
                }
                if (numValueOf == null) {
                    return -1;
                }
                return numValueOf.intValue();
            }
        };
        InterfaceC311380C2j.LJJJJJL.getClass();
        InterfaceC311380C2j interfaceC311380C2jLIZ = C0C2Z.LIZ();
        if (interfaceC311380C2jLIZ != 0) {
            interfaceC311380C2jLIZ.d9(r1);
        }
    }

    public final String LJJJJJL() {
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        return currentUserIdStr;
    }

    @Override // X.C0CAV
    public final void exitRoom() {
        if (C668970Q5s.LJJJJ().LJFF()) {
            C668270Q3a.LIZ("BaseMultiLinkWindowManger", "exitRoom");
            AbstractC665900PxR abstractC665900PxR = this.f5922m;
            if (abstractC665900PxR != null) {
                abstractC665900PxR.V1("exitRoom");
            }
        }
    }

    public void LJI() {
        C0Q7B themeManager;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        IVoiceLiveTheme iVoiceLiveThemeLJIIIZ = null;
        if (iInteractService != null) {
            themeManager = iInteractService.getThemeManager(C309430Bxq.LJJI());
        } else {
            themeManager = null;
        }
        if (themeManager != null) {
            themeManager.LJFF(this.F, 3);
        }
        LiveThemeController liveThemeController = this.v;
        if (liveThemeController != null) {
            if (themeManager != null) {
                iVoiceLiveThemeLJIIIZ = themeManager.LJIIIZ(3);
            }
            liveThemeController.unload(iVoiceLiveThemeLJIIIZ);
        }
    }

    public final int LJII() {
        View currentLivePlayerParent = C662830PsU.a.getCurrentLivePlayerParent();
        if (currentLivePlayerParent != null) {
            Integer numValueOf = Integer.valueOf(currentLivePlayerParent.getHeight());
            if (numValueOf.intValue() > 0) {
                return numValueOf.intValue();
            }
        }
        Integer numValueOf2 = Integer.valueOf(this.b.getHeight());
        if (numValueOf2.intValue() > 0) {
            return numValueOf2.intValue();
        }
        return C1621630sBy.LJIL();
    }

    public final int LJIIIIZZ() {
        View currentLivePlayerParent = C662830PsU.a.getCurrentLivePlayerParent();
        if (currentLivePlayerParent != null) {
            Integer numValueOf = Integer.valueOf(currentLivePlayerParent.getWidth());
            if (numValueOf.intValue() > 0) {
                return numValueOf.intValue();
            }
        }
        Integer numValueOf2 = Integer.valueOf(this.b.getWidth());
        if (numValueOf2.intValue() > 0) {
            return numValueOf2.intValue();
        }
        return C1621630sBy.LJJI();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Pv3] */
    public C0Q70 LJIJI() {
        return new C0Q70(this.w, (ClipImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id._0fr_res_0x7f0aac4c), (ClipImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.gql), new BackgroundLoadCallback() { // from class: X.0Pv3
            @Override // com.bytedance.android.live.ui.BackgroundLoadCallback
            public final void onStart(IVoiceLiveTheme theme, IImageModel iImageModel) {
                Long lValueOf;
                IRoom value;
                Intrinsics.checkNotNullParameter(theme, "theme");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[ThemePreLoad] initTheme, roomId=");
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null && (value = room.getValue()) != null) {
                    lValueOf = Long.valueOf(value.getId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                sb.append(", BaseMultiLinkWindowManager background load onStart");
                C668270Q3a.LIZ("BaseMultiLinkWindowManager", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.android.live.ui.BackgroundLoadCallback
            public final void onComplete(boolean z, IVoiceLiveTheme theme, IImageModel iImageModel) {
                Long lValueOf;
                IRoom value;
                Intrinsics.checkNotNullParameter(theme, "theme");
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[ThemePreLoad] initTheme, roomId=");
                    InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                    if (room != null && (value = room.getValue()) != null) {
                        lValueOf = Long.valueOf(value.getId());
                    } else {
                        lValueOf = null;
                    }
                    sb.append(lValueOf);
                    sb.append(", BaseMultiLinkWindowManager background load success");
                    C668270Q3a.LIZ("BaseMultiLinkWindowManager", StringBuilderCache.release(sb));
                    MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
                    if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
                        IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(multiSceneEnterRoomStatisticsUtilsLIZ, "background_Load", 0L, 2, null);
                    }
                }
            }
        });
    }

    public final void LJJJJJ() {
        boolean z = C668340Q3h.LIZ;
        Integer numValueOf = Integer.valueOf(this.c.LJIJJ());
        IRoom value = null;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        }
        if (!C668340Q3h.LJIIIIZZ(numValueOf, 0, value)) {
            this.f.lambda$put$1("cmd_multi_enter_room_remove_view_mock", Boolean.TRUE);
            this.f.lambda$put$1("cmd_voice_chat_room_show_background", new C666920Pz5("observeWindowDraw_immediately"));
        }
    }

    public void LJJJJLL() {
        C666150Pxq c666150Pxq = this.s;
        if (c666150Pxq != null) {
            c666150Pxq.LIZLLL.LJLLL(C308420BwD.LIZIZ, null);
            C307980BvV c307980BvV = C311230C1u.LIZ;
            if (c307980BvV != null) {
                c307980BvV.LJZI(C666450PyK.LIZIZ);
            }
            C307980BvV c307980BvV2 = C311230C1u.LIZ;
            if (c307980BvV2 != null) {
                c307980BvV2.LJZI(C666410PyG.LIZIZ);
            }
            C307980BvV c307980BvV3 = C311230C1u.LIZ;
            if (c307980BvV3 != null) {
                c307980BvV3.LJZI(C666420PyH.LIZIZ);
            }
            C307980BvV c307980BvV4 = C311230C1u.LIZ;
            if (c307980BvV4 != null) {
                c307980BvV4.LJZI(C0CDV.LIZIZ);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c666150Pxq.LIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c666150Pxq.LIZIZ);
        }
    }

    public WindowListHelper LJJLIIIJILLIZJL() {
        int size;
        IRoom value;
        List<C666830Pyw> listLJIIIIZZ = this.c.LJIIIIZZ();
        int size2 = 0;
        if (listLJIIIIZZ != null) {
            size = listLJIIIIZZ.size();
        } else {
            size = 0;
        }
        List<C668640Q4l> listLJIIJJI = this.c.LJIIJJI();
        if (listLJIIJJI != null) {
            size2 = listLJIIJJI.size();
        }
        C666250Py0 c666250Py0 = new C666250Py0(size + size2);
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        return new WindowListHelper(value, this.w, this.c, c666250Py0, this.e);
    }

    @Override // X.C0CAV
    public final void l() {
        ALogger.i("BaseMultiLinkWindowManager", "updateCurrentLinkWindowLayoutConfig");
        LJJJLIIL(this.c, false, "");
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null) {
            abstractC665900PxR.setViewValid(true);
        }
        AbstractC665900PxR abstractC665900PxR2 = this.f5922m;
        if (abstractC665900PxR2 != null) {
            abstractC665900PxR2.f2(this.c, LJIIIIZZ(), LJII());
        }
    }

    @Override // X.C0CAV
    public final List<AbstractC664820Pvh> w() {
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        C664400Pv1 multiAdapterWrapper;
        List list;
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR == null || (multiAdapterWrapper = abstractC665900PxR.getMultiAdapterWrapper()) == null || (list = multiAdapterWrapper.LIZ) == null) {
            WindowListHelper windowListHelper = this.q;
            if (windowListHelper == null || (behaviorSubject = windowListHelper.LJ) == null || (value = behaviorSubject.getValue()) == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return value;
        }
        return list;
    }

    @Override // X.C0CAV
    public void E() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendPlayViewActionAfterUpdateFullMode playModeViewManager=");
        sb.append(this.s);
        ALogger.i("BaseMultiLinkWindowManager", StringBuilderCache.release(sb));
        if (C0Q4F.LIZIZ()) {
            LJIJJLI();
            C666150Pxq c666150Pxq = this.s;
            if (c666150Pxq != null) {
                ALogger.i("PlayModeViewManager", "sendPlayViewActionAfterUpdateFullMode");
                boolean z2 = c666150Pxq.LIZLLL instanceof InterfaceC309940Byf;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("callBack:");
                sb2.append(c666150Pxq.LIZLLL);
                sb2.append(", isVideoWidget:");
                C0CFM c0cfm = c666150Pxq.LIZLLL;
                if (!(c0cfm instanceof InterfaceC309940Byf) && !(c0cfm instanceof InterfaceC309910Byc)) {
                    z = false;
                } else {
                    z = true;
                }
                sb2.append(z);
                ALogger.i("PlayModeViewManager", StringBuilderCache.release(sb2));
                c666150Pxq.LIZLLL.LJLLL(C308410BwC.LIZIZ, new C308470BwI(c666150Pxq.LIZ, c666150Pxq.LIZIZ, c666150Pxq.LIZJ));
            }
        }
    }

    public C0BRT LJFF() {
        if (C311630C3i.LJ(this.c.LJIJJ())) {
            return new C0BRS(this.c.LJIJJ(), new ColorDrawable(C1621630sBy.LJ(R.color.__res_0x7f062061)));
        }
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.c;
        List<String> list = C665940PxV.LIZ;
        return new C0BRU(linkWindowLayoutConfig, C665940PxV.LIZ(linkWindowLayoutConfig.LJIJJ()), new ColorDrawable(C1621630sBy.LJ(R.color.__res_0x7f06231e)));
    }

    public boolean LJJIJ() {
        if (((Boolean) C0Q6W.LLLLII.getValue(null, C0Q6W.LIZ[178])).booleanValue()) {
            if (!LinkMicUILayout.isDynamicFloatWindow(this.c.LJIJJ())) {
                if (C0BP5.LIZ(Integer.valueOf(this.c.LJIILIIL()), Integer.valueOf(this.c.LJIJJ())) && this.c.LJFF() == 1) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public final void LJJJIL() {
        ViewTreeObserver viewTreeObserver;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        Disposable disposableSubscribe;
        WindowListHelper windowListHelperLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
        this.q = windowListHelperLJJLIIIJILLIZJL;
        if (windowListHelperLJJLIIIJILLIZJL != null) {
            windowListHelperLJJLIIIJILLIZJL.LJIIZILJ();
        }
        this.f.lambda$put$1("data_multi_link_window_list_helper_init", Boolean.TRUE);
        WindowListHelper windowListHelper = this.q;
        if (windowListHelper != null && (behaviorSubject = windowListHelper.LJ) != null && (disposableSubscribe = behaviorSubject.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 226), 95))) != null) {
            this.n.add(disposableSubscribe);
        }
        Disposable disposableSubscribe2 = RxUtilKt.LJ(this.e.LJI).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS890S0100000_6(this, 260), 95));
        if (disposableSubscribe2 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.n);
        }
        final AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null && (viewTreeObserver = abstractC665900PxR.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0C0H
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2;
                    if (abstractC665900PxR.getHeight() > 0 && abstractC665900PxR.getChildCount() > 0) {
                        AbstractC665900PxR abstractC665900PxR2 = this.f5922m;
                        if (abstractC665900PxR2 != null && (viewTreeObserver2 = abstractC665900PxR2.getViewTreeObserver()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                        }
                        this.f.lambda$put$1("cmd_multi_link_micseat_render_complete", Boolean.TRUE);
                    }
                }
            });
        }
        LJJJJI();
        AbstractC665900PxR abstractC665900PxR2 = this.f5922m;
        if (abstractC665900PxR2 != null) {
            abstractC665900PxR2.z = this.q;
        }
    }

    @Override // X.C0CAV
    public C666080Pxj getLinkmicAreaFrameInfo() {
        LinkMicRecyclerView recyclerView;
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null && (recyclerView = abstractC665900PxR.getRecyclerView()) != null) {
            C666080Pxj c666080PxjLIZLLL = C666200Pxv.LIZLLL(recyclerView);
            C666190Pxu c666190Pxu = c666080PxjLIZLLL.LIZJ;
            LinkWindowLayoutConfig linkWindowLayoutConfig = this.c;
            c666190Pxu.LJ = linkWindowLayoutConfig.LJIILIIL;
            List<Integer> list = linkWindowLayoutConfig.LJIILLIIL;
            if (list != null) {
                c666080PxjLIZLLL.LIZIZ = list;
            }
            return c666080PxjLIZLLL;
        }
        boolean z = C668340Q3h.LIZ;
        Integer numValueOf = Integer.valueOf(this.c.LJIJJ());
        IRoom value = null;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        }
        C666080Pxj c666080PxjLIZ = null;
        if (C668340Q3h.LJIIIIZZ(numValueOf, 0, value)) {
            LinkWindowLayoutConfig linkWindowLayoutConfig2 = this.c;
            if (!(linkWindowLayoutConfig2 instanceof LinkWindowLayoutConfig) || linkWindowLayoutConfig2 == null) {
                return null;
            }
            Pair<Integer, Integer> pairLJIILIIL = LJIILIIL(LJIIIIZZ(), LJII());
            c666080PxjLIZ = C666200Pxv.LIZ(linkWindowLayoutConfig2, pairLJIILIIL.getFirst().intValue(), pairLJIILIIL.getSecond().intValue());
            c666080PxjLIZ.LIZJ.LJ = linkWindowLayoutConfig2.LJIILIIL;
            List<Integer> list2 = linkWindowLayoutConfig2.LJIILLIIL;
            if (list2 != null) {
                c666080PxjLIZ.LIZIZ = list2;
            }
        }
        return c666080PxjLIZ;
    }

    public final int LJIIJ() {
        int i;
        InterfaceC666280Py3 rvLayoutManager;
        int i2;
        LinkMicRecyclerView recyclerView;
        if (!FoldScreenUtils.LJ() && !PadConfigUtils.LIZJ()) {
            i = 128;
        } else {
            i = 256;
        }
        MULTI_LINK_MATCH_SCREEN_RIGHT_MARGIN_OPT multi_link_match_screen_right_margin_opt = MULTI_LINK_MATCH_SCREEN_RIGHT_MARGIN_OPT.INSTANCE;
        MultiLinkMatchScreenConfig value = multi_link_match_screen_right_margin_opt.getValue();
        if (value != null && value.enable) {
            Pair<Integer, Integer> pairLJIIJ = null;
            Integer numLJI = C309430Bxq.LJI();
            IRoom value2 = null;
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null) {
                value2 = room.getValue();
            }
            if (C668340Q3h.LJIIIIZZ(numLJI, 0, value2)) {
                AbstractC665900PxR abstractC665900PxR = this.f5922m;
                if (abstractC665900PxR != null) {
                    pairLJIIJ = abstractC665900PxR.E1(1, this.c.LJIILL);
                }
            } else {
                AbstractC665900PxR abstractC665900PxR2 = this.f5922m;
                if (abstractC665900PxR2 != null && (rvLayoutManager = abstractC665900PxR2.getRvLayoutManager()) != null) {
                    pairLJIIJ = rvLayoutManager.LJIIJ(1);
                }
            }
            int[] iArr = new int[2];
            AbstractC665900PxR abstractC665900PxR3 = this.f5922m;
            if (abstractC665900PxR3 != null && (recyclerView = abstractC665900PxR3.getRecyclerView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(recyclerView, iArr);
            }
            if (pairLJIIJ != null) {
                MultiLinkMatchScreenConfig value3 = multi_link_match_screen_right_margin_opt.getValue();
                if (value3 != null) {
                    i2 = value3.rightMargin;
                } else {
                    i2 = 12;
                }
                return i2 + ((int) C1621630sBy.LJJIJ((C1621630sBy.LJJI() - pairLJIIJ.getFirst().intValue()) - iArr[0]));
            }
            return i;
        }
        return i;
    }

    public final void LJJIFFI() {
        Long lValueOf;
        C0Q7B themeManager;
        IRoom value;
        if (!LJJIJ()) {
            MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
            if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
                IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(multiSceneEnterRoomStatisticsUtilsLIZ, "background_Load", 0L, 2, null);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ThemePreLoad] initTheme, roomId=");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        IVoiceLiveTheme iVoiceLiveThemeLJIIIZ = null;
        if (room != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", BaseMultiLinkWindowManager#initTheme begin load background");
        C668270Q3a.LIZ("BaseMultiLinkWindowManager", StringBuilderCache.release(sb));
        C0Q70 c0q70LJIJI = LJIJI();
        this.k = c0q70LJIJI;
        if (c0q70LJIJI != null) {
            C662690PsG c662690PsG = new C662690PsG();
            c662690PsG.setBackground(c0q70LJIJI);
            Lazy<VideoLiveThemeReporter> lazy = VideoLiveThemeReporter.LJFF;
            boolean z = this.w;
            Lazy<VideoLiveThemeReporter> lazy2 = VideoLiveThemeReporter.LJFF;
            lazy2.getValue().LIZ = z;
            c662690PsG.setCallback(lazy2.getValue());
            this.v = c662690PsG.create();
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            themeManager = iInteractService.getThemeManager(C309430Bxq.LJJI());
            if (themeManager != null) {
                iVoiceLiveThemeLJIIIZ = themeManager.LJIIIZ(LJIILJJIL());
            }
        } else {
            themeManager = null;
        }
        LiveThemeController liveThemeController = this.v;
        if (liveThemeController != null) {
            liveThemeController.load(iVoiceLiveThemeLJIIIZ);
        }
        if (themeManager != null) {
            themeManager.LJIILIIL(LJIILJJIL(), this, this.F);
        }
    }

    public void LJJJ() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        C315230CHe c315230CHe = C0C3A.LIZ;
        if (!C0C3A.LJ(Integer.valueOf(this.c.LJIILIIL()), Integer.valueOf(this.c.LJIJJ()))) {
            LinkWindowLayoutConfig linkWindowLayoutConfig = this.c;
            Intrinsics.checkNotNull(linkWindowLayoutConfig, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig");
            C667060PzJ c667060PzJ = linkWindowLayoutConfig.LJIILL;
            if (c667060PzJ != null) {
                C1593530rSe.A.getClass();
                C1593530rSe c1593530rSeLIZ = C061G.LIZ();
                if (c1593530rSeLIZ != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c1593530rSeLIZ.f.LIZ(c1593530rSeLIZ, C1593530rSe.B[4])) != null) {
                    C0CFS c0cfs = c667060PzJ.LIZJ;
                    interfaceC1162304Zu2.setValue(Integer.valueOf(c0cfs.LIZIZ + c0cfs.LIZLLL));
                }
                if (this.c.LJIJJ() == 43) {
                    int i = 0;
                    if (!c667060PzJ.LIZLLL.isEmpty()) {
                        i = c667060PzJ.LIZLLL.get(0).LJFF;
                    }
                    int iLIZJ = C1621630sBy.LIZJ(30.0f);
                    C1593530rSe c1593530rSeLIZ2 = C061G.LIZ();
                    if (c1593530rSeLIZ2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1593530rSeLIZ2.k.LIZ(c1593530rSeLIZ2, C1593530rSe.B[9])) != null) {
                        interfaceC1162304Zu.setValue(Integer.valueOf((c667060PzJ.LIZJ.LIZLLL - i) + iLIZJ));
                    }
                }
            }
        }
    }

    @Override // X.C0CAV
    public void end() {
        C664400Pv1 multiAdapterWrapper;
        LJJJJLL();
        InterfaceC311380C2j.LJJJJJL.getClass();
        InterfaceC311380C2j interfaceC311380C2jLIZ = C0C2Z.LIZ();
        if (interfaceC311380C2jLIZ != null) {
            interfaceC311380C2jLIZ.d9(null);
        }
        LJJIJIL(0, 0, false);
        if (this.f5923t != null) {
            C307130Bu8.e.getClass();
            InterfaceC311130C1k interfaceC311130C1kLIZLLL = C307120Bu7.LIZLLL();
            if (interfaceC311130C1kLIZLLL != null) {
                interfaceC311130C1kLIZLLL.W8(null);
            }
        }
        this.f.lambda$put$1("data_themed_competition_view_manager", null);
        DataCenter dataCenter = this.f;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_common_talk_room_match_screen", -1);
        }
        this.y = -1;
        C0CFJ c0cfj = this.p;
        if (c0cfj != null) {
            c0cfj.LIZ.clear();
        }
        SeatAnimEngineWrapper seatAnimEngineWrapper = this.u;
        if (seatAnimEngineWrapper != null) {
            seatAnimEngineWrapper.LIZIZ();
        }
        this.f.lambda$put$1("cmd_equal_talkroom_state_change", new EqualTalkRoomEvent(1));
        WindowListHelper windowListHelper = this.q;
        if (windowListHelper != null) {
            windowListHelper.LIZJ();
        }
        this.n.clear();
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null) {
            if (C668970Q5s.LJJJJ().LJFF() && abstractC665900PxR.x) {
                C849740XEz animAdapter = abstractC665900PxR.getAnimAdapter();
                if (animAdapter != null && (multiAdapterWrapper = abstractC665900PxR.getMultiAdapterWrapper()) != null && ((ArrayList) multiAdapterWrapper.LIZIZ).contains(animAdapter)) {
                    ((ArrayList) multiAdapterWrapper.LIZIZ).remove(animAdapter);
                }
                abstractC665900PxR.setMultiAdapterWrapper(new C664400Pv1());
                abstractC665900PxR.k = new C664350Puw();
                abstractC665900PxR.V1(BuildConfig.BUILD_TYPE);
            } else {
                LinkMicRecyclerView linkMicRecyclerView = abstractC665900PxR.c;
                if (linkMicRecyclerView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linkMicRecyclerView);
                }
                LinkMicRecyclerView linkMicRecyclerView2 = abstractC665900PxR.c;
                if (linkMicRecyclerView2 != null) {
                    linkMicRecyclerView2.setAdapter(null);
                }
                C664400Pv1 multiAdapterWrapper2 = abstractC665900PxR.getMultiAdapterWrapper();
                if (multiAdapterWrapper2 != null) {
                    ((ArrayList) multiAdapterWrapper2.LIZIZ).clear();
                }
            }
            if (C668970Q5s.LJJJJ().LJFF()) {
                LinkMicRecyclerViewContainer linkMicRecyclerViewContainer = abstractC665900PxR.d;
                if (linkMicRecyclerViewContainer != null) {
                    ((ArrayList) linkMicRecyclerViewContainer.b).clear();
                }
            } else {
                LinkMicRecyclerView linkMicRecyclerView3 = abstractC665900PxR.c;
                if (linkMicRecyclerView3 != null) {
                    ((ArrayList) linkMicRecyclerView3.d).clear();
                }
            }
            LinkMicRecyclerView linkMicRecyclerView4 = abstractC665900PxR.f;
            if (linkMicRecyclerView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linkMicRecyclerView4);
            }
            LinkMicRecyclerView linkMicRecyclerView5 = abstractC665900PxR.f;
            if (linkMicRecyclerView5 != null) {
                linkMicRecyclerView5.setAdapter(null);
            }
            C664400Pv1 multiAdapterWrapper3 = abstractC665900PxR.getMultiAdapterWrapper();
            if (multiAdapterWrapper3 != null) {
                multiAdapterWrapper3.LIZ = new ArrayList();
            }
            abstractC665900PxR.n = false;
            abstractC665900PxR.x = false;
            abstractC665900PxR.y = false;
        }
        LJI();
        if (C668970Q5s.LJJJJI()) {
            C667990Q1y.h.getClass();
            C667990Q1y c667990Q1yLIZ = C668000Q1z.LIZ(null);
            if (c667990Q1yLIZ != null) {
                c667990Q1yLIZ.g = null;
            }
        }
    }

    @Override // X.C0CAV
    public final void d(int i) {
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null) {
            abstractC665900PxR.e2();
        }
    }

    @Override // X.C0CAV
    @Deprecated(message = "should replace by LinkUserDataMergeCenter")
    public final void LIZIZ(String str) {
        this.g.q8().remove(str);
    }

    @Override // X.C0CAV
    public final int LJIJ(String str) {
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null) {
            return abstractC665900PxR.L1(str);
        }
        return -1;
    }

    @Override // X.InterfaceC666120Pxn
    public final void LJJLIIIJLLLLLLLZ(ILinkMicDynamicEmojiMessage emojiMessage) {
        Intrinsics.checkNotNullParameter(emojiMessage, "emojiMessage");
        this.f.lambda$put$1("cmd_show_dynamic_emoji_in_comment", emojiMessage);
    }

    public static boolean LJJII(InterfaceC668390Q3m interfaceC668390Q3m) {
        Integer numLJI = C309430Bxq.LJI();
        IRoom value = null;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        }
        if (!C668340Q3h.LJIIIIZZ(numLJI, 0, value) || interfaceC668390Q3m == null) {
            return false;
        }
        return true;
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: LJJIJLIJ, reason: merged with bridge method [inline-methods] */
    public void onChanged(KVData value) {
        Intrinsics.checkNotNullParameter(value, "value");
        String key = value.getKey();
        if (key.hashCode() == -2111884430 && key.equals("cmd_multi_enter_room_lynx_micseat_remove_view_mock")) {
            UtilityKotlinExtentionsKt.LJJ(this.b);
        }
    }

    @Override // X.C0CAV
    @Deprecated(message = "replace by LinkUserDataMergeCenter")
    public void onSeiUpdated(SeiAppData seiAppData) {
        if (seiAppData != null && !this.x) {
            this.x = true;
            C666150Pxq c666150Pxq = this.s;
            if (c666150Pxq != null) {
                c666150Pxq.LIZLLL.LJLLL(new C0CAT() { // from class: X.0PyI
                }, null);
            }
        }
    }

    public static C0CBI LJIIL(boolean z) {
        if (z) {
            InterfaceC304490Bps.O3.getClass();
            InterfaceC304490Bps interfaceC304490BpsLIZ = C0C8L.LIZ();
            if (interfaceC304490BpsLIZ != null) {
                return interfaceC304490BpsLIZ.getAnchorRtcManager();
            }
            return null;
        }
        C0C3Q.Q3.getClass();
        C0C3Q c0c3qLIZ = C0C8M.LIZ();
        if (c0c3qLIZ != null) {
            return c0c3qLIZ.LLZ();
        }
        return null;
    }

    public final C0CI6 LJIIIZ(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        List<C0CI6> value = this.e.LJI.getValue();
        Object obj = null;
        if (value == null) {
            return null;
        }
        Iterator<T> it = value.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((C0CI6) next).LIZ.getInteractId(), interactId)) {
                obj = next;
                break;
            }
        }
        return (C0CI6) obj;
    }

    public final boolean LJJIIJ(IBaseUser iBaseUser) {
        String idString;
        if (iBaseUser != null) {
            idString = iBaseUser.getIdString();
        } else {
            idString = null;
        }
        if (Intrinsics.areEqual(idString, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
            return true;
        }
        return false;
    }

    public final void LJJJLZIJ(long j) {
        int userPosition;
        C0CFJ c0cfj = this.p;
        if (c0cfj != null) {
            c0cfj.LIZ(LJIIJJI().LIZ, j);
        }
        C0CHZ c0chz = this.e;
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLJJIIJZLJL = c0chz.LJJIIJZLJL(currentUserIdStr);
        if (iLinkPlayerInfoBridgeLJJIIJZLJL != null) {
            userPosition = iLinkPlayerInfoBridgeLJJIIJZLJL.getUserPosition();
        } else {
            userPosition = -1;
        }
        LJJJJL(userPosition, (int) j);
    }

    public static void LJJIJIIJI(C664550PvG itemData) {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        String str;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        IBaseUser user = itemData.LJIIJ.LIZ.getUser();
        if (user != null && (room = C309360Bxj.LJIIJ().getRoom()) != null && (value = room.getValue()) != null) {
            boolean zAreEqual = Intrinsics.areEqual(user.getIdString(), value.getOwnerUserIdString());
            if (Intrinsics.areEqual(user.getIdString(), ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
                str = "oneself";
            } else if (zAreEqual) {
                str = "anchor";
            } else {
                str = "audience";
            }
            TalkRoomLogUtils.LIZLLL(ILinkPlayerInfoBridgeKt.getLinkMicPosTagType(itemData.LJIIJ.LIZ), user.getIdString(), str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0056, code lost:
    
        if (r1 != null) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    @Override // X.InterfaceC665890PxQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.PointF LIZ(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "userId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0PxR r0 = r5.f5922m
            r2 = 0
            if (r0 == 0) goto L70
            X.0Pv1 r0 = r0.getMultiAdapterWrapper()
            if (r0 == 0) goto L70
            int r4 = r0.LIZ(r6, r2)
            if (r4 < 0) goto L70
            r0 = 2
            int[] r3 = new int[r0]
            android.view.ViewGroup r0 = r5.z
            if (r0 == 0) goto L20
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r0, r3)
        L20:
            X.0Pmk r0 = r5.r
            if (r0 == 0) goto L3c
            androidx.recyclerview.widget.RecyclerView r0 = r0.LIZ
            if (r0 == 0) goto L5b
            androidx.recyclerview.widget.RecyclerView$ViewHolder r1 = r0.findViewHolderForAdapterPosition(r4)
        L2c:
            boolean r0 = r1 instanceof X.InterfaceC659280Pml
            if (r0 == 0) goto L3c
            X.0Pml r1 = (X.InterfaceC659280Pml) r1
            X.0Pu6 r0 = r1.LJJJJJL()
            android.graphics.PointF r1 = r0.LJII()
            if (r1 != 0) goto L5d
        L3c:
            X.0Pmk r0 = r5.r
            if (r0 == 0) goto L58
            androidx.recyclerview.widget.RecyclerView r0 = r0.LIZ
            if (r0 == 0) goto L59
            androidx.recyclerview.widget.RecyclerView$ViewHolder r1 = r0.findViewHolderForAdapterPosition(r4)
        L48:
            boolean r0 = r1 instanceof X.InterfaceC659280Pml
            if (r0 == 0) goto L58
            X.0Pml r1 = (X.InterfaceC659280Pml) r1
            X.0Pu6 r0 = r1.LJJJJJL()
            android.graphics.PointF r1 = r0.LJIJI()
            if (r1 != 0) goto L5d
        L58:
            return r2
        L59:
            r1 = r2
            goto L48
        L5b:
            r1 = r2
            goto L2c
        L5d:
            android.graphics.PointF r2 = new android.graphics.PointF
            r2.<init>()
            float r0 = r1.x
            r2.x = r0
            float r1 = r1.y
            r0 = 1
            r0 = r3[r0]
            float r0 = (float) r0
            float r1 = r1 - r0
            r2.y = r1
            return r2
        L70:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager.LIZ(java.lang.String):android.graphics.PointF");
    }

    @Override // X.C0CAV
    public final int c(String uid) {
        InterfaceC668390Q3m interfaceC668390Q3mI9;
        C664400Pv1 multiAdapterWrapper;
        int iLIZ;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        C664550PvG c664550PvG;
        String idString;
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        Intrinsics.checkNotNullParameter(uid, "uid");
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
            interfaceC668390Q3mI9 = interfaceC314510CEkDynamicService.i9();
        } else {
            interfaceC668390Q3mI9 = null;
        }
        int i = -1;
        if (LJJII(interfaceC668390Q3mI9)) {
            WindowListHelper windowListHelper = this.q;
            if (windowListHelper != null && (behaviorSubject = windowListHelper.LJ) != null && (value = behaviorSubject.getValue()) != null) {
                int size = value.size();
                for (int i2 = 0; i2 < size; i2++) {
                    AbstractC664820Pvh abstractC664820Pvh = value.get(i2);
                    if ((abstractC664820Pvh instanceof C664550PvG) && (c664550PvG = (C664550PvG) abstractC664820Pvh) != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(uid)) {
                        IBaseUser user = c664550PvG.LJIIJ.LIZ.getUser();
                        if (user != null) {
                            idString = user.getIdString();
                        } else {
                            idString = null;
                        }
                        if (Intrinsics.areEqual(idString, uid)) {
                            i = i2;
                        }
                    }
                }
            }
            return i;
        }
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR == null || (multiAdapterWrapper = abstractC665900PxR.getMultiAdapterWrapper()) == null || (iLIZ = multiAdapterWrapper.LIZ(uid, "")) < 0) {
            return -1;
        }
        return iLIZ;
    }

    @Override // X.C0CAV
    @Deprecated(message = "replace by LinkUserDataMergeCenter")
    public final void onFirstRemoteVideoFrame(String str) {
        if (((Boolean) C0Q6W.p.getValue(null, C0Q6W.LIZ[247])).booleanValue()) {
            HashMap<String, Boolean> mapQ8 = this.g.q8();
            Intrinsics.checkNotNullExpressionValue(mapQ8, "getVideoState(...)");
            mapQ8.put(str, Boolean.FALSE);
        } else {
            if (this.g.q8().containsKey(str)) {
                return;
            }
            HashMap<String, Boolean> mapQ82 = this.g.q8();
            Intrinsics.checkNotNullExpressionValue(mapQ82, "getVideoState(...)");
            mapQ82.put(str, Boolean.FALSE);
        }
    }

    @Override // X.C0CAV
    public final void I(ILinkMicSelfDisciplineLikeContent content) {
        int iLJIJI;
        Object objFindViewHolderForAdapterPosition;
        Integer numValueOf;
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        Intrinsics.checkNotNullParameter(content, "content");
        WindowListHelper windowListHelper = this.q;
        if (windowListHelper != null) {
            iLJIJI = windowListHelper.LJIJI(content.getToUserIdStr());
        } else {
            iLJIJI = -1;
        }
        C659270Pmk c659270Pmk = this.r;
        if (c659270Pmk != null) {
            RecyclerView recyclerView = c659270Pmk.LIZ;
            if (recyclerView != null) {
                objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iLJIJI);
            } else {
                objFindViewHolderForAdapterPosition = null;
            }
            if (objFindViewHolderForAdapterPosition instanceof InterfaceC659280Pml) {
                C663830Pu6 c663830Pu6LJJJJJL = ((InterfaceC659280Pml) objFindViewHolderForAdapterPosition).LJJJJJL();
                c663830Pu6LJJJJJL.getClass();
                final C663430PtS c663430PtSLJIIZILJ = c663830Pu6LJJJJJL.LJIIZILJ();
                if (c663430PtSLJIIZILJ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onReceiveLikeMessage holder= ");
                    sb.append(c663430PtSLJIIZILJ.hashCode());
                    sb.append(" up=");
                    C664550PvG c664550PvG = c663430PtSLJIIZILJ.e;
                    if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null) {
                        numValueOf = Integer.valueOf(iLinkPlayerInfoBridge.getUserPosition());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    ALogger.d("MultiLinkMicSelfDisciplineLayer", StringBuilderCache.release(sb));
                    if (!c663430PtSLJIIZILJ.LJIIL()) {
                        UtilityKotlinExtentionsKt.LJIL(c663430PtSLJIIZILJ.LJIIIIZZ());
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri((String) C0Q6W.c.getValue(null, C0Q6W.LIZ[234]));
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0Pxy
                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                                super.onFinalImageSet(str, obj, animatable);
                                if (animatable instanceof AnimatedDrawable2) {
                                    AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                                    final int frameCount = animatedDrawable2.getFrameCount();
                                    final C663430PtS c663430PtS = c663430PtSLJIIZILJ;
                                    animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0Py1
                                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                        public final void onAnimationFrame(AnimatedDrawable2 drawable, int i) {
                                            Intrinsics.checkNotNullParameter(drawable, "drawable");
                                            super.onAnimationFrame(drawable, i);
                                            if (i == frameCount - 1) {
                                                UtilityKotlinExtentionsKt.LJIJI(c663430PtS.LJIIIIZZ());
                                            }
                                        }
                                    });
                                }
                            }
                        });
                        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                        Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                        c663430PtSLJIIZILJ.LJIIIIZZ().setController(abstractDraweeControllerBuild);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC666120Pxn
    public void LJJLIL(C664550PvG itemData) {
        IRoom value;
        InterfaceC1591810rPs interfaceC1591810rPsLJIILJJIL;
        InterfaceC1162204Zt<Integer> cleanMode;
        int iIntValue;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        if (!LJJIII() && C0Q6W.LJJLIIIJLLLLLLLZ() && (interfaceC1591810rPsLJIILJJIL = C309360Bxj.LJIILJJIL(0L, this.f)) != null && (cleanMode = interfaceC1591810rPsLJIILJJIL.getCleanMode()) != null && ((iIntValue = cleanMode.getValue().intValue()) == 2 || iIntValue == 3)) {
            ALogger.w("BaseMultiLinkWindowManager", "rejected guest rank click for new clean mode");
            return;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = itemData.LJIIJ.LIZ;
            if (value.getOwner() != null && iLinkPlayerInfoBridge != null && iLinkPlayerInfoBridge.getUser() != null) {
                IBaseUser user = iLinkPlayerInfoBridge.getUser();
                Intrinsics.checkNotNull(user);
                TalkRoomLogUtils.LIZJ(user.getIdString());
                C307130Bu8.e.getClass();
                if (C307120Bu7.LJII()) {
                    InterfaceC311130C1k interfaceC311130C1kLIZLLL = C307120Bu7.LIZLLL();
                    if (interfaceC311130C1kLIZLLL != null) {
                        IBaseUser user2 = iLinkPlayerInfoBridge.getUser();
                        Intrinsics.checkNotNull(user2);
                        String idString = user2.getIdString();
                        IBaseUser user3 = iLinkPlayerInfoBridge.getUser();
                        Intrinsics.checkNotNull(user3);
                        String nickName = user3.getNickName();
                        Intrinsics.checkNotNullExpressionValue(nickName, "<get-nickName>(...)");
                        interfaceC311130C1kLIZLLL.g7(idString, nickName);
                        return;
                    }
                    return;
                }
                C308300Bw1.LIZ.LIZIZ(this.a, iLinkPlayerInfoBridge, value, false);
            }
        }
    }

    @Override // X.InterfaceC666120Pxn
    public final void LJJZ(C662760PsN itemData) {
        IRoom value;
        IRoom value2;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFastInviteButtonClick: user = ");
        sb.append(itemData.LIZ);
        sb.append(", isInRoom = ");
        sb.append(itemData.LIZIZ);
        sb.append(", room = ");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        StringBuilderCache.release(sb);
        IBaseUser iBaseUser = itemData.LIZ;
        if (iBaseUser == null) {
            return;
        }
        if (itemData.LIZIZ) {
            this.f.lambda$put$1("cmd_video_talk_invite", iBaseUser);
            return;
        }
        InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJ().getRoom();
        if (room2 == null || (value2 = room2.getValue()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(iBaseUser.getIdString());
        ((InterfaceC1419010mvA) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).inviteFriends(value2.getId(), new JSONArray((Collection) arrayList).toString(), 1, 0L).as(C1634230sWI.LJFF(this.h))).LIZJ(new AConsumerS102S0100000_15((Function1) new ALambdaS228S0300000_5(this, iBaseUser, value2, 1), 95), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(62), 95));
    }

    public final void LJIILL(C668030Q2c updateStatus) {
        String asString;
        String asString2;
        boolean asBoolean;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        AbstractC664820Pvh abstractC664820Pvh;
        boolean zIsSubscriber;
        C663620Ptl c663620Ptl;
        C664550PvG c664550PvG;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        IBaseUser user;
        String idString;
        C664550PvG c664550PvG2;
        C663570Ptg c663570Ptg;
        C662940Psf c662940Psf;
        C663070Pss c663070Pss;
        C663070Pss c663070Pss2;
        C664550PvG c664550PvG3;
        String str = "";
        Intrinsics.checkNotNullParameter(updateStatus, "updateStatus");
        JsonObject jsonObject = updateStatus.LIZLLL;
        if (jsonObject == null) {
            return;
        }
        try {
            int asInt = jsonObject.get("seat_index").getAsInt();
            int asInt2 = jsonObject.get("click_type").getAsInt();
            JsonElement jsonElement = jsonObject.get("thx_to_userId");
            if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                asString = "";
            }
            JsonElement jsonElement2 = jsonObject.get("friend");
            if (jsonElement2 == null || (asString2 = jsonElement2.getAsString()) == null) {
                asString2 = "";
            }
            User user2 = (User) JsonUtil.parseObject(asString2, User.class);
            JsonElement jsonElement3 = jsonObject.get("in_room");
            if (jsonElement3 != null) {
                asBoolean = jsonElement3.getAsBoolean();
            } else {
                asBoolean = false;
            }
            C666140Pxp c666140Pxp = new C666140Pxp(asInt, asInt2, asString, user2, asBoolean);
            int i = c666140Pxp.LIZ;
            WindowListHelper windowListHelper = this.q;
            if (windowListHelper != null && (behaviorSubject = windowListHelper.LJ) != null && (value = behaviorSubject.getValue()) != null && (abstractC664820Pvh = value.get(i)) != null) {
                int i2 = c666140Pxp.LIZIZ;
                if (i2 == SeatClickType.GuestItem.getType()) {
                    if ((abstractC664820Pvh instanceof C664550PvG) && (c664550PvG3 = (C664550PvG) abstractC664820Pvh) != null) {
                        LJJLIIJ(c664550PvG3);
                        return;
                    }
                    return;
                }
                if (i2 == SeatClickType.EmptyItem.getType()) {
                    if ((abstractC664820Pvh instanceof C663070Pss) && (c663070Pss2 = (C663070Pss) abstractC664820Pvh) != null) {
                        LJJIIZI(c663070Pss2);
                    }
                    if ((abstractC664820Pvh instanceof C662940Psf) && (c662940Psf = (C662940Psf) abstractC664820Pvh) != null && (c663070Pss = c662940Psf.LJIILL) != null) {
                        LJJIIZI(c663070Pss);
                    }
                    if ((abstractC664820Pvh instanceof C663570Ptg) && (c663570Ptg = (C663570Ptg) abstractC664820Pvh) != null) {
                        LJJIIJZLJL(c663570Ptg);
                        return;
                    }
                    return;
                }
                if (i2 == SeatClickType.Fanticket.getType()) {
                    if ((abstractC664820Pvh instanceof C664550PvG) && (c664550PvG2 = (C664550PvG) abstractC664820Pvh) != null) {
                        LJJLIL(c664550PvG2);
                        return;
                    }
                    return;
                }
                if (i2 == SeatClickType.SelfDisciplineRecord.getType()) {
                    if ((abstractC664820Pvh instanceof C664550PvG) && (c664550PvG = (C664550PvG) abstractC664820Pvh) != null && (iLinkPlayerInfoBridge = c664550PvG.LJIIJ.LIZ) != null && (user = iLinkPlayerInfoBridge.getUser()) != null && (idString = user.getIdString()) != null) {
                        C0C71.LIZ(this.a, idString);
                        return;
                    }
                    return;
                }
                if (i2 == SeatClickType.SpecialItem.getType()) {
                    if ((abstractC664820Pvh instanceof C663620Ptl) && (c663620Ptl = (C663620Ptl) abstractC664820Pvh) != null) {
                        LJJLI(c663620Ptl);
                        return;
                    }
                    return;
                }
                if (i2 == SeatClickType.FantiketThank.getType()) {
                    String str2 = c666140Pxp.LIZJ;
                    InterfaceC311380C2j.LJJJJJL.getClass();
                    InterfaceC311380C2j interfaceC311380C2jLIZ = C0C2Z.LIZ();
                    if (interfaceC311380C2jLIZ != null) {
                        interfaceC311380C2jLIZ.g5(new QuickInteractTask(null, null, 0L, str2, null, null, 0, null, false, null, null, null, null, 8183), "quick_thank", AFLambdaS369S0000000_15.get$arr$(79));
                        return;
                    }
                    return;
                }
                if (i2 == SeatClickType.FastInviteFriend.getType()) {
                    User user3 = c666140Pxp.LIZLLL;
                    LJJZ(new C662760PsN(user3, c666140Pxp.LJ));
                    if (user3 != null) {
                        String idString2 = user3.getIdString();
                        if (idString2 != null) {
                            str = idString2;
                        }
                        zIsSubscriber = user3.isSubscriber();
                    } else {
                        zIsSubscriber = false;
                    }
                    C294310BYs.LIZLLL(false, str, true, "seat", zIsSubscriber, null, null);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.ut.dyn4", "patsea2clexob", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parseToSeatClickExtraObject: ");
            sb.append(jsonObject);
            ALogger.e("MultiLinkDynamicWidget", StringBuilderCache.release(sb), e);
        }
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.0Py9] */
    @Override // X.C0CAV
    public final void h(Boolean bool) {
        Client client;
        IBaseUser currentUser;
        String value;
        String idString;
        String idString2;
        String idString3;
        String idString4;
        String idString5;
        InterfaceC1162204Zt<String> interfaceC1162204ZtHl1;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        C0CBI c0cbiLJIIL = LJIIL(this.w);
        if (c0cbiLJIIL != null) {
            client = c0cbiLJIIL.getClient();
        } else {
            client = null;
        }
        List<C0CI6> value2 = this.e.LJI.getValue();
        boolean z = this.w;
        List<ILinkPlayerInfoBridge> listLIZIZ = C314710CFe.LIZIZ(value2);
        int iLJLLILLLL = LJLLILLLL();
        ?? r8 = new Object() { // from class: X.0Py9
            public final int LIZ(String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                return this.LIZ.c(uid);
            }
        };
        if (C0PP1.LJ(iLJLLILLLL)) {
            ArrayList arrayList = (ArrayList) listLIZIZ;
            if (arrayList.isEmpty()) {
                C314710CFe.LIZ("BaseMultiLinkWindowManager", "updateSpatialAudioPosition onlineList is null or empty");
                return;
            }
            if (client == null) {
                C314710CFe.LIZ("BaseMultiLinkWindowManager", "updateSpatialAudioPosition client is null");
                return;
            }
            int size = arrayList.size();
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                currentUser = iMiddlewareUserCenterUser.getCurrentUser();
            } else {
                currentUser = null;
            }
            String ktvRoomCurrentSingerIdStr = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getKtvRoomCurrentSingerIdStr();
            InteractiveSongContext.x.getClass();
            InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ == null || (interfaceC1162204ZtHl1 = interactiveSongContextLIZIZ.hl1()) == null || (value = interfaceC1162204ZtHl1.getValue()) == null) {
                value = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateSpatialAudioPosition singerId ");
            sb.append(ktvRoomCurrentSingerIdStr);
            sb.append("  orderSingerId ");
            sb.append(value);
            C314710CFe.LIZ("BaseMultiLinkWindowManager", StringBuilderCache.release(sb));
            if (!z && !Intrinsics.areEqual(bool, Boolean.TRUE)) {
                z = false;
            } else {
                C314360CDv c314360CDv = SpatialAudioStrategyManager.LIZIZ;
                SpatialPosition spatialPositionLIZ = c314360CDv.LIZ().LIZ(iLJLLILLLL);
                Intrinsics.checkNotNullParameter(spatialPositionLIZ, "<this>");
                C641840Ozj c641840Ozj = new C641840Ozj(new C641810Ozg(spatialPositionLIZ.getX(), spatialPositionLIZ.getY(), spatialPositionLIZ.getZ()), c314360CDv.LIZ().LIZIZ(iLJLLILLLL));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateSelfPosition ");
                sb2.append(c641840Ozj);
                sb2.append(' ');
                C314710CFe.LIZ("BaseMultiLinkWindowManager", StringBuilderCache.release(sb2));
                client.LLJJIJIIJIL(c641840Ozj);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) it.next();
                IBaseUser user = iLinkPlayerInfoBridge.getUser();
                if (user != null && user.getIdString() != null) {
                    IBaseUser user2 = iLinkPlayerInfoBridge.getUser();
                    if (user2 != null) {
                        idString = user2.getIdString();
                    } else {
                        idString = null;
                    }
                    if (currentUser != null) {
                        idString2 = currentUser.getIdString();
                    } else {
                        idString2 = null;
                    }
                    if (!Intrinsics.areEqual(idString, idString2)) {
                        IBaseUser user3 = iLinkPlayerInfoBridge.getUser();
                        if (user3 != null) {
                            idString3 = user3.getIdString();
                        } else {
                            idString3 = null;
                        }
                        ktvRoomCurrentSingerIdStr.toString();
                        if (!Intrinsics.areEqual(idString3, ktvRoomCurrentSingerIdStr)) {
                            IBaseUser user4 = iLinkPlayerInfoBridge.getUser();
                            if (user4 != null) {
                                idString4 = user4.getIdString();
                            } else {
                                idString4 = null;
                            }
                            if (!Intrinsics.areEqual(idString4, value)) {
                                IBaseUser user5 = iLinkPlayerInfoBridge.getUser();
                                if (user5 == null || (idString5 = user5.getIdString()) == null) {
                                    idString5 = "";
                                }
                                int iLIZ = r8.LIZ(idString5);
                                C314360CDv c314360CDv2 = SpatialAudioStrategyManager.LIZIZ;
                                SpatialPosition spatialPositionLIZJ = c314360CDv2.LIZ().LIZJ(null, iLJLLILLLL, iLIZ, size);
                                Intrinsics.checkNotNullParameter(spatialPositionLIZJ, "<this>");
                                C641840Ozj c641840Ozj2 = new C641840Ozj(new C641810Ozg(spatialPositionLIZJ.getX(), spatialPositionLIZJ.getY(), spatialPositionLIZJ.getZ()), c314360CDv2.LIZ().LIZIZ(iLJLLILLLL));
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(" updateRemotePosition ");
                                sb3.append(iLinkPlayerInfoBridge.getInteractId());
                                sb3.append("  postion : ");
                                sb3.append(c641840Ozj2);
                                C314710CFe.LIZ("BaseMultiLinkWindowManager", StringBuilderCache.release(sb3));
                                String interactId = iLinkPlayerInfoBridge.getInteractId();
                                if (interactId == null) {
                                    interactId = null;
                                }
                                client.LLJLLIL(interactId, c641840Ozj2);
                            }
                        }
                        String interactId2 = iLinkPlayerInfoBridge.getInteractId();
                        if (interactId2 == null) {
                            interactId2 = null;
                        }
                        client.removeRemotePosition(interactId2);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(" removeRemotePosition ");
                        sb4.append(ktvRoomCurrentSingerIdStr);
                        sb4.append(" cause he is singing ");
                        C314710CFe.LIZ("BaseMultiLinkWindowManager", StringBuilderCache.release(sb4));
                    }
                }
            }
            if (!z) {
                return;
            }
            client.LIZLLL();
        }
    }

    public final void LJIIZILJ(int i, int i2) {
        this.l = LJ(i, i2);
    }

    public void LJJJJL(int i, int i2) {
        TalkRoomLogUtils.LLIIZ(i + 1, i2 + 1, null, null);
    }

    @Override // X.C0CAV
    public final int LJJJJLI(List<C641740OzZ> list, Map<String, Integer> map) {
        if (list != null && map != null) {
            return LJJIJIIJIL(list, map, null);
        }
        return 0;
    }

    public final Pair<Integer, Integer> LJIILIIL(int i, int i2) {
        return C311790C3y.LIZIZ(this.c.LJIILIIL(), this.c.LJIJJ(), i, i2);
    }

    public void LJJJJZ(final int i, final int i2) {
        if (C0Q4F.LIZIZ()) {
            LJIIZILJ(i, i2);
            return;
        }
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR == null) {
            return;
        }
        TimonTransmit.android_view_View_post(abstractC665900PxR, new Runnable() { // from class: X.0Py8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIZILJ(i, i2);
            }
        });
    }

    @Override // X.C0CAV
    @Deprecated(message = "replace by LinkUserDataMergeCenter")
    public final void LJLLJ(String str, boolean z) {
        HashMap<String, Boolean> mapQ8 = this.g.q8();
        Intrinsics.checkNotNullExpressionValue(mapQ8, "getVideoState(...)");
        mapQ8.put(str, Boolean.valueOf(z));
    }

    public C666690Pyi LJ(int i, int i2) {
        float fLJIIZILJ = this.c.LJIIZILJ(i2);
        float fLJIJ = this.c.LJIJ(i, i2);
        boolean z = C666540PyT.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createImageViewStrategy, containerWidth = ");
        sb.append(i);
        sb.append(", containerHeight = ");
        sb.append(i2);
        sb.append(", sx = ");
        sb.append(0.0f);
        sb.append(", sy = ");
        sb.append(fLJIIZILJ);
        sb.append(", windowWidth = ");
        sb.append(i);
        sb.append(", windowHeight = ");
        sb.append(fLJIJ);
        C666540PyT.LIZ("ScreenAdjust", StringBuilderCache.release(sb), false);
        return C666700Pyj.LIZ(i, i2, this.c);
    }

    public void LJJI(final int i, final int i2) {
        LinkMicRecyclerView recyclerView;
        if (C0Q4F.LIZIZ()) {
            LJJIFFI();
            LJIIZILJ(i, i2);
            return;
        }
        Integer numLJI = C309430Bxq.LJI();
        IRoom value = null;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        }
        if (C668340Q3h.LJIIIIZZ(numLJI, 0, value)) {
            LJJIFFI();
            LJIIZILJ(i, i2);
            return;
        }
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR == null || (recyclerView = abstractC665900PxR.getRecyclerView()) == null) {
            return;
        }
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0Py7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJIFFI();
                this.a.LJIIZILJ(i, i2);
            }
        });
    }

    @Override // X.C0CAV
    public final void k(int i, LinkApplyType linkApplyType) {
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        AbstractC664820Pvh abstractC664820Pvh;
        C663570Ptg c663570Ptg;
        C662940Psf c662940Psf;
        C663070Pss c663070Pss;
        C663070Pss c663070Pss2;
        Intrinsics.checkNotNullParameter(linkApplyType, "linkApplyType");
        WindowListHelper windowListHelper = this.q;
        if (windowListHelper != null && (behaviorSubject = windowListHelper.LJ) != null && (value = behaviorSubject.getValue()) != null && (abstractC664820Pvh = value.get(i)) != null) {
            if ((abstractC664820Pvh instanceof C663070Pss) && (c663070Pss2 = (C663070Pss) abstractC664820Pvh) != null) {
                LJJIIZI(c663070Pss2);
            }
            if ((abstractC664820Pvh instanceof C662940Psf) && (c662940Psf = (C662940Psf) abstractC664820Pvh) != null && (c663070Pss = c662940Psf.LJIILL) != null) {
                LJJIIZI(c663070Pss);
            }
            if ((abstractC664820Pvh instanceof C663570Ptg) && (c663570Ptg = (C663570Ptg) abstractC664820Pvh) != null) {
                LJJIIJZLJL(c663570Ptg);
            }
        }
    }

    @Override // X.C0CAV
    public final void G(int i, int i2) throws JSONException {
        int i3;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        Pair<Integer, Integer> containerLayoutSize = this.C;
        talkRoomBusinessFullLinkMonitor.getClass();
        Intrinsics.checkNotNullParameter(containerLayoutSize, "containerLayoutSize");
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(" x ");
        sb.append(i2);
        jSONObject.put("live_player_layout_size", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(containerLayoutSize.getFirst().intValue());
        sb2.append(" x ");
        sb2.append(containerLayoutSize.getSecond().intValue());
        jSONObject.put("container_layout_size", StringBuilderCache.release(sb2));
        if (containerLayoutSize.getFirst().intValue() == i && containerLayoutSize.getSecond().intValue() == i2) {
            i3 = 0;
        } else {
            i3 = -1;
        }
        C0CKT.LJIJJ(LinkMonitorData.LivePlayerLayoutSizeChanged, jSONObject, i3, null, true, 8);
        if (!C0Q6W.LLIIIJ()) {
            return;
        }
        if (this.C.getFirst().intValue() == i && this.C.getSecond().intValue() == i2) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("BaseMultiLinkWindowManager call onLivePlayerLayoutSizeChanged, containerLayoutSize[");
        sb3.append(this.C.getFirst().intValue());
        sb3.append(", ");
        sb3.append(this.C.getSecond().intValue());
        sb3.append("], livePlayerLayoutSize[");
        sb3.append(i);
        sb3.append(", ");
        sb3.append(i2);
        sb3.append(']');
        ALogger.e("ttlive_link", StringBuilderCache.release(sb3));
        LJJJZ();
    }

    public void LJIJJ(boolean z, boolean z2) {
        C664400Pv1 multiAdapterWrapper;
        boolean z3;
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.i4e);
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.i4f);
        if (viewGroup2 == null) {
            return;
        }
        Context context = this.a;
        DataCenter dataCenter = this.f;
        Intrinsics.checkNotNull(viewGroup);
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null) {
            multiAdapterWrapper = abstractC665900PxR.getMultiAdapterWrapper();
        } else {
            multiAdapterWrapper = null;
        }
        C659270Pmk c659270Pmk = this.r;
        Intrinsics.checkNotNull(c659270Pmk);
        final C666150Pxq c666150Pxq = new C666150Pxq(context, dataCenter, viewGroup, viewGroup2, multiAdapterWrapper, c659270Pmk, this.g, this);
        this.s = c666150Pxq;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c666150Pxq.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c666150Pxq.LIZIZ);
        C307980BvV c307980BvV = C311230C1u.LIZ;
        if (c307980BvV != null) {
            c307980BvV.LJLLLL(C666450PyK.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0Pv2
                @Override // X.InterfaceC308020BvZ
                public final void LIZ(AbstractC307990BvW store, Object obj) {
                    RecyclerView.Adapter adapter;
                    Intrinsics.checkNotNullParameter(store, "store");
                    RecyclerView recyclerView = c666150Pxq.LIZJ.LIZ;
                    if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                        int itemCount = adapter.getItemCount();
                        for (int i = 0; i < itemCount; i++) {
                            Object objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                            if (objFindViewHolderForAdapterPosition instanceof InterfaceC659280Pml) {
                                C663830Pu6 c663830Pu6LJJJJJL = ((InterfaceC659280Pml) objFindViewHolderForAdapterPosition).LJJJJJL();
                                C666550PyU c666550PyULJIIIIZZ = c663830Pu6LJJJJJL.LJIIIIZZ();
                                if (c666550PyULJIIIIZZ != null) {
                                    c666550PyULJIIIIZZ.LJJIIZ();
                                }
                                C664490PvA c664490PvALJIJ = c663830Pu6LJJJJJL.LJIJ();
                                if (c664490PvALJIJ != null) {
                                    c664490PvALJIJ.LJJII();
                                }
                            }
                        }
                    }
                }
            });
        }
        C307980BvV c307980BvV2 = C311230C1u.LIZ;
        if (c307980BvV2 != null) {
            c307980BvV2.LJLLLL(C666410PyG.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0Pxa
                @Override // X.InterfaceC308020BvZ
                public final void LIZ(AbstractC307990BvW store, Object obj) {
                    C8176031f c8176031f;
                    int iN0;
                    InterfaceC314510CEk interfaceC314510CEkDynamicService;
                    Intrinsics.checkNotNullParameter(store, "store");
                    if ((obj instanceof C8176031f) && (c8176031f = (C8176031f) obj) != null) {
                        C666150Pxq c666150Pxq2 = c666150Pxq;
                        if (c8176031f.LIZ == 0.0f && C309430Bxq.LJ() == 16) {
                            return;
                        }
                        BaseMultiLinkWindowManager baseMultiLinkWindowManager = c666150Pxq2.LJ;
                        baseMultiLinkWindowManager.getClass();
                        ALogger.i("BaseMultiLinkWindowManager", "dynamicUpdateLinkWindowLayoutConfig");
                        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                        if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
                            iN0 = interfaceC314510CEkDynamicService.N0();
                        } else {
                            iN0 = 0;
                        }
                        baseMultiLinkWindowManager.LJJJLL(baseMultiLinkWindowManager.c, false, "", iN0);
                    }
                }
            });
        }
        C307980BvV c307980BvV3 = C311230C1u.LIZ;
        if (c307980BvV3 != null) {
            c307980BvV3.LJLLLL(C666420PyH.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0CH1
                /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
                @Override // X.InterfaceC308020BvZ
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(X.AbstractC307990BvW r5, java.lang.Object r6) {
                    /*
                        r4 = this;
                        java.lang.String r0 = "store"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                        X.0Pxq r3 = r1
                        r3.getClass()
                        X.0rPs r0 = X.C309360Bxj.LJIIJ()
                        X.04Zt r0 = r0.getRoom()
                        if (r0 == 0) goto L4b
                        java.lang.Object r0 = r0.getValue()
                        com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
                        if (r0 == 0) goto L4b
                        boolean r1 = r0.isLiveTypeAudio()
                        r0 = 1
                        if (r1 != r0) goto L4b
                        X.0C62 r0 = X.C309360Bxj.LJFF()
                        X.06ep r0 = r0.LJJ()
                        if (r0 == 0) goto L66
                        java.lang.Object r0 = r0.getValue()
                        X.0C5u r0 = (X.InterfaceC312270C5u) r0
                        if (r0 == 0) goto L66
                        X.0C5w r0 = r0.LJJIII()
                        if (r0 == 0) goto L66
                        com.bytedance.android.livesdkapi.depend.message.ClientUIInfo r2 = r0.LIZ()
                    L3f:
                        com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager r1 = r3.LJ
                        com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig r0 = r1.c
                        int r0 = r0.LJIJJ()
                        r1.LJJJJIZL(r0, r2)
                        return
                    L4b:
                        X.0C62 r0 = X.C309360Bxj.LJFF()
                        X.06ep r0 = r0.LLIIZ()
                        if (r0 == 0) goto L66
                        java.lang.Object r0 = r0.getValue()
                        X.0CCE r0 = (X.C0CCE) r0
                        if (r0 == 0) goto L66
                        X.0C5M r0 = r0.LJJIII()
                        if (r0 == 0) goto L66
                        com.bytedance.android.livesdkapi.depend.message.ClientUIInfo r2 = r0.LJ
                        goto L3f
                    L66:
                        r2 = 0
                        goto L3f
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0CH1.LIZ(X.0BvW, java.lang.Object):void");
                }
            });
        }
        C307980BvV c307980BvV4 = C311230C1u.LIZ;
        if (c307980BvV4 != null) {
            c307980BvV4.LJLLLL(C0CDV.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0CH0
                @Override // X.InterfaceC308020BvZ
                public final void LIZ(AbstractC307990BvW store, Object obj) {
                    C0CDR c0cdr;
                    int iIntValue;
                    Integer num;
                    Intrinsics.checkNotNullParameter(store, "store");
                    ClientUIInfo clientUIInfo = null;
                    if (obj instanceof C0CDR) {
                        c0cdr = (C0CDR) obj;
                    } else {
                        c0cdr = null;
                    }
                    C666150Pxq c666150Pxq2 = c666150Pxq;
                    if (c0cdr != null && (num = c0cdr.LIZ) != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                        if (c0cdr != null) {
                        }
                        c666150Pxq2.LJ.LJJJJIZL(iIntValue, clientUIInfo);
                    }
                    clientUIInfo = c0cdr.LIZIZ;
                    c666150Pxq2.LJ.LJJJJIZL(iIntValue, clientUIInfo);
                }
            });
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attach isFromFastMode=");
        sb.append(z);
        sb.append(" context:");
        TeamFightContext.j.getClass();
        sb.append(C306630BtK.LIZJ());
        ALogger.i("PlayModeViewManager", StringBuilderCache.release(sb));
        if (z2) {
            if (!z || C306630BtK.LIZJ() != null) {
                boolean z4 = c666150Pxq.LIZLLL instanceof InterfaceC309940Byf;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("callBack:");
                sb2.append(c666150Pxq.LIZLLL);
                sb2.append(", isVideoWidget:");
                C0CFM c0cfm = c666150Pxq.LIZLLL;
                if (!(c0cfm instanceof InterfaceC309940Byf) && !(c0cfm instanceof InterfaceC309910Byc)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                sb2.append(z3);
                ALogger.i("PlayModeViewManager", StringBuilderCache.release(sb2));
                c666150Pxq.LIZLLL.LJLLL(C308410BwC.LIZIZ, new C308470BwI(c666150Pxq.LIZ, c666150Pxq.LIZIZ, c666150Pxq.LIZJ));
            }
        }
    }

    @Override // X.C0CAV
    public final void z(int i, int i2) throws JSONException {
        int i3;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        Pair<Integer, Integer> currlivePlayerVideoSize = this.B;
        talkRoomBusinessFullLinkMonitor.getClass();
        Intrinsics.checkNotNullParameter(currlivePlayerVideoSize, "currlivePlayerVideoSize");
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(" x ");
        sb.append(i2);
        jSONObject.put("new_live_player_video_size", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(currlivePlayerVideoSize.getFirst().intValue());
        sb2.append(" x ");
        sb2.append(currlivePlayerVideoSize.getSecond().intValue());
        jSONObject.put("curr_live_player_video_size", StringBuilderCache.release(sb2));
        if (currlivePlayerVideoSize.getFirst().intValue() == i && currlivePlayerVideoSize.getSecond().intValue() == i2) {
            i3 = 0;
        } else {
            i3 = -1;
        }
        C0CKT.LJIJJ(LinkMonitorData.LivePlayerVideoSizeChanged, jSONObject, i3, null, true, 8);
        if (!C0Q6W.LLIIIL()) {
            return;
        }
        if (this.B.getFirst().intValue() == i && this.B.getSecond().intValue() == i2) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("BaseMultiLinkWindowManager call onLivePlayerVideoSizeChanged, oldLivePlayerVideoSize[");
        sb3.append(this.B.getFirst().intValue());
        sb3.append(", ");
        sb3.append(this.B.getSecond().intValue());
        sb3.append("], newLivePlayerVideoSize[");
        sb3.append(i);
        sb3.append(", ");
        sb3.append(i2);
        sb3.append(']');
        ALogger.e("ttlive_link", StringBuilderCache.release(sb3));
        this.B = new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
        LJJJZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJIZL(int r30, com.bytedance.android.livesdkapi.depend.message.ClientUIInfo r31) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager.LJJJJIZL(int, com.bytedance.android.livesdkapi.depend.message.ClientUIInfo):void");
    }

    @Override // X.C0CAV
    public /* bridge */ /* synthetic */ void K(InterfaceC665780PxF interfaceC665780PxF, Boolean bool, String str) {
        LJJJLIIL(interfaceC665780PxF, bool.booleanValue(), str);
    }

    public void LJJLIIIIJ(LinkWindowLayoutConfig config, int i, int i2) {
        Intrinsics.checkNotNullParameter(config, "config");
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null) {
            abstractC665900PxR.h2(config, i, i2);
        }
    }

    public static void LJJJI(BaseMultiLinkWindowManager baseMultiLinkWindowManager, int i, int i2) {
        if ((i2 & 1) != 0) {
            i = 12;
        }
        if (baseMultiLinkWindowManager.y != i) {
            DataCenter dataCenter = baseMultiLinkWindowManager.f;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_common_talk_room_match_screen", Integer.valueOf(i));
            }
            baseMultiLinkWindowManager.y = i;
        }
    }

    private final void LJJJJZI(LinkWindowLayoutConfig linkWindowLayoutConfig, int i, int i2) {
        Pair<Integer, Integer> pairLJIILIIL = LJIILIIL(i, i2);
        Triple triple = new Triple(pairLJIILIIL.getFirst(), pairLJIILIIL.getSecond(), "BaseMultiLinkWindowManager#initLayoutConfigResultIfNeed");
        C670840QCx c670840QCx = C668690Q4q.LIZ;
        linkWindowLayoutConfig.LJIILL = C668690Q4q.LIZ(linkWindowLayoutConfig, triple, this.B);
    }

    public void LJJJLIIL(InterfaceC665780PxF interfaceC665780PxF, boolean z, String str) {
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        int iN0;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        int i = 0;
        if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null && (iN0 = interfaceC314510CEkDynamicService.N0()) != 0) {
            i = iN0;
        }
        LJJJLL(interfaceC665780PxF, z, str, i);
    }

    public final void LIZLLL(int i, int i2, boolean z) {
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        AbstractC665900PxR abstractC665900PxR;
        this.C = new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
        Pair<Integer, Integer> pairLJIILIIL = LJIILIIL(i, i2);
        int iIntValue = pairLJIILIIL.getFirst().intValue();
        int iIntValue2 = pairLJIILIIL.getSecond().intValue();
        LJJJJZI(this.c, i, i2);
        LJJLIIIIJ(this.c, iIntValue, iIntValue2);
        DataCenter dataCenter = this.f;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_multi_link_dynamic_frame_info_change", new C664430Pv4("frame_info", null, null, null, null, null, 126));
        }
        if (z && (abstractC665900PxR = this.f5922m) != null) {
            abstractC665900PxR.requestLayout();
        }
        LJJJJZ(iIntValue, iIntValue2);
        LJJJ();
        WindowListHelper windowListHelper = this.q;
        if (windowListHelper != null && (behaviorSubject = windowListHelper.LJ) != null && (value = behaviorSubject.getValue()) != null) {
            LJJIZ(value);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0213  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIL(int r19, int r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 801
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager.LJJIJIL(int, int, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0445  */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v70 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Long, java.lang.Object, java.util.List<X.0Q36>] */
    /* JADX WARN: Type inference failed for: r10v4 */
    @Override // X.C0CAV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void v(kotlin.Pair r28, kotlin.Pair r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 1101
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager.v(kotlin.Pair, kotlin.Pair, boolean):void");
    }

    public final void LJJJLL(final InterfaceC665780PxF interfaceC665780PxF, final boolean z, final String str, int i) {
        String strLIZIZ;
        int size;
        C664400Pv1 multiAdapterWrapper;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("布局配置化WM-update, VideoTalkLayoutConfig: ");
        sb.append(LJIIJJI());
        sb.append(", LinkWindowLayoutConfig: ");
        if (interfaceC665780PxF != null) {
            strLIZIZ = interfaceC665780PxF.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        sb.append(strLIZIZ);
        sb.append(", offsetY: ");
        sb.append(i);
        ToastUtil.showDebugToast(StringBuilderCache.release(sb));
        if (interfaceC665780PxF != null && (interfaceC665780PxF instanceof LinkWindowLayoutConfig)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateLinkWindowLayoutConfig, config ui_layout=");
            LinkWindowLayoutConfig linkWindowLayoutConfig = (LinkWindowLayoutConfig) interfaceC665780PxF;
            sb2.append(linkWindowLayoutConfig.LJIJJ());
            ALogger.e("BaseMultiLinkWindowManager", StringBuilderCache.release(sb2));
            AbstractC665900PxR abstractC665900PxR = this.f5922m;
            if (abstractC665900PxR != null && (multiAdapterWrapper = abstractC665900PxR.getMultiAdapterWrapper()) != null) {
                multiAdapterWrapper.LIZ = new ArrayList();
            }
            this.c = linkWindowLayoutConfig;
            LJJJJZI(linkWindowLayoutConfig, LJIIIIZZ(), LJII());
            List<C666830Pyw> listLJIIIIZZ = linkWindowLayoutConfig.LJIIIIZZ();
            int size2 = 0;
            if (listLJIIIIZZ != null) {
                size = listLJIIIIZZ.size();
            } else {
                size = 0;
            }
            List<C668640Q4l> listLJIIJJI = linkWindowLayoutConfig.LJIIJJI();
            if (listLJIIJJI != null) {
                size2 = listLJIIJJI.size();
            }
            C666250Py0 c666250Py0 = new C666250Py0(size + size2);
            WindowListHelper windowListHelper = this.q;
            if (windowListHelper != null) {
                windowListHelper.LJJIFFI(c666250Py0, linkWindowLayoutConfig);
            }
            LJIILLIIL();
            TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: X.0Pxs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC665900PxR abstractC665900PxR2;
                    BaseMultiLinkWindowManager baseMultiLinkWindowManager = this.a;
                    int iLJIIIIZZ = baseMultiLinkWindowManager.LJIIIIZZ();
                    int iLJII = baseMultiLinkWindowManager.LJII();
                    baseMultiLinkWindowManager.LIZLLL(iLJIIIIZZ, iLJII, true);
                    baseMultiLinkWindowManager.LJJIJIL(iLJIIIIZZ, iLJII, true);
                    BaseMultiLinkWindowManager baseMultiLinkWindowManager2 = this.a;
                    AbstractC665900PxR abstractC665900PxR3 = baseMultiLinkWindowManager2.f5922m;
                    if (abstractC665900PxR3 != null) {
                        abstractC665900PxR3.d2((LinkWindowLayoutConfig) interfaceC665780PxF, baseMultiLinkWindowManager2.LJIIIIZZ(), this.a.LJII());
                    }
                    if (z && (abstractC665900PxR2 = this.a.f5922m) != null) {
                        abstractC665900PxR2.e2();
                    }
                }
            });
            LJJJZ();
            AbstractC665900PxR abstractC665900PxR2 = this.f5922m;
            if (abstractC665900PxR2 != null) {
                TimonTransmit.android_view_View_post(abstractC665900PxR2, new Runnable() { // from class: X.0CF2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BaseMultiLinkWindowManager baseMultiLinkWindowManager = this.a;
                        AbstractC665900PxR abstractC665900PxR3 = baseMultiLinkWindowManager.f5922m;
                        if (abstractC665900PxR3 != null) {
                            abstractC665900PxR3.d2((LinkWindowLayoutConfig) interfaceC665780PxF, baseMultiLinkWindowManager.LJIIIIZZ(), this.a.LJII());
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("updateLinkWindowLayoutConfig for stageLocation, from=");
                        sb3.append(str);
                        ALogger.e("BaseMultiLinkWindowManager", StringBuilderCache.release(sb3));
                        if (Intrinsics.areEqual(str, "stageLocationChange")) {
                            C306480Bt5.h.getClass();
                            InterfaceC306640BtL interfaceC306640BtLLJI = C306470Bt4.LJI();
                            if (interfaceC306640BtLLJI != null && interfaceC306640BtLLJI.N()) {
                                boolean z2 = C668340Q3h.LIZ;
                                if (!C668340Q3h.LIZ(Integer.valueOf(((LinkWindowLayoutConfig) interfaceC665780PxF).LJIJJ()), 2)) {
                                    DataCenter dataCenter = this.a.f;
                                    this.a.getClass();
                                    dataCenter.lambda$put$1("data_multi_lick_dynamic_event_change", new C664430Pv4("seat", null, null, null, null, null, 118));
                                }
                            }
                        }
                        if (!Intrinsics.areEqual(str, "stageLocationChange")) {
                            this.a.f.lambda$put$1("cmd_audio_chat_stage_position_update", Boolean.TRUE);
                        }
                    }
                });
            }
        }
    }

    public BaseMultiLinkWindowManager(Context context, ConstraintLayout containerView, LinkWindowLayoutConfig layoutConfig, C0CCV c0ccv, C0CHZ dataMergeCenter, DataCenter dataCenter, C0CFM callBack, LifecycleOwner lifecycleOwner, InterfaceC639450Ovs interfaceC639450Ovs, C0C8C c0c8c) {
        long widthFlex;
        long widthFlex2;
        ViewGroup viewGroup;
        View view;
        View view2;
        IStreamUrlExtra streamUrlExtraSafely;
        IStreamUrlExtra streamUrlExtraSafely2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(dataMergeCenter, "dataMergeCenter");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = context;
        this.b = containerView;
        this.c = layoutConfig;
        this.d = c0ccv;
        this.e = dataMergeCenter;
        this.f = dataCenter;
        this.g = callBack;
        this.h = lifecycleOwner;
        this.i = interfaceC639450Ovs;
        this.j = c0c8c;
        this.n = new CompositeDisposable();
        IRoom iRoomLIZLLL = C309430Bxq.LIZLLL();
        if (iRoomLIZLLL != null && (streamUrlExtraSafely2 = iRoomLIZLLL.getStreamUrlExtraSafely()) != null) {
            widthFlex = streamUrlExtraSafely2.getWidthFlex();
        } else {
            widthFlex = 360;
        }
        IRoom iRoomLIZLLL2 = C309430Bxq.LIZLLL();
        if (iRoomLIZLLL2 != null && (streamUrlExtraSafely = iRoomLIZLLL2.getStreamUrlExtraSafely()) != null) {
            widthFlex2 = streamUrlExtraSafely.getWidthFlex();
        } else {
            widthFlex2 = 640;
        }
        int iLJJIFFI = C1621630sBy.LJJIFFI();
        int iLJJ = C1621630sBy.LJJ();
        if ((FoldScreenUtils.LJ() || PadConfigUtils.LIZJ()) && C1503405np.LIZIZ && C1503405np.LIZJ && !C1503405np.LIZJ()) {
            iLJJ = C1621630sBy.LJJ() - C1621630sBy.LJJII();
        }
        float f = widthFlex;
        float f2 = widthFlex2;
        float f3 = ((iLJJIFFI * 1.0f) / (f * 1.0f)) * f2;
        float f4 = iLJJ;
        if (f3 > f4) {
            iLJJIFFI = (int) (f * ((f4 * 1.0f) / (f2 * 1.0f)));
        } else {
            iLJJ = (int) f3;
        }
        TuplesKt.to(Integer.valueOf(iLJJIFFI), Integer.valueOf(iLJJ));
        this.w = Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE);
        new LinkedHashMap();
        Object parent = containerView.getParent();
        HSImageView hSImageView = null;
        if ((parent instanceof ViewGroup) && (view2 = (View) parent) != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.kap);
        } else {
            viewGroup = null;
        }
        this.z = viewGroup;
        Object parent2 = containerView.getParent();
        if ((parent2 instanceof ViewGroup) && (view = (View) parent2) != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kao);
        }
        this.A = hSImageView;
        this.B = new Pair<>(0, 0);
        this.C = new Pair<>(0, 0);
        this.E = LJFF();
        this.F = new AObjectS153S0100000_15(this, 36);
    }
}
