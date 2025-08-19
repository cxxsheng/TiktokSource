package com.bytedance.android.livesdk.chatroom.replay.play;

import X.AbstractC1711206gF;
import X.AnonymousClass0701;
import X.AnonymousClass0711;
import X.AnonymousClass0716;
import X.AnonymousClass0717;
import X.AnonymousClass0751;
import X.AnonymousClass0758;
import X.C04K6;
import X.C04YA;
import X.C06JH;
import X.C06JK;
import X.C070I;
import X.C071D;
import X.C071F;
import X.C071I;
import X.C071J;
import X.C071P;
import X.C071S;
import X.C073F;
import X.C073T;
import X.C074S;
import X.C075U;
import X.C07PJ;
import X.C0H6P;
import X.C1360005Dv;
import X.C1508540pFZ;
import X.C1566705y2;
import X.C1621630sBy;
import X.C1640906Nw;
import X.C1678306aw;
import X.C1696306dq;
import X.C1704306f8;
import X.C1704406f9;
import X.C1704806fD;
import X.C1704906fE;
import X.C1706406fT;
import X.C1706606fV;
import X.C1706706fW;
import X.C1706906fY;
import X.C1707706fg;
import X.C1709706g0;
import X.C1721806hx;
import X.C1724606iP;
import X.C1727506is;
import X.C1728606j3;
import X.C1730606jN;
import X.C1739306km;
import X.C1759406o1;
import X.C1819006xd;
import X.C18352070p;
import X.C18353070q;
import X.C18354070r;
import X.C18355070s;
import X.C18359070w;
import X.C18365071c;
import X.C183P;
import X.C183Q;
import X.C18419073e;
import X.C18424073j;
import X.C187O;
import X.C21234017wV;
import X.C2308711FIk;
import X.C2513809mP;
import X.C2556109tE;
import X.C651402Zh;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1667106Xy;
import X.InterfaceC1669606Yx;
import X.InterfaceC1679306b6;
import X.InterfaceC1679906bC;
import X.InterfaceC1702406ep;
import X.InterfaceC1711406gH;
import X.InterfaceC1715206gt;
import X.InterfaceC1725306iW;
import X.InterfaceC1732506jg;
import X.InterfaceC1739106kk;
import X.InterfaceC1739206kl;
import X.InterfaceC1754406nD;
import X.InterfaceC1774706qU;
import X.InterfaceC1818206xV;
import X.InterfaceC1819206xf;
import X.InterfaceC18357070u;
import X.InterfaceC18375071m;
import X.InterfaceC282530AvY;
import X.InterfaceC463801kX;
import X.ViewTreeObserverOnGlobalLayoutListenerC1739706kq;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.LiveRoomMemoryCacheOptUtils;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.chatroom.replay.datacontext.ReplayDataContextInject;
import com.bytedance.android.livesdk.chatroom.replay.element.ReplayBackgroundWidget;
import com.bytedance.android.livesdk.chatroom.replay.element.manager.ReplayBackPressedManager;
import com.bytedance.android.livesdk.chatroom.replay.floatwindow.ReplayFloatWindowManager;
import com.bytedance.android.livesdk.chatroom.replay.play.ReplayPlayFragment;
import com.bytedance.android.livesdk.chatroom.replay.player.viewcontrol.ReplayPlayerBackgroundWidget;
import com.bytedance.android.livesdk.chatroom.replay.session.room.ReplayVideoEngine;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.widget.ReplayResolutionServiceWidget;
import com.bytedance.android.livesdk.chatroom.replay_api.api.IReplayRoomEventListener;
import com.bytedance.android.livesdk.chatroom.replay_api.service.VSApplicationScope;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.model.ReplayRoomState;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.log.ReplayDurationLogger;
import com.bytedance.android.livesdk.chatroom.vs_base.metrics.ReplayUILatch;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayOrientationControlUIState;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayStatusBarUIState;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.ReplayEpisodeLog;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.EpisodeBasicInfo;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.context.VideoContext;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class ReplayPlayFragment extends C04YA implements InterfaceC282530AvY, InterfaceC1754406nD, C071S, InterfaceC18375071m, Observer<KVData> {
    public static final /* synthetic */ int S = 0;
    public LiveRecyclableWidget A;
    public View B;
    public C074S C;
    public ReplayDurationLogger D;
    public boolean E;
    public String F;
    public String G;
    public C18353070q H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final C18352070p f6310J;
    public boolean K;
    public final CompositeDisposable L;
    public final C1728606j3 M;
    public Pair<ReplayDataContext, ? extends Disposable> N;

    /* renamed from: O, reason: collision with root package name */
    public final ReplayDataContextInject f6311O;
    public boolean P;
    public C071D Q;
    public IReplayRoomEventListener R;
    public boolean c;
    public DataCenter d;
    public boolean e;
    public InterfaceC1774706qU f;
    public RecyclableWidgetManager g;
    public ReplayVideoEngine h;
    public C071I j;
    public final TransmitHandler k;
    public final Map<String, String> l;

    /* renamed from: m, reason: collision with root package name */
    public long f6312m;
    public boolean n;
    public final Lazy o;
    public final ViewTreeObserverOnGlobalLayoutListenerC1739706kq p;
    public final Lazy q;
    public View r;
    public Episode s;

    /* renamed from: t, reason: collision with root package name */
    public String f6313t;
    public final C18359070w u;
    public AnonymousClass0711 v;
    public LiveRecyclableWidget w;
    public ReplayBackgroundWidget x;
    public C1566705y2 y;
    public ReplayResolutionServiceWidget z;

    @Override // X.InterfaceC282530AvY
    public final void D0() {
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/replay/play/ReplayPlayFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ReplayPlayFragment";
    }

    @Override // X.InterfaceC282530AvY
    public final Fragment self() {
        return this;
    }

    @Override // X.InterfaceC282530AvY
    public final C071D f7() {
        return this.Q;
    }

    @Override // X.InterfaceC282530AvY
    public final IReplayRoomEventListener g7() {
        return this.R;
    }

    @Override // X.InterfaceC282530AvY
    public final boolean isNestedOutside() {
        return this.P;
    }

    @Override // X.InterfaceC282530AvY
    public final void n1() {
        stopPlay();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x09de  */
    /* JADX WARN: Type inference failed for: r0v231, types: [X.06wG] */
    @Override // X.C04YA, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r34) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 2610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.play.ReplayPlayFragment.onCreate(android.os.Bundle):void");
    }

    @Override // X.InterfaceC18375071m
    public final void Vy() {
        ReplayDurationLogger replayDurationLogger = this.D;
        if (replayDurationLogger != null) {
            replayDurationLogger.LIZ("exit");
            VideoContext videoContext = replayDurationLogger.LJI;
            if (videoContext != null) {
                videoContext.registerVideoPlayListener(replayDurationLogger.LJIILL);
            }
            replayDurationLogger.LIZJ();
            replayDurationLogger.LJIIL = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC282530AvY
    public final boolean onBackPressed() {
        if (!isAdded()) {
            return false;
        }
        DataCenter dataCenter = this.d;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        ReplayBackPressedManager replayBackPressedManagerLIZ = C1759406o1.LIZ(dataCenter);
        replayBackPressedManagerLIZ.getClass();
        replayBackPressedManagerLIZ.LIZ(getContext());
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.070p] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.06j3] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.06kq] */
    public ReplayPlayFragment() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ReplayPlayFragment_<init>_uiHandler");
        this.k = transmitHandler;
        this.l = new LinkedHashMap();
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(139));
        this.p = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.06kq
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                InterfaceC1162304Zu interfaceC1162304Zu;
                ReplayPlayFragment replayPlayFragment = this.a;
                View view = replayPlayFragment.r;
                View view2 = null;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view = null;
                }
                int height = view.getHeight();
                View view3 = replayPlayFragment.r;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view3 = null;
                }
                int width = view3.getWidth();
                if (height > 0 && width > 0) {
                    ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
                    C1739606kp c1739606kp = (C1739606kp) ReplayRoomFragmentScopeUtil.LIZ(C1739606kp.class);
                    DataCenter dataCenter = replayPlayFragment.d;
                    if (dataCenter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                        dataCenter = null;
                    }
                    c1739606kp.getClass();
                    c1739606kp.LIZJ = RangesKt___RangesKt.coerceAtLeast(width, height);
                    c1739606kp.LIZLLL = RangesKt___RangesKt.coerceAtMost(width, height);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updatePlayFragmentSize, width ");
                    sb.append(width);
                    sb.append(", height ");
                    sb.append(height);
                    ALogger.d("ReplayPlayFragmentUIState", StringBuilderCache.release(sb));
                    ReplayDataContext.Q.getClass();
                    ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
                    if (replayDataContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) replayDataContextLIZIZ.K.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[39])) != null) {
                        interfaceC1162304Zu.setValue(Boolean.TRUE);
                    }
                    View view4 = replayPlayFragment.r;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    } else {
                        view2 = view4;
                    }
                    ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
                    if (viewTreeObserver != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, replayPlayFragment.p);
                    }
                }
            }
        };
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(138));
        this.u = new C18359070w();
        this.f6310J = new C073F() { // from class: X.070p
            @Override // X.C073F
            public final void LIZ(long j, String str) {
                Bundle arguments;
                if (j > 0) {
                    C071I c071i = this.LIZ.j;
                    DataCenter dataCenter = null;
                    if (c071i == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoSession");
                        c071i = null;
                    }
                    if (j == c071i.LIZIZ && !TextUtils.isEmpty(str)) {
                        C071I c071i2 = this.LIZ.j;
                        if (c071i2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
                            c071i2 = null;
                        }
                        Boolean value = c071i2.LJIIIZ.LJII.getValue();
                        Boolean bool = Boolean.TRUE;
                        if (!Intrinsics.areEqual(value, bool) && (arguments = this.LIZ.getArguments()) != null) {
                            ReplayPlayFragment replayPlayFragment = this.LIZ;
                            arguments.putString("live.intent.extra.VIDEO_MODEL", str);
                            C071I c071i3 = replayPlayFragment.j;
                            if (c071i3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("videoSession");
                                c071i3 = null;
                            }
                            c071i3.LJIL = str;
                            C071I c071i4 = replayPlayFragment.j;
                            if (c071i4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("videoSession");
                                c071i4 = null;
                            }
                            c071i4.LJIIIZ.LJII.setValue(bool);
                            C071T c071tLIZLLL = C1739306km.LIZLLL();
                            if (c071tLIZLLL != null) {
                                c071tLIZLLL.LIZ(ReplayPlayFragment.wV(arguments), replayPlayFragment.getArguments());
                            }
                            DataCenter dataCenter2 = replayPlayFragment.d;
                            if (dataCenter2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                            } else {
                                dataCenter = dataCenter2;
                            }
                            ILiveLogFilter iLiveLogFilterLIZJ = C1721806hx.LIZ(dataCenter).LIZJ(ReplayEpisodeLog.class);
                            if (iLiveLogFilterLIZJ != null) {
                                ReplayEpisodeLog replayEpisodeLog = new ReplayEpisodeLog();
                                replayEpisodeLog.LJII = true;
                                iLiveLogFilterLIZJ.setData(replayEpisodeLog);
                            }
                        }
                    }
                }
            }
        };
        this.L = new CompositeDisposable();
        this.M = new InterfaceC463801kX() { // from class: X.06j3
            @Override // X.InterfaceC463801kX
            public final void LIZ(int i, int i2, boolean z) {
                boolean zBooleanValue;
                boolean z2;
                InterfaceC1669606Yx interfaceC1669606YxLJ;
                C06YM c06ymProvideVSPlayerViewControlService;
                C06YB c06ybProvideContext;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtTl1;
                InterfaceC1162704Zy<Episode> episode;
                Episode value;
                InterfaceC1702406ep<InterfaceC1732506jg> interfaceC1702406epEl1;
                InterfaceC1732506jg value2;
                FragmentActivity activity;
                if (PadConfigUtils.LIZJ() && (activity = this.LIZ.getActivity()) != null) {
                    i2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity);
                }
                InterfaceC1819206xf interfaceC1819206xfLIZJ = C1704906fE.LIZJ();
                DataCenter dataCenter = null;
                boolean z3 = true;
                if (interfaceC1819206xfLIZJ != null) {
                    DataCenter dataCenter2 = this.LIZ.d;
                    if (dataCenter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                        dataCenter2 = null;
                    }
                    if (!interfaceC1819206xfLIZJ.LJIJ(dataCenter2, PaidInteractEntry.CONTROL_ENTRY_GRAVITY_ORIENTATION) && !PadConfigUtils.LIZJ()) {
                        return;
                    }
                }
                ReplayPlayFragment replayPlayFragment = this.LIZ;
                DataCenter dataCenter3 = replayPlayFragment.d;
                if (dataCenter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                    dataCenter3 = null;
                }
                ReplayDataContext replayDataContextVV = replayPlayFragment.vV(dataCenter3);
                if (replayDataContextVV != null && (interfaceC1702406epEl1 = replayDataContextVV.el1()) != null && (value2 = interfaceC1702406epEl1.getValue()) != null && value2.LIZJ(Boolean.FALSE, Boolean.FALSE, false) && !PadConfigUtils.LIZJ()) {
                    return;
                }
                ReplayPlayFragment replayPlayFragment2 = this.LIZ;
                DataCenter dataCenter4 = replayPlayFragment2.d;
                if (dataCenter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                    dataCenter4 = null;
                }
                ReplayDataContext replayDataContextVV2 = replayPlayFragment2.vV(dataCenter4);
                if (replayDataContextVV2 != null && (episode = replayDataContextVV2.getEpisode()) != null && (value = episode.getValue()) != null && value.style == 2 && !PadConfigUtils.LIZJ()) {
                    return;
                }
                InterfaceC1669606Yx interfaceC1669606YxLJ2 = C1704906fE.LJ();
                if (interfaceC1669606YxLJ2 != null) {
                    DataCenter dataCenter5 = this.LIZ.d;
                    if (dataCenter5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                        dataCenter5 = null;
                    }
                    IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService = interfaceC1669606YxLJ2.provideVSProgressService(dataCenter5);
                    if (iReplayInnerProgressServiceProvideVSProgressService != null) {
                        DataCenter dataCenter6 = this.LIZ.d;
                        if (dataCenter6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                            dataCenter6 = null;
                        }
                        C1718006hL c1718006hLProvideContext = iReplayInnerProgressServiceProvideVSProgressService.provideContext(dataCenter6);
                        if (c1718006hLProvideContext != null && c1718006hLProvideContext.j) {
                            return;
                        }
                    }
                }
                ReplayPlayFragment replayPlayFragment3 = this.LIZ;
                if (!replayPlayFragment3.c) {
                    ALogger.i("replay_screen_orientaition_event", "return by fragment not visible");
                    return;
                }
                C1704406f9 c1704406f9 = ReplayDataContext.Q;
                DataCenter dataCenter7 = replayPlayFragment3.d;
                if (dataCenter7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                    dataCenter7 = null;
                }
                c1704406f9.getClass();
                ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter7);
                if (replayDataContextLIZIZ != null && (interfaceC1162204ZtTl1 = replayDataContextLIZIZ.tl1()) != null) {
                    zBooleanValue = interfaceC1162204ZtTl1.getValue().booleanValue();
                } else {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    if (i2 != 0 ? i2 != 8 || i != 0 : i != 8) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("return by is from cache ");
                        sb.append(zBooleanValue);
                        sb.append(",  is landscape switch ");
                        if (i2 != 0 ? i2 != 8 || i != 0 : i != 8) {
                            z3 = false;
                        }
                        sb.append(z3);
                        ALogger.i("replay_screen_orientaition_event", StringBuilderCache.release(sb));
                        return;
                    }
                } else {
                    if (i == i2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("return by target orientation ");
                        sb2.append(i);
                        sb2.append(", current orientation ");
                        sb2.append(i2);
                        ALogger.i("replay_screen_orientaition_event", StringBuilderCache.release(sb2));
                        return;
                    }
                    if (i2 == 0 || i2 == 8) {
                    }
                    C07F3.LIZLLL().getClass();
                    if (C07F3.LJ() && C1728706j4.LIZ <= 0) {
                        DataCenter dataCenter8 = this.LIZ.d;
                        if (dataCenter8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                            dataCenter8 = null;
                        }
                        Boolean bool = Boolean.FALSE;
                        if (((Boolean) dataCenter8.get("data_share_dialog_showing", (String) bool)).booleanValue()) {
                            ALogger.i("replay_screen_orientaition_event", "return by share dialog showing");
                            return;
                        }
                        DataCenter dataCenter9 = this.LIZ.d;
                        if (dataCenter9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                        } else {
                            dataCenter = dataCenter9;
                        }
                        if (((Boolean) dataCenter.get("data_dou_plus_dialog_showing", (String) bool)).booleanValue()) {
                            ALogger.i("replay_screen_orientaition_event", "return by dou plus dialog showing");
                            return;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onScreenOrientationChange set isMagicWindows");
                        sb3.append(PadConfigUtils.LIZIZ());
                        ALogger.d("pad_opt", StringBuilderCache.release(sb3));
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("systemAutoRotateEnabled ");
                        sb4.append(z);
                        sb4.append(", is replay senson switch ");
                        if (i2 != 0 ? i2 != 8 || i != 0 : i != 8) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        sb4.append(z2);
                        sb4.append(", current ");
                        sb4.append(i2);
                        sb4.append(", target ");
                        sb4.append(i);
                        ALogger.i("replay_screen_orientaition_event", StringBuilderCache.release(sb4));
                        if (!z) {
                            if (i2 == 0) {
                                if (i != 8) {
                                    return;
                                }
                            } else if (i2 != 8 || i != 0) {
                                return;
                            }
                        }
                        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
                        ReplayRoomFragmentScopeUtil.LIZ(ReplayOrientationControlUIState.class).getClass();
                        C1727506is.LIZ(i, 3);
                        return;
                    }
                    ALogger.i("replay_screen_orientaition_event", "return by dialog showing");
                }
                DataCenter dataCenter10 = this.LIZ.d;
                if (dataCenter10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                    dataCenter10 = null;
                }
                if (dataCenter10 != null && (interfaceC1669606YxLJ = C1704906fE.LJ()) != null && (c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ.provideVSPlayerViewControlService(dataCenter10)) != null && (c06ybProvideContext = c06ymProvideVSPlayerViewControlService.provideContext()) != null && (interfaceC1162204ZtFl1 = c06ybProvideContext.fl1()) != null && interfaceC1162204ZtFl1.getValue().booleanValue()) {
                    ALogger.i("replay_screen_orientaition_event", "return by is landscape lock");
                    return;
                }
                C07F3.LIZLLL().getClass();
                if (C07F3.LJ()) {
                }
                ALogger.i("replay_screen_orientaition_event", "return by dialog showing");
            }
        };
        this.f6311O = new ReplayDataContextInject();
    }

    public final void FV() {
        C071I c071i = this.j;
        if (c071i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i = null;
        }
        C18365071c c18365071c = c071i.LJIIIZ;
        c18365071c.LJII.observe(this, new AObjectS143S0100000_3(this, 62));
        c18365071c.LIZIZ.observe(this, new AObjectS143S0100000_3(this, 63));
        c18365071c.LJIJJLI.observe(this, new AObjectS143S0100000_3(this, 64));
        c18365071c.LJIILIIL.observe(this, new AObjectS143S0100000_3(this, 65));
        c18365071c.LJIILLIIL.observe(this, new AObjectS143S0100000_3(this, 66));
        c18365071c.LJIILL.observe(this, new AObjectS143S0100000_3(this, 67));
        c18365071c.LJIJI.observe(this, new AObjectS143S0100000_3(this, 68));
    }

    public final void xV() {
        InterfaceC1774706qU interfaceC1774706qU;
        InterfaceC1774706qU interfaceC1774706qU2 = this.f;
        if (interfaceC1774706qU2 == null) {
            return;
        }
        interfaceC1774706qU2.hideViews();
        InterfaceC1774706qU interfaceC1774706qU3 = this.f;
        if (interfaceC1774706qU3 != null) {
            interfaceC1774706qU3.hideFloatFragment();
        }
        if (!isDestroyed()) {
            InterfaceC1774706qU interfaceC1774706qU4 = this.f;
            if (interfaceC1774706qU4 != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.remove(interfaceC1774706qU4.self());
                try {
                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.pla10.rep10", "hiint8fr", "java/lang/Exception", ProfileManager.VERSION);
                    C18419073e c18419073eLIZ = C1706706fW.LIZ();
                    StackTraceElement[] stackTrace = e.getStackTrace();
                    Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                    c18419073eLIZ.LIZ(stackTrace);
                }
            }
            if (PadConfigUtils.LIZJ() && (interfaceC1774706qU = this.f) != null) {
                interfaceC1774706qU.setAddedBefore(false);
            }
        }
        this.f = null;
    }

    public final void AV() {
        String string;
        String string2;
        C18354070r c18354070r = new C18354070r();
        C071I c071i = this.j;
        DataCenter dataCenter = null;
        if (c071i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i = null;
        }
        String str = c071i.LJIIIIZZ.LJ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c18354070r.LIZIZ = str;
        C071I c071i2 = this.j;
        if (c071i2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i2 = null;
        }
        String str2 = c071i2.LJIIIIZZ.LIZJ;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c18354070r.LIZ = str2;
        C071I c071i3 = this.j;
        if (c071i3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i3 = null;
        }
        String str3 = c071i3.LJIIIIZZ.LJFF;
        Intrinsics.checkNotNullExpressionValue(str3, "<get-requestId>(...)");
        c18354070r.LIZJ = str3;
        C071I c071i4 = this.j;
        if (c071i4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i4 = null;
        }
        String str4 = c071i4.LJIIIIZZ.LJI;
        Intrinsics.checkNotNullExpressionValue(str4, "<get-logPb>(...)");
        c18354070r.LIZLLL = str4;
        Bundle arguments = getArguments();
        String str5 = "";
        if (arguments == null || (string = arguments.getString("live.intent.extra.VS_AWEME_VIDEO_ID", "")) == null) {
            string = "";
        }
        c18354070r.LJ = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string2 = arguments2.getString("search_params", "")) != null) {
            str5 = string2;
        }
        c18354070r.LJFF = str5;
        DataCenter dataCenter2 = this.d;
        if (dataCenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
        } else {
            dataCenter = dataCenter2;
        }
        ILiveLogFilter iLiveLogFilterLIZJ = C1721806hx.LIZ(dataCenter).LIZJ(C18354070r.class);
        if (iLiveLogFilterLIZJ != null) {
            iLiveLogFilterLIZJ.putAll(c18354070r.LIZ());
        }
    }

    public final void EV() {
        String string;
        Integer numValueOf;
        String string2;
        DataCenter dataCenter = this.d;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        if (dataCenter.get("video_first_frame_time", (String) null) != null) {
            DataCenter dataCenter2 = this.d;
            if (dataCenter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter2 = null;
            }
            C1721806hx c1721806hxLIZ = C1721806hx.LIZ(dataCenter2);
            Pair[] pairArr = new Pair[4];
            DataCenter dataCenter3 = this.d;
            if (dataCenter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter3 = null;
            }
            Integer num = (Integer) dataCenter3.get("video_first_frame_record", (String) 0);
            if (num != null) {
                string = num.toString();
            } else {
                string = null;
            }
            pairArr[0] = TuplesKt.to("vs_start_watch_record", String.valueOf(string));
            long jCurrentTimeMillis = System.currentTimeMillis();
            DataCenter dataCenter4 = this.d;
            if (dataCenter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter4 = null;
            }
            Object obj = dataCenter4.get("video_first_frame_time", (String) 0L);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            pairArr[1] = TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis - ((Number) obj).longValue()));
            DataCenter dataCenter5 = this.d;
            if (dataCenter5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter5 = null;
            }
            InterfaceC1679306b6 interfaceC1679306b6 = (InterfaceC1679306b6) dataCenter5.get("video_watch_record_logger_key", (String) null);
            if (interfaceC1679306b6 != null) {
                numValueOf = Integer.valueOf(interfaceC1679306b6.z());
            } else {
                numValueOf = null;
            }
            pairArr[2] = TuplesKt.to("vs_exit_watch_record", String.valueOf(numValueOf));
            DataCenter dataCenter6 = this.d;
            if (dataCenter6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter6 = null;
            }
            Integer num2 = (Integer) dataCenter6.get("video_max_watch_record", (String) 0);
            if (num2 != null) {
                string2 = num2.toString();
            } else {
                string2 = null;
            }
            pairArr[3] = TuplesKt.to("vs_max_watch_record", String.valueOf(string2));
            c1721806hxLIZ.LIZLLL("in_player_time", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
            DataCenter dataCenter7 = this.d;
            if (dataCenter7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter7 = null;
            }
            dataCenter7.lambda$put$1("video_first_frame_time", null);
            DataCenter dataCenter8 = this.d;
            if (dataCenter8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter8 = null;
            }
            dataCenter8.lambda$put$1("video_first_frame_record", null);
        }
    }

    public final void changeVisibility() {
        View view;
        View view2;
        RecyclableWidgetManager recyclableWidgetManager = null;
        DataCenter dataCenter = null;
        if (isResumed() && this.n) {
            if (this.v == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ReplayPlayFragment[");
                sb.append(hashCode());
                sb.append(']');
                ALogger.e(StringBuilderCache.release(sb), "prepareWidget fallback");
                prepareWidget();
            }
            if (!this.c) {
                this.c = true;
                C071I c071i = this.j;
                if (c071i == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoSession");
                    c071i = null;
                }
                if (c071i.LJIJ) {
                    C071I c071i2 = this.j;
                    if (c071i2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoSession");
                        c071i2 = null;
                    }
                    c071i2.LJIJ = false;
                }
                Object objProvideService = VSScopeUtil.INSTANCE.provideService(C071F.class);
                Intrinsics.checkNotNull(objProvideService);
                ((C071F) objProvideService).LIZ(false);
                AnonymousClass0711 anonymousClass0711 = this.v;
                if (anonymousClass0711 != null) {
                    anonymousClass0711.Lg();
                }
                if (this.z != null) {
                    RecyclableWidgetManager recyclableWidgetManager2 = this.g;
                    if (recyclableWidgetManager2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
                        recyclableWidgetManager2 = null;
                    }
                    recyclableWidgetManager2.load(this.z);
                }
                Map<String, C073T> map = ReplayFloatWindowManager.LJIIIZ;
                ReplayFloatWindowManager replayFloatWindowManagerLIZ = C1707706fg.LIZ();
                DataCenter dataCenter2 = this.d;
                if (dataCenter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                } else {
                    dataCenter = dataCenter2;
                }
                replayFloatWindowManagerLIZ.LJ = dataCenter;
                C1707706fg.LIZ().getClass();
            }
            if (OrientationUtils.LJI(getActivity()) && (view2 = this.B) != null) {
                UtilityKotlinExtentionsKt.LJII(view2);
            }
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            if (!(!ReplayRoomFragmentScopeUtil.LIZ(C1709706g0.class).LIZJ()) && (view = this.B) != null) {
                UtilityKotlinExtentionsKt.LJII(view);
                return;
            }
            return;
        }
        if (!this.c) {
            return;
        }
        this.c = false;
        AnonymousClass0711 anonymousClass07112 = this.v;
        if (anonymousClass07112 != null) {
            anonymousClass07112.Kg();
        }
        Object objProvideService2 = VSScopeUtil.INSTANCE.provideService(C071F.class);
        Intrinsics.checkNotNull(objProvideService2);
        ((C071F) objProvideService2).LIZ(true);
        RecyclableWidgetManager recyclableWidgetManager3 = this.g;
        if (recyclableWidgetManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
        } else {
            recyclableWidgetManager = recyclableWidgetManager3;
        }
        recyclableWidgetManager.unload(this.z);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplayPlayFragment[");
        sb.append(hashCode());
        sb.append(']');
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onPause, roomId=");
        C071I c071i = this.j;
        C071I c071i2 = null;
        if (c071i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i = null;
        }
        sb2.append(c071i.LIZIZ);
        sb2.append(", userId=");
        C071I c071i3 = this.j;
        if (c071i3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
        } else {
            c071i2 = c071i3;
        }
        sb2.append(c071i2.LIZJ);
        StringBuilderCache.release(sb2);
        super.onPause();
        Object objProvideService = VSScopeUtil.INSTANCE.provideService(AnonymousClass0716.class);
        Intrinsics.checkNotNull(objProvideService);
        ((AnonymousClass0716) objProvideService).LIZ(getActivity());
        EV();
        CV("exit");
        ReplayDurationLogger replayDurationLogger = this.D;
        if (replayDurationLogger != null) {
            if (C1704306f8.LIZIZ(replayDurationLogger.LIZ) && replayDurationLogger.LJIIJ) {
                VideoContext videoContext = replayDurationLogger.LJI;
                if (videoContext != null) {
                    videoContext.unregisterVideoPlayListener(replayDurationLogger.LJIILL);
                }
                replayDurationLogger.LIZ("background");
            }
            replayDurationLogger.LJIIIZ = true;
        }
        changeVisibility();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        boolean z;
        super.onResume();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplayPlayFragment[");
        sb.append(hashCode());
        sb.append(']');
        ALogger.d(StringBuilderCache.release(sb), "start onResume");
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        int iHashCode = hashCode();
        ReplayFragmentScope replayFragmentScope2 = ReplayRoomFragmentScopeUtil.LIZ;
        if (replayFragmentScope2 != null && C21234017wV.LIZIZ(replayFragmentScope2)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ALogger.e("ReplayRoomFragmentScopeUtil", "fragment scope未enter");
        } else {
            ReplayFragmentScope replayFragmentScope3 = ReplayRoomFragmentScopeUtil.LIZ;
            if (replayFragmentScope3 == null || replayFragmentScope3.getFragmentHashCode() != iHashCode) {
                ALogger.e("ReplayRoomFragmentScopeUtil", "fragment scope与当前fragment不匹配");
            }
        }
        ReplayDurationLogger replayDurationLogger = this.D;
        if (replayDurationLogger != null) {
            if (C1704306f8.LIZIZ(replayDurationLogger.LIZ) && replayDurationLogger.LJIIIZ && replayDurationLogger.LJIIJ) {
                VideoContext videoContext = replayDurationLogger.LJI;
                if (videoContext != null) {
                    videoContext.registerVideoPlayListener(replayDurationLogger.LJIILL);
                }
                VideoContext videoContext2 = replayDurationLogger.LJI;
                if (videoContext2 != null && videoContext2.isPlaying() && replayDurationLogger.LIZLLL == -1) {
                    replayDurationLogger.LIZLLL = SystemClock.elapsedRealtime();
                }
            }
            replayDurationLogger.LJIIIZ = false;
        }
        changeVisibility();
        View view = this.r;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.p);
        }
        C18353070q c18353070q = this.H;
        if (c18353070q != null && C2308711FIk.LIZ && NetworkUtils.LIZJ(c18353070q.LIZ, c18353070q.LJ)) {
            c18353070q.LIZ();
        }
    }

    public final void LIZLLL() {
        ReplayEpisodeLog replayEpisodeLog;
        AnonymousClass0701.LJIILJJIL().setStreamType(25);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplayPlayFragment[");
        sb.append(hashCode());
        sb.append(']');
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startRoom, roomId=");
        C071I c071i = this.j;
        if (c071i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i = null;
        }
        sb2.append(c071i.LIZIZ);
        sb2.append(", userId=");
        C071I c071i2 = this.j;
        if (c071i2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i2 = null;
        }
        sb2.append(c071i2.LIZJ);
        StringBuilderCache.release(sb2);
        C071I c071i3 = this.j;
        if (c071i3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i3 = null;
        }
        if (!c071i3.LJIILLIIL) {
            VSApplicationScope scope = VSScopeUtil.INSTANCE.getScope();
            ScopeManager.LIZ.getClass();
            AnonymousClass0717 anonymousClass0717 = (AnonymousClass0717) ScopeManager.LJFF(scope, AnonymousClass0717.class);
            if (anonymousClass0717 != null) {
                C071I c071i4 = this.j;
                if (c071i4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoSession");
                    c071i4 = null;
                }
                anonymousClass0717.LIZ(Long.valueOf(c071i4.LIZIZ), this.f6310J);
            }
        }
        if (!this.e) {
            Disposable disposableLIZLLL = AnonymousClass0701.LJFF().LIZLLL(new ReplayPlayFragment$startPlay$1(this));
            if (disposableLIZLLL != null) {
                this.L.add(disposableLIZLLL);
            }
            Disposable disposableLJIJ = AnonymousClass0701.LJFF().LJIJ(new ReplayPlayFragment$startPlay$3(this));
            if (disposableLJIJ != null) {
                this.L.add(disposableLJIJ);
            }
            this.e = true;
        }
        DataCenter dataCenter = this.d;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        dataCenter.observeForever("cmd_interact_state_change", this);
        dataCenter.observeForever("data_media_introduction_showing", this);
        dataCenter.observeForever("cmd_video_gift_start", this);
        dataCenter.observeForever("cmd_video_replay_start", this);
        dataCenter.observeForever("cmd_video_seek_complete", this);
        dataCenter.observeForever("cmd_video_pause", this);
        dataCenter.observeForever("video_schedule_load_level_p0", this, true);
        C071I c071i5 = this.j;
        if (c071i5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i5 = null;
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        C071J c071j = new C071J(arguments);
        c071i5.getClass();
        c071i5.LJIIIIZZ = c071j;
        C071I c071i6 = this.j;
        if (c071i6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i6 = null;
        }
        Episode episode = c071i6.LJIIJJI;
        if (episode == null || (replayEpisodeLog = AnonymousClass0758.LIZ(episode)) == null) {
            replayEpisodeLog = new ReplayEpisodeLog();
            C071I c071i7 = this.j;
            if (c071i7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoSession");
                c071i7 = null;
            }
            String strValueOf = String.valueOf(c071i7.LIZIZ);
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            replayEpisodeLog.LIZIZ = strValueOf;
            C071I c071i8 = this.j;
            if (c071i8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoSession");
                c071i8 = null;
            }
            String str = c071i8.LJIIIIZZ.LJIILIIL;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            replayEpisodeLog.LJI = str;
        }
        DataCenter dataCenter2 = this.d;
        if (dataCenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter2 = null;
        }
        C1721806hx.LIZ(dataCenter2).LIZLLL("enter_room", MapsKt__MapsKt.toMutableMap(replayEpisodeLog.LIZ()), new Object[0]);
        ReplayDurationLogger replayDurationLogger = this.D;
        if (replayDurationLogger != null) {
            VideoContext videoContext = replayDurationLogger.LJI;
            if (videoContext != null) {
                videoContext.registerVideoPlayListener(replayDurationLogger.LJIILL);
            }
            replayDurationLogger.LIZJ();
            replayDurationLogger.LJIIJ = true;
        }
        ReplayVideoEngine replayVideoEngine = this.h;
        if (replayVideoEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
            replayVideoEngine = null;
        }
        replayVideoEngine.enterVideo();
        Context context = getContext();
        if (context != null && (context instanceof Activity)) {
            C18359070w c18359070w = this.u;
            c18359070w.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation((Activity) context);
            c18359070w.LIZ();
        }
        C18359070w c18359070w2 = this.u;
        c18359070w2.LIZJ = true;
        c18359070w2.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void prepareWidget() {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.play.ReplayPlayFragment.prepareWidget():void");
    }

    public final void stopPlay() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplayPlayFragment[");
        sb.append(hashCode());
        sb.append(']');
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("stopRoom, episodeId=");
        C071I c071i = this.j;
        if (c071i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i = null;
        }
        sb2.append(c071i.LIZIZ);
        sb2.append(", userId=");
        C071I c071i2 = this.j;
        if (c071i2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i2 = null;
        }
        sb2.append(c071i2.LIZJ);
        StringBuilderCache.release(sb2);
        C18419073e c18419073eLIZ = C1706706fW.LIZ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("VSVideoFragment call stop room, roomId = ");
        C071I c071i3 = this.j;
        if (c071i3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i3 = null;
        }
        sb3.append(c071i3.LIZIZ);
        sb3.append(", userId = ");
        C071I c071i4 = this.j;
        if (c071i4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i4 = null;
        }
        sb3.append(c071i4.LIZJ);
        sb3.append(", currPlayFragment[");
        sb3.append(this);
        sb3.append(']');
        c18419073eLIZ.d("ttlive_room_exit", StringBuilderCache.release(sb3));
        LiveRecyclableWidget liveRecyclableWidget = this.w;
        if (liveRecyclableWidget != null) {
            liveRecyclableWidget.onUnload();
        }
        EV();
        CV("exit");
        this.L.clear();
        this.e = false;
        DataCenter dataCenter = this.d;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        dataCenter.removeObserver(this);
        DataCenter dataCenter2 = this.d;
        if (dataCenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter2 = null;
        }
        dataCenter2.lambda$put$1("video_schedule_load_level_p0", Boolean.FALSE);
        QmiHandler.removeCallbacksAndMessages2(this.k, null);
        ReplayVideoEngine replayVideoEngine = this.h;
        if (replayVideoEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
            replayVideoEngine = null;
        }
        replayVideoEngine.endVideo(EndReason.JUMP_TO_OTHER.INSTANCE);
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("first_enter_room", false)) {
            if (OrientationUtils.LJI(getActivity())) {
                View view = this.B;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJII(view);
                }
            } else {
                View view2 = this.B;
                if (view2 != null) {
                    UtilityKotlinExtentionsKt.LJIIIZ(view2);
                }
            }
        }
        VSApplicationScope scope = VSScopeUtil.INSTANCE.getScope();
        ScopeManager.LIZ.getClass();
        AnonymousClass0717 anonymousClass0717 = (AnonymousClass0717) ScopeManager.LJFF(scope, AnonymousClass0717.class);
        if (anonymousClass0717 != null) {
            C071I c071i5 = this.j;
            if (c071i5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoSession");
                c071i5 = null;
            }
            anonymousClass0717.LIZIZ(Long.valueOf(c071i5.LIZIZ));
        }
        Pair<ReplayDataContext, ? extends Disposable> pair = this.N;
        if (pair != null) {
            Disposable second = pair.getSecond();
            if (second != null) {
                second.dispose();
            }
            this.N = null;
        }
        Iterator it = ((ArrayList) this.f6311O.LIZ).iterator();
        while (it.hasNext()) {
            ((Disposable) ((Pair) it.next()).getSecond()).dispose();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        C651402Zh<Object, String> c651402Zh;
        InterfaceC1702406ep<InterfaceC1739106kk> interfaceC1702406epGl1;
        InterfaceC1739106kk value;
        InterfaceC1702406ep<InterfaceC1732506jg> interfaceC1702406epEl1;
        InterfaceC1732506jg value2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplayPlayFragment[");
        sb.append(hashCode());
        sb.append(']');
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onDestroy, roomId=");
        C071I c071i = this.j;
        if (c071i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i = null;
        }
        sb2.append(c071i.LIZIZ);
        sb2.append(", userId=");
        C071I c071i2 = this.j;
        if (c071i2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i2 = null;
        }
        sb2.append(c071i2.LIZJ);
        StringBuilderCache.release(sb2);
        super.onDestroy();
        C06JK c06jkLJIJJLI = AnonymousClass0701.LJIJJLI();
        if (c06jkLJIJJLI != null) {
            if (this.d == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            }
            c06jkLJIJJLI.exitRoom();
        }
        AnonymousClass0701.LJIILJJIL().onModuleStop("live_replay");
        AnonymousClass0701.LJIILJJIL().onExitRoom();
        AnonymousClass0701.LJIILJJIL().stopTimerMonitor(hashCode());
        AnonymousClass0701.LJIILJJIL().release(hashCode());
        C18353070q c18353070q = this.H;
        if (c18353070q != null) {
            C0H6P c0h6p = c18353070q.LIZJ;
            WeakReference<Context> weakReference = c0h6p.LIZ;
            if (weakReference != null && weakReference.get() != null) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(c0h6p.LIZ.get(), c0h6p);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs_.ba.n.liv626", "unbi", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            C0H6P c0h6p2 = c18353070q.LIZJ;
            C18355070s c18355070s = c18353070q.LJFF;
            Iterator it = ((HashMap) c0h6p2.LIZJ).entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (c18355070s.equals(((Reference) entry.getKey()).get())) {
                    ((HashMap) c0h6p2.LIZJ).remove(entry.getKey());
                    break;
                }
            }
        }
        this.H = null;
        this.z = null;
        DataCenter dataCenter = this.d;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
        } else {
            SparseArray<C1730606jN> sparseArray = C1730606jN.d;
            C1730606jN c1730606jN = sparseArray.get(dataCenter.hashCode());
            if (c1730606jN != null) {
                c1730606jN.a.clear();
                ((ArrayList) c1730606jN.b).clear();
            }
            sparseArray.remove(dataCenter.hashCode());
        }
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter2 = this.d;
        if (dataCenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter2 = null;
        }
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter2);
        if (replayDataContextLIZIZ != null && (interfaceC1702406epEl1 = replayDataContextLIZIZ.el1()) != null && (value2 = interfaceC1702406epEl1.getValue()) != null) {
            value2.LIZIZ();
        }
        DataCenter dataCenter3 = this.d;
        if (dataCenter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter3 = null;
        }
        ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(dataCenter3);
        if (replayDataContextLIZIZ2 != null && (interfaceC1702406epGl1 = replayDataContextLIZIZ2.gl1()) != null && (value = interfaceC1702406epGl1.getValue()) != null) {
            value.LIZIZ();
        }
        InterfaceC18357070u interfaceC18357070uLIZLLL = AnonymousClass0701.LIZLLL();
        C071I c071i3 = this.j;
        if (c071i3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i3 = null;
        }
        interfaceC18357070uLIZLLL.LJIJJ(c071i3.LIZIZ);
        stopPlay();
        C1706406fT.LIZ().dismissAllWebDialogs(getActivity());
        this.e = false;
        ReplayVideoEngine replayVideoEngine = this.h;
        if (replayVideoEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
            replayVideoEngine = null;
        }
        replayVideoEngine.destroy();
        if (!LiveRoomMemoryCacheOptUtils.LIZ() && (c651402Zh = C075U.LIZ().LIZ) != null) {
            synchronized (c651402Zh) {
                c651402Zh.LIZJ(-1);
            }
        }
        DataCenter dataCenter4 = this.d;
        if (dataCenter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter4 = null;
        }
        Intrinsics.checkNotNullParameter(dataCenter4, "dataCenter");
        Map<DataCenter, ReplayBackPressedManager> map = ReplayBackPressedManager.LIZJ;
        if (map.containsKey(dataCenter4)) {
            map.remove(dataCenter4);
        }
        View view = this.r;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.p);
        }
        Episode episode = this.s;
        if (episode != null) {
            AnonymousClass0701.LJII().clearLiveRoomController(String.valueOf(episode.attachRoomId), hashCode());
        }
        C187O.LIZJ().LIZIZ();
        C1706606fV.LIZ().LIZJ();
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        DataCenter dataCenter5 = this.d;
        if (dataCenter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter5 = null;
        }
        interfaceC1669606YxLJ.releaseService(dataCenter5);
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        int iHashCode = hashCode();
        ReplayFragmentScope replayFragmentScope2 = ReplayRoomFragmentScopeUtil.LIZ;
        if (replayFragmentScope2 != null && replayFragmentScope2.getFragmentHashCode() == iHashCode) {
            ReplayFragmentScope replayFragmentScope3 = ReplayRoomFragmentScopeUtil.LIZ;
            if (replayFragmentScope3 != null && C21234017wV.LIZIZ(replayFragmentScope3)) {
                C21234017wV.LIZJ(replayFragmentScope3);
            }
            ReplayRoomFragmentScopeUtil.LIZ = null;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("leaveFragmentScope:");
            sb3.append(iHashCode);
            ALogger.e("ReplayRoomFragmentScopeUtil", StringBuilderCache.release(sb3));
        }
        InterfaceC1819206xf interfaceC1819206xfLIZJ = C1704906fE.LIZJ();
        if (interfaceC1819206xfLIZJ != null) {
            interfaceC1819206xfLIZJ.LIZLLL(hashCode(), hashCode(), PaidSceneViewEntry.REPLAY_IN_ROOM);
        }
    }

    @Override // X.InterfaceC282530AvY
    public final void Hf(C04K6 c04k6) {
        this.R = c04k6;
    }

    @Override // X.InterfaceC282530AvY
    public final void cp(AnonymousClass0751 anonymousClass0751) {
        this.Q = anonymousClass0751;
    }

    @Override // X.InterfaceC282530AvY
    public final void setNestedOutside(boolean z) {
        this.P = z;
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.n = z;
        changeVisibility();
    }

    public static long wV(Bundle bundle) throws NumberFormatException {
        long j = 0;
        if (bundle.getLong("live.intent.extra.ITEM_ID", 0L) > 0) {
            return bundle.getLong("live.intent.extra.ITEM_ID");
        }
        if (!TextUtils.isEmpty(bundle.getString("live.intent.extra.ITEM_ID", ""))) {
            try {
                String string = bundle.getString("live.intent.extra.ITEM_ID");
                if (string != null) {
                    j = Long.parseLong(string);
                    return j;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.pla10.rep10", "gitid", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return j;
    }

    @Override // X.InterfaceC1754406nD
    public final void LLLZL(long j) {
        Episode episode = this.s;
        if (episode != null && episode.getId() != j) {
            return;
        }
        DataCenter dataCenter = this.d;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        ReplayBackPressedManager replayBackPressedManagerLIZ = C1759406o1.LIZ(dataCenter);
        replayBackPressedManagerLIZ.getClass();
        replayBackPressedManagerLIZ.LIZ(getContext());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        C071I c071i = this.j;
        if (c071i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i = null;
        }
        outState.putInt("live.SCREEN_ORIENTATION", c071i.LJIILL);
        outState.putString("live.REPORT_ANCHOR_URL", this.f6313t);
        super.onSaveInstanceState(outState);
    }

    public final void HV(Configuration configuration) {
        boolean z;
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        ReplayStatusBarUIState replayStatusBarUIState = (ReplayStatusBarUIState) ReplayRoomFragmentScopeUtil.LIZ(ReplayStatusBarUIState.class);
        Context context = getContext();
        DataCenter dataCenter = this.d;
        View view = null;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        if (configuration != null && configuration.orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        int iLJIIZILJ = replayStatusBarUIState.LJIIZILJ(context, dataCenter, z);
        View view2 = this.r;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            view = view2;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l35);
        C18359070w c18359070w = this.u;
        c18359070w.LIZ.clear();
        c18359070w.LIZ = new WeakReference<>(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        c18359070w.LIZ();
        C18359070w c18359070w2 = this.u;
        c18359070w2.LIZIZ = iLJIIZILJ;
        c18359070w2.LIZ();
    }

    @Override // X.InterfaceC282530AvY
    public final void e7(String str) {
        Bundle arguments;
        C071I c071i = this.j;
        String string = null;
        if (c071i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i = null;
        }
        ReplayRoomState replayRoomState = c071i.LJII;
        ReplayRoomState replayRoomState2 = ReplayRoomState.VIDEO_STARTED;
        if (replayRoomState == replayRoomState2 || replayRoomState == ReplayRoomState.DETACHED) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                Bundle bundle = arguments2.getBundle("live.intent.extra.ENTER_LIVE_EXTRA");
                C071I c071i2 = this.j;
                if (c071i2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoSession");
                    c071i2 = null;
                }
                c071i2.LJIIJ.LIZ(bundle);
            }
            if (getArguments() != null && replayRoomState == replayRoomState2) {
                return;
            }
        }
        if (C2308711FIk.LIZ && (arguments = getArguments()) != null && arguments.getBoolean("enter_from_detail_live")) {
            DataCenter dataCenter = this.d;
            if (dataCenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter = null;
            }
            ILiveLogFilter iLiveLogFilterLIZJ = C1721806hx.LIZ(dataCenter).LIZJ(C18354070r.class);
            Bundle bundle2 = arguments.getBundle("live.intent.extra.ENTER_LIVE_EXTRA");
            if (bundle2 != null) {
                string = bundle2.getString("enter_method");
            }
            if (!TextUtils.isEmpty(string) && iLiveLogFilterLIZJ != null) {
                iLiveLogFilterLIZJ.put("enter_method", string);
            }
        }
        LIZLLL();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null && kVData.getData() != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != 1137175981) {
                if (iHashCode == 1982692311 && key.equals("cmd_video_seek_complete")) {
                    CV("seek");
                    return;
                }
                return;
            }
            if (!key.equals("cmd_video_pause") || !Intrinsics.areEqual(kVData.getData(), Boolean.TRUE)) {
                return;
            }
            CV("pause");
        }
    }

    public final boolean uV(Episode episode) {
        C2556109tE c2556109tESubscribeReplayInfo;
        C2513809mP c2513809mP;
        ReplayPaidInfo replayPaidInfo;
        FragmentActivity activity = getActivity();
        if ((activity != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) == 1) || PadConfigUtils.LIZJ()) {
            return false;
        }
        if (LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG.getValue().getEnable() && FoldScreenUtils.LJ()) {
            return false;
        }
        IMainEpisode iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
        if ((iMainEpisode == null || ((!iMainEpisode.isPaidReplay() || iMainEpisode.isPaidCameraReplay() || iMainEpisode.isPrivilegeCameraReplay() || iMainEpisode.subscribeReplayInfo() != null || (replayPaidInfo = iMainEpisode.getReplayPaidInfo()) == null || replayPaidInfo.isDelivery()) && ((c2556109tESubscribeReplayInfo = iMainEpisode.subscribeReplayInfo()) == null || (c2513809mP = c2556109tESubscribeReplayInfo.d) == null || c2513809mP.c == 1))) && episode.style != 2) {
            return false;
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity2, OrientationUtils.LIZJ(1, true));
        }
        return true;
    }

    public final void GV(String str) {
        C1566705y2 c1566705y2;
        Dialog dialog;
        if (isViewValid() && getContext() != null) {
            if (this.y == null) {
                this.y = new C1566705y2();
            }
            Context context = getContext();
            if (context != null && (c1566705y2 = this.y) != null) {
                DialogFragment dialogFragment = c1566705y2.a;
                if (dialogFragment != null && (dialog = dialogFragment.getDialog()) != null && dialog.isShowing()) {
                    return;
                }
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                float f = displayMetrics.widthPixels;
                float f2 = displayMetrics.density;
                int i = (int) (f / f2);
                int iLJJIJ = (int) (displayMetrics.heightPixels / f2);
                if (iLJJIJ >= i) {
                    i = iLJJIJ;
                    iLJJIJ = i;
                }
                int iLJJIJ2 = (int) (i * 0.7f);
                if (PadConfigUtils.LIZJ()) {
                    iLJJIJ2 = (int) C1621630sBy.LJJIJ(C1621630sBy.LJIL());
                    iLJJIJ = (int) C1621630sBy.LJJIJ(iLJJIJ);
                }
                if (str == null) {
                    return;
                }
                Uri.Builder builderAppendQueryParameter = AnnieHelper.createH5SchemeBuilderByUrl(str).appendQueryParameter("width", String.valueOf(iLJJIJ)).appendQueryParameter("height", String.valueOf(iLJJIJ2)).appendQueryParameter("gravity", "bottom").appendQueryParameter("landscape_custom_gravity", ProfileManager.VERSION).appendQueryParameter("landscape_custom_height", ProfileManager.VERSION).appendQueryParameter("show_dim", "0").appendQueryParameter("type", "popup");
                C070I c070iLJIJ = AnonymousClass0701.LJIJ();
                Intrinsics.checkNotNull(builderAppendQueryParameter);
                c070iLJIJ.LJIIJ(builderAppendQueryParameter);
                C18424073j c18424073jLIZ = C1706406fT.LIZ();
                Uri uriBuild = builderAppendQueryParameter.build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                c1566705y2.a = c18424073jLIZ.LIZ(context, uriBuild);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        C071D c071d;
        InterfaceC1774706qU interfaceC1774706qU;
        int iLIZ;
        super.onActivityCreated(bundle);
        WidgetFrameworkOptHelper.LJFF();
        AnonymousClass0701.LJIILJJIL().startTimerMonitor(hashCode());
        AnonymousClass0701.LJIILJJIL().onEnterRoom();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.getWindow().setSoftInputMode(48);
            if (C1621630sBy.LJIJI().getConfiguration().orientation == 2) {
                iLIZ = 0;
            } else {
                iLIZ = 1;
            }
            if (PadConfigUtils.LIZJ()) {
                iLIZ = OrientationUtils.LIZ();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity, OrientationUtils.LIZJ(iLIZ, true));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(activity.getWindow(), 128);
            AnonymousClass0701.LIZLLL().LJJII(activity);
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("VideoAbsInteractionFragment");
        C071I c071i = null;
        if (fragmentFindFragmentByTag != 0) {
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            if (PadConfigUtils.LIZJ() && (fragmentFindFragmentByTag instanceof InterfaceC1774706qU) && (interfaceC1774706qU = (InterfaceC1774706qU) fragmentFindFragmentByTag) != null) {
                interfaceC1774706qU.setAddedBefore(false);
            }
        }
        C1360005Dv.LIZIZ = System.currentTimeMillis();
        LIZLLL();
        C071I c071i2 = this.j;
        if (c071i2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
        } else {
            c071i = c071i2;
        }
        if (c071i.LJII == ReplayRoomState.IDLE && (c071d = this.Q) != null) {
            c071d.exitRoom();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Activity activity;
        VideoContext videoContext;
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        InterfaceC1711406gH interfaceC1711406gHLIZIZ = ReplayRoomFragmentScopeUtil.LIZIZ();
        if (interfaceC1711406gHLIZIZ != null) {
            if (newConfig.orientation == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            interfaceC1711406gHLIZIZ.LIZJ(z2);
            if (FoldScreenUtils.LIZJ(newConfig) == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            interfaceC1711406gHLIZIZ.LJIIJJI(z3);
        }
        Context context = getContext();
        if (context != null) {
            AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(ReplayOrientationControlUIState.class);
            int i2 = newConfig.orientation;
            abstractC1711206gFLIZ.getClass();
            VideoContext videoContext2 = VideoContext.getVideoContext(context);
            if (videoContext2 != null) {
                if (i2 == 2) {
                    i = 0;
                } else {
                    i = 1;
                }
                videoContext2.setScreenOrientation(i);
            }
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            C1727506is.LIZIZ(context, z, abstractC1711206gFLIZ.LJIIL());
        }
        ReplayDurationLogger replayDurationLogger = this.D;
        if (replayDurationLogger != null && (videoContext = replayDurationLogger.LJI) != null && videoContext.isPlaying() && replayDurationLogger.LJIIJ) {
            replayDurationLogger.LIZ("orientation_change");
            replayDurationLogger.LIZLLL = SystemClock.elapsedRealtime();
        }
        AnonymousClass0711 anonymousClass0711 = this.v;
        if (anonymousClass0711 != null) {
            anonymousClass0711.Ig(false, newConfig);
        }
        HV(newConfig);
        if (!TextUtils.isEmpty(this.f6313t)) {
            GV(this.f6313t);
            this.f6313t = "";
        }
        Context context2 = getContext();
        View view = null;
        if ((context2 instanceof Activity) && (activity = (Activity) context2) != null) {
            int iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity);
            C18359070w c18359070w = this.u;
            c18359070w.LIZLLL = iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation;
            c18359070w.LIZ();
            ReplayEpisodeLog replayEpisodeLog = new ReplayEpisodeLog();
            replayEpisodeLog.LJFF = iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation;
            DataCenter dataCenter = this.d;
            if (dataCenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter = null;
            }
            ILiveLogFilter iLiveLogFilterLIZJ = C1721806hx.LIZ(dataCenter).LIZJ(ReplayEpisodeLog.class);
            if (iLiveLogFilterLIZJ != null) {
                iLiveLogFilterLIZJ.putAll(replayEpisodeLog.LIZ());
            }
        }
        View view2 = this.r;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            view = view2;
        }
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.06kr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ReplayPlayFragment replayPlayFragment = this.a;
                View view3 = replayPlayFragment.r;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view3 = null;
                }
                ViewTreeObserver viewTreeObserver = view3.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, replayPlayFragment.p);
                }
            }
        });
    }

    public final ReplayDataContext vV(DataCenter dataCenter) {
        FragmentActivity activity;
        ReplayDataContext first;
        if (this.N == null) {
            Pair<ReplayDataContext, ? extends Disposable> pairLIZ = C183P.LIZ(AFLambdaS299S0000000_3.get$arr$(136));
            C1704406f9 c1704406f9 = ReplayDataContext.Q;
            ReplayDataContext ctx = pairLIZ.getFirst();
            c1704406f9.getClass();
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            C183Q.LIZ(ReplayDataContext.class, ctx);
            if (dataCenter != null) {
                C183Q.LIZ(dataCenter, ctx);
            }
            this.N = pairLIZ;
            this.f6311O.LIZ(dataCenter);
            Pair<ReplayDataContext, ? extends Disposable> pair = this.N;
            if (pair != null && (first = pair.getFirst()) != null) {
                first.bl1().LIZLLL(new C1678306aw(dataCenter));
                first.rl1().LIZLLL(new C1640906Nw());
            }
        }
        if (!AnonymousClass0701.LIZIZ().LJIIIIZZ(dataCenter) && (activity = getActivity()) != null) {
            ViewModelProviders.of(activity, AnonymousClass0701.LIZIZ().LJIIIZ(dataCenter)).get(AnonymousClass0701.LIZIZ().LJIILLIIL());
        }
        Pair<ReplayDataContext, ? extends Disposable> pair2 = this.N;
        if (pair2 != null) {
            return pair2.getFirst();
        }
        return null;
    }

    public final void CV(String str) {
        String string;
        Integer numValueOf;
        String strValueOf;
        String string2;
        DataCenter dataCenter = this.d;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        if (dataCenter.get("video_play_time", (String) null) != null) {
            if (!TextUtils.equals(str, "pause")) {
                DataCenter dataCenter2 = this.d;
                if (dataCenter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                    dataCenter2 = null;
                }
                if (((Boolean) dataCenter2.get("cmd_video_pause", (String) Boolean.FALSE)).booleanValue()) {
                    return;
                }
            }
            DataCenter dataCenter3 = this.d;
            if (dataCenter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter3 = null;
            }
            C1721806hx c1721806hxLIZ = C1721806hx.LIZ(dataCenter3);
            Pair[] pairArr = new Pair[4];
            DataCenter dataCenter4 = this.d;
            if (dataCenter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter4 = null;
            }
            Integer num = (Integer) dataCenter4.get("video_play_record", (String) 0);
            if (num != null) {
                string = num.toString();
            } else {
                string = null;
            }
            pairArr[0] = TuplesKt.to("vs_start_watch_record", String.valueOf(string));
            long jCurrentTimeMillis = System.currentTimeMillis();
            DataCenter dataCenter5 = this.d;
            if (dataCenter5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter5 = null;
            }
            Object obj = dataCenter5.get("video_play_time", (String) 0L);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            pairArr[1] = TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis - ((Number) obj).longValue()));
            if (TextUtils.equals(str, "seek")) {
                DataCenter dataCenter6 = this.d;
                if (dataCenter6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                    dataCenter6 = null;
                }
                strValueOf = ((Long) dataCenter6.get("video_pre_seek_record", (String) 0L)).toString();
            } else {
                DataCenter dataCenter7 = this.d;
                if (dataCenter7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                    dataCenter7 = null;
                }
                InterfaceC1679306b6 interfaceC1679306b6 = (InterfaceC1679306b6) dataCenter7.get("video_watch_record_logger_key", (String) null);
                if (interfaceC1679306b6 != null) {
                    numValueOf = Integer.valueOf(interfaceC1679306b6.z());
                } else {
                    numValueOf = null;
                }
                strValueOf = String.valueOf(numValueOf);
            }
            pairArr[2] = TuplesKt.to("vs_exit_watch_record", strValueOf);
            DataCenter dataCenter8 = this.d;
            if (dataCenter8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter8 = null;
            }
            Integer num2 = (Integer) dataCenter8.get("video_max_watch_record", (String) 0);
            if (num2 != null) {
                string2 = num2.toString();
            } else {
                string2 = null;
            }
            pairArr[3] = TuplesKt.to("vs_max_watch_record", String.valueOf(string2));
            c1721806hxLIZ.LIZLLL("in_player_dynamic_content_time", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
            DataCenter dataCenter9 = this.d;
            if (dataCenter9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter9 = null;
            }
            dataCenter9.lambda$put$1("video_play_time", null);
            DataCenter dataCenter10 = this.d;
            if (dataCenter10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter10 = null;
            }
            dataCenter10.lambda$put$1("video_play_record", null);
        }
    }

    @Override // X.InterfaceC18375071m
    public final void JO(C1706906fY c1706906fY) {
        Integer numValueOf;
        String str;
        C1819006xd c1819006xdLIZ;
        IMainEpisode iMainEpisodeLIZ;
        LiveRecyclableWidget liveRecyclableWidget;
        Episode episode;
        Integer num = c1706906fY.LIZIZ;
        if (num != null && num.intValue() == 1 && (episode = c1706906fY.LIZ) != null) {
            uV(episode);
        }
        C074S c074s = this.C;
        if (c074s != null) {
            c074s.LIZJ = false;
            c074s.LJ = false;
        }
        DataCenter dataCenter = this.d;
        DataCenter dataCenter2 = null;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        this.s = DataCenterExtensionsKt.LIZ(dataCenter);
        AnonymousClass0711 anonymousClass0711 = this.v;
        if (anonymousClass0711 != null) {
            anonymousClass0711.th(c1706906fY);
        }
        ReplayResolutionServiceWidget replayResolutionServiceWidget = this.z;
        if ((replayResolutionServiceWidget instanceof ReplayResolutionServiceWidget) && replayResolutionServiceWidget != null) {
            replayResolutionServiceWidget.Jg(0L);
            Disposable disposable = replayResolutionServiceWidget.b;
            if (disposable != null) {
                disposable.dispose();
            }
            replayResolutionServiceWidget.d = false;
            Disposable disposable2 = replayResolutionServiceWidget.c;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            replayResolutionServiceWidget.j = null;
            VideoContext videoContext = VideoContext.getVideoContext(replayResolutionServiceWidget.context);
            if (videoContext != null) {
                replayResolutionServiceWidget.h = videoContext;
                replayResolutionServiceWidget.Kg();
            }
        }
        Pair[] pairArr = new Pair[3];
        AnonymousClass0711 anonymousClass07112 = this.v;
        if (anonymousClass07112 != null) {
            Episode episode2 = this.s;
            if (episode2 != null) {
                episode2.getId();
            }
            numValueOf = Integer.valueOf(anonymousClass07112.Jg());
        } else {
            numValueOf = null;
        }
        pairArr[0] = TuplesKt.to("seek_type", String.valueOf(numValueOf));
        DataCenter dataCenter3 = this.d;
        if (dataCenter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter3 = null;
        }
        if (C1704806fD.LIZ(dataCenter3)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[1] = TuplesKt.to("is_screencast", str);
        pairArr[2] = TuplesKt.to("cast_type", "__ott_cast__");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        DataCenter dataCenter4 = this.d;
        if (dataCenter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter4 = null;
        }
        C1721806hx.LIZ(dataCenter4).LIZLLL("show", mapMutableMapOf, new Object[0]);
        DataCenter dataCenter5 = this.d;
        if (dataCenter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter5 = null;
        }
        C1721806hx.LIZ(dataCenter5).LIZLLL("rec_play", mapMutableMapOf, new Object[0]);
        LiveRecyclableWidget liveRecyclableWidget2 = this.w;
        if (liveRecyclableWidget2 != null) {
            liveRecyclableWidget2.onUnload();
        }
        if (this.w != null && (c1819006xdLIZ = C06JH.LIZ()) != null && (iMainEpisodeLIZ = c1819006xdLIZ.LIZ()) != null && iMainEpisodeLIZ.isPaidReplay() && (liveRecyclableWidget = this.w) != null) {
            liveRecyclableWidget.onLoad(null);
        }
        InterfaceC1774706qU interfaceC1774706qU = this.f;
        if (interfaceC1774706qU != null) {
            interfaceC1774706qU.refreshWidget(c1706906fY);
        }
        InterfaceC1715206gt interfaceC1715206gtLIZIZ = AnonymousClass0701.LIZIZ();
        DataCenter dataCenter6 = this.d;
        if (dataCenter6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
        } else {
            dataCenter2 = dataCenter6;
        }
        NextLiveData<Boolean> nextLiveDataLJII = interfaceC1715206gtLIZIZ.LJII(dataCenter2);
        if (nextLiveDataLJII != null) {
            nextLiveDataLJII.setValue(Boolean.TRUE);
        }
    }

    @Override // X.C071S
    public final void MR(Episode episode) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        ReplayPlayerBackgroundWidget replayPlayerBackgroundWidgetLIZJ;
        InterfaceC1819206xf interfaceC1819206xfLIZJ;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        String userId;
        Intrinsics.checkNotNullParameter(episode, "episode");
        DataCenter dataCenter = this.d;
        DataCenter dataCenter2 = null;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        ReplayDataContext replayDataContextVV = vV(dataCenter);
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        DataCenter dataCenter3 = this.d;
        if (dataCenter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter3 = null;
        }
        InterfaceC1679906bC interfaceC1679906bCLIZ = interfaceC1669606YxLJ.LIZ(dataCenter3);
        if (interfaceC1679906bCLIZ != null) {
            Context context = getContext();
            C071I c071i = this.j;
            if (c071i == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoSession");
                c071i = null;
            }
            interfaceC1679906bCLIZ.onStartRoom(episode, context, replayDataContextVV, c071i);
        }
        zV(episode);
        try {
            BcmSDK bcmSDK = BcmSDK.LIZIZ;
            PageFinder pageFinderVia = PageFinder.via(getView());
            BcmParams bcmParams = new BcmParams();
            bcmParams.put("room_id", String.valueOf(episode.roomId));
            if (episode.author() == null) {
                ALogger.w("ReplayPlayFragment", "onEnter setBcmPageParams author is null");
            }
            IBaseUser iBaseUserAuthor = episode.author();
            if (iBaseUserAuthor != null && (userId = iBaseUserAuthor.getUserId()) != null) {
                bcmParams.put("author_id", userId);
            }
            bcmSDK.getClass();
            BcmSDK.LIZIZ(pageFinderVia, bcmParams, true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.pla10.rep10", "oen", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
        if (replayDataContextVV != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) replayDataContextVV.E.LIZ(replayDataContextVV, ReplayDataContext.R[32])) != null) {
            interfaceC1162304Zu2.setValue(Boolean.TRUE);
        }
        C071I c071i2 = this.j;
        if (c071i2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i2 = null;
        }
        if (c071i2.LJIILIIL.isEmpty()) {
            if (this.x == null) {
                C071I c071i3 = this.j;
                if (c071i3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoSession");
                    c071i3 = null;
                }
                this.x = new ReplayBackgroundWidget(c071i3);
            }
            RecyclableWidgetManager recyclableWidgetManager = this.g;
            if (recyclableWidgetManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
                recyclableWidgetManager = null;
            }
            recyclableWidgetManager.load(R.id._47c_res_0x7f0ac9ef, (Widget) this.x, false);
        }
        C071I c071i4 = this.j;
        if (c071i4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i4 = null;
        }
        if (!c071i4.LJIILLIIL) {
            Pair[] pairArr = new Pair[3];
            String str = episode.itemId;
            if (str == null) {
                str = "";
            }
            pairArr[0] = TuplesKt.to("item_id", str);
            pairArr[1] = TuplesKt.to("play_delta", ProfileManager.VERSION);
            pairArr[2] = TuplesKt.to("source", "0");
            Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            InterfaceC1725306iW interfaceC1725306iWLIZ = C1739306km.LIZ();
            if (interfaceC1725306iWLIZ != null) {
                interfaceC1725306iWLIZ.LIZLLL(mapMapOf, episode.notReportPV);
            }
        }
        AnonymousClass0701.LJIILJJIL().onEnterPlay();
        InterfaceC1819206xf interfaceC1819206xfLIZJ2 = C1704906fE.LIZJ();
        if (interfaceC1819206xfLIZJ2 != null) {
            interfaceC1819206xfLIZJ2.LJIILL(hashCode(), hashCode(), PaidSceneViewEntry.REPLAY_IN_ROOM);
        }
        InterfaceC1819206xf interfaceC1819206xfLIZJ3 = C1704906fE.LIZJ();
        if (interfaceC1819206xfLIZJ3 != null) {
            interfaceC1819206xfLIZJ3.LJJIIJZLJL(hashCode(), new EnterExtra(false));
        }
        C1724606iP.LIZ().LIZJ(getActivity(), this, true);
        if (this.w == null && !AnonymousClass0701.LIZLLL().isSaas() && (interfaceC1819206xfLIZJ = C1704906fE.LIZJ()) != null) {
            View view = this.r;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view = null;
            }
            C07PJ c07pjLJIIZILJ = interfaceC1819206xfLIZJ.LJIIZILJ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v07), episode);
            if (c07pjLJIIZILJ != null) {
                this.w = c07pjLJIIZILJ;
                RecyclableWidgetManager recyclableWidgetManager2 = this.g;
                if (recyclableWidgetManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
                    recyclableWidgetManager2 = null;
                }
                recyclableWidgetManager2.load((Widget) this.w, false);
            }
        }
        InterfaceC1667106Xy interfaceC1667106XyLJI = C1739306km.LJI();
        if (interfaceC1667106XyLJI != null && (replayPlayerBackgroundWidgetLIZJ = interfaceC1667106XyLJI.LIZJ()) != null) {
            RecyclableWidgetManager recyclableWidgetManager3 = this.g;
            if (recyclableWidgetManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
                recyclableWidgetManager3 = null;
            }
            recyclableWidgetManager3.load(R.id.v0c, replayPlayerBackgroundWidgetLIZJ);
        }
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter4 = this.d;
        if (dataCenter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
        } else {
            dataCenter2 = dataCenter4;
        }
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter2);
        if (replayDataContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) replayDataContextLIZIZ.x.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[22])) != null) {
            interfaceC1162304Zu.setValue(episode);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zV(com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r12) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.play.ReplayPlayFragment.zV(com.bytedance.android.livesdkapi.depend.model.live.episode.Episode):void");
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplayPlayFragment[");
        sb.append(hashCode());
        sb.append(']');
        ALogger.d(StringBuilderCache.release(sb), "start onViewCreated");
        this.r = view;
        DataCenter dataCenter = null;
        HV(null);
        ReplayVideoEngine replayVideoEngine = this.h;
        if (replayVideoEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
            replayVideoEngine = null;
        }
        final C071I c071i = this.j;
        if (c071i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i = null;
        }
        replayVideoEngine.addTask(new C071P(c071i) { // from class: X.071G
            public final C071I LIZIZ;

            {
                Intrinsics.checkNotNullParameter(c071i, "session");
                this.LIZIZ = c071i;
            }

            @Override // X.C071P
            public final void LIZIZ(Map<String, ? extends Object> extra) {
                boolean z;
                Intrinsics.checkNotNullParameter(extra, "extra");
                C18419073e c18419073eLIZ = C1706706fW.LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("start interaction task ");
                sb2.append(this.LIZIZ.LIZIZ);
                c18419073eLIZ.d("ttlive_room", StringBuilderCache.release(sb2));
                if (this.LIZIZ.LJIIJJI == null) {
                    C18419073e c18419073eLIZ2 = C1706706fW.LIZ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("start interaction room null ");
                    sb3.append(this.LIZIZ.LIZIZ);
                    c18419073eLIZ2.e("ttlive_room", StringBuilderCache.release(sb3));
                }
                C071I c071i2 = this.LIZIZ;
                if (c071i2.LJII == ReplayRoomState.PREPARED) {
                    c071i2.LIZ(ReplayRoomState.VIDEO_STARTED);
                    this.LIZIZ.getClass();
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "ReplayStartInteractionTask_startInteraction");
                    AnonymousClass0701.LIZLLL().LJIL();
                    QmiHandler.removeMessages2(transmitHandler, 28);
                    InterfaceC1711406gH interfaceC1711406gHLIZIZ = ReplayRoomFragmentScopeUtil.LIZIZ();
                    if (interfaceC1711406gHLIZIZ != null) {
                        Episode episode = this.LIZIZ.LJIIJJI;
                        if (episode != null && episode.style == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        interfaceC1711406gHLIZIZ.LJII(!z);
                    }
                    C071I c071i3 = this.LIZIZ;
                    c071i3.LJIIIZ.LJIILLIIL.setValue(c071i3.LJIIJJI);
                    Boolean value = this.LIZIZ.LJIIIZ.LJII.getValue();
                    Boolean bool = Boolean.TRUE;
                    if (!Intrinsics.areEqual(value, bool)) {
                        this.LIZIZ.LJIIIZ.LJII.setValue(bool);
                    }
                }
            }
        });
        ReplayVideoEngine replayVideoEngine2 = this.h;
        if (replayVideoEngine2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
            replayVideoEngine2 = null;
        }
        final C071I c071i2 = this.j;
        if (c071i2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i2 = null;
        }
        replayVideoEngine2.addTask(new C071P(c071i2) { // from class: X.071H
            public final C071I LIZIZ;

            public final void LIZJ() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ReplayStopInteractionTask_hideInteraction");
                AnonymousClass0701.LIZLLL().LJIL();
                QmiHandler.removeMessages2(transmitHandler, 28);
                this.LIZIZ.LJIIIZ.LJIJI.setValue(Boolean.TRUE);
            }

            {
                Intrinsics.checkNotNullParameter(c071i2, "session");
                this.LIZIZ = c071i2;
            }

            @Override // X.C071P
            public final void LIZIZ(Map<String, ? extends Object> extra) {
                Intrinsics.checkNotNullParameter(extra, "extra");
                ReplayRoomState replayRoomState = this.LIZIZ.LJII;
                if (replayRoomState == ReplayRoomState.PREPARING_WITH_PRE_SHOW) {
                    LIZJ();
                    this.LIZIZ.LIZ(ReplayRoomState.PREPARING);
                } else {
                    if (replayRoomState != ReplayRoomState.VIDEO_STARTED) {
                        return;
                    }
                    LIZJ();
                    this.LIZIZ.getClass();
                    this.LIZIZ.getClass();
                    this.LIZIZ.LIZ(ReplayRoomState.PREPARED);
                }
            }
        });
        View view2 = this.r;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        RecyclableWidgetManager recyclableWidgetManagerGV = RecyclableWidgetManager.GV(this, view2);
        Intrinsics.checkNotNullExpressionValue(recyclableWidgetManagerGV, "of(...)");
        this.g = recyclableWidgetManagerGV;
        recyclableWidgetManagerGV.c = C187O.LIZJ();
        RecyclableWidgetManager recyclableWidgetManager = this.g;
        if (recyclableWidgetManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
            recyclableWidgetManager = null;
        }
        DataCenter dataCenter2 = this.d;
        if (dataCenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
        } else {
            dataCenter = dataCenter2;
        }
        recyclableWidgetManager.setDataCenter(dataCenter);
        prepareWidget();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment onCreateView ");
        sb.append(hashCode());
        sb.append(" room ");
        C071I c071i = this.j;
        if (c071i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i = null;
        }
        sb.append(c071i.LIZIZ);
        StringBuilderCache.release(sb);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3be1, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.container);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06123a));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(null);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void BV(long j, String str, Bundle bundle, boolean z) {
        int i;
        Object obj;
        Bundle bundle2 = new Bundle();
        bundle2.putLong("live.intent.extra.ROOM_ID", j);
        bundle2.putString("live.intent.extra.ENTER_LIVE_SOURCE", str);
        bundle2.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle);
        if (bundle != null) {
            i = bundle.getInt("orientation", 0);
        } else {
            i = 0;
        }
        bundle2.putInt("orientation", i);
        Bundle arguments = getArguments();
        if (arguments != null) {
            long j2 = arguments.getLong("live.intent.extra.ITEM_ID", 0L);
            if (j2 != 0) {
                bundle2.putLong("live.intent.extra.FROM_ROOM_ID", j2);
            }
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (obj = arguments2.get("live.intent.extra.USER_ID")) != null && bundle2.get("live.intent.extra.USER_ID") == null) {
            bundle2.putString("live.intent.extra.USER_ID", obj.toString());
        }
        if (!z) {
            AnonymousClass0701.LIZLLL().LJJIIJ(bundle2, getArguments());
        }
        bundle2.putString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", "type_inner");
        if (bundle != null) {
            Bundle bundle3 = new Bundle();
            int i2 = bundle.getInt("live.intent.extra.ITEM_TYPE", -1);
            if (i2 > 0) {
                bundle3.putInt("live.intent.extra.ITEM_TYPE", i2);
                if (bundle.getLong("live.intent.extra.ITEM_ID", -1L) > 0) {
                    bundle3.putLong("live.intent.extra.ITEM_ID", bundle.getLong("live.intent.extra.ITEM_ID", -1L));
                }
                if (!StringUtils.isEmpty(bundle.getString("live.intent.extra.VS_EPISODE"))) {
                    bundle3.putString("live.intent.extra.VS_EPISODE", bundle.getString("live.intent.extra.VS_EPISODE"));
                }
                String string = bundle.getString("live.intent.extra.VS_VIDEO_ID");
                if (!TextUtils.isEmpty(string)) {
                    bundle3.putString("live.intent.extra.VS_VIDEO_ID", string);
                }
                String string2 = bundle.getString("live.intent.extra.VIDEO_MODEL");
                if (!TextUtils.isEmpty(string2)) {
                    bundle3.putString("live.intent.extra.VIDEO_MODEL", string2);
                }
                if (bundle.getLong("live.intent.extra.VS_SHOW_WATCH_RECORD", -1L) >= 0) {
                    bundle3.getLong("live.intent.extra.VS_SHOW_WATCH_RECORD", bundle.getLong("live.intent.extra.VS_SHOW_WATCH_RECORD", -1L));
                }
                if (!StringUtils.isEmpty(bundle.getString("live.intent.extra.VS_FROM_EPISODE_ID"))) {
                    bundle3.putString("live.intent.extra.VS_FROM_EPISODE_ID", bundle.getString("live.intent.extra.VS_FROM_EPISODE_ID"));
                }
                if (!StringUtils.isEmpty(bundle.getString("live.intent.extra.VS_FROM_MODULE_NAME"))) {
                    bundle3.putString("live.intent.extra.VS_FROM_MODULE_NAME", bundle.getString("live.intent.extra.VS_FROM_MODULE_NAME"));
                }
                if (!StringUtils.isEmpty(bundle.getString("live.intent.extra.VS_EXTENSION_TYPE"))) {
                    bundle3.putString("live.intent.extra.VS_EXTENSION_TYPE", bundle.getString("live.intent.extra.VS_EXTENSION_TYPE"));
                }
                if (bundle.getInt("live.intent.extra.SCREEN_ORIENTATION", -1) >= 0) {
                    bundle3.putInt("live.intent.extra.SCREEN_ORIENTATION", bundle.getInt("live.intent.extra.SCREEN_ORIENTATION", 1));
                }
                if (bundle.containsKey("live.intent.extra.VS_JUMP_TO_EPISODE_FROM_EPISODE")) {
                    bundle3.putBoolean("live.intent.extra.VS_JUMP_TO_EPISODE_FROM_EPISODE", bundle.getBoolean("live.intent.extra.VS_JUMP_TO_EPISODE_FROM_EPISODE", false));
                }
                if (!TextUtils.isEmpty(bundle.getString("live.intent.extra.VS_HAS_CHASE_RECORD", ""))) {
                    bundle3.putString("live.intent.extra.VS_HAS_CHASE_RECORD", bundle.getString("live.intent.extra.VS_HAS_CHASE_RECORD", ""));
                }
                if (bundle.containsKey("live.intent.extra.VS_START_PLAY_POSITION")) {
                    bundle3.putLong("live.intent.extra.VS_START_PLAY_POSITION", bundle.getLong("live.intent.extra.VS_START_PLAY_POSITION", -1L));
                }
                if (bundle.containsKey("vs.intent.extra.BACK_TO_CUSTOM_ACTIVITY_URL")) {
                    bundle3.putString("vs.intent.extra.BACK_TO_CUSTOM_ACTIVITY_URL", bundle.getString("vs.intent.extra.BACK_TO_CUSTOM_ACTIVITY_URL", ""));
                }
                if (bundle.containsKey("vs.intent.extra.IS_SINGLE_ROOM")) {
                    bundle3.putBoolean("vs.intent.extra.IS_SINGLE_ROOM", bundle.getBoolean("vs.intent.extra.IS_SINGLE_ROOM", false));
                }
                if (bundle.containsKey("live.intent.extra.EXTRA_VS_CAMERA_ID")) {
                    bundle3.putLong("live.intent.extra.EXTRA_VS_CAMERA_ID", bundle.getLong("live.intent.extra.EXTRA_VS_CAMERA_ID", -1L));
                }
                if (bundle.containsKey("live.intent.extra.VS_SEND_SHOW_EVENT_INSIDE")) {
                    bundle3.putBoolean("live.intent.extra.VS_SEND_SHOW_EVENT_INSIDE", bundle.getBoolean("live.intent.extra.VS_SEND_SHOW_EVENT_INSIDE", false));
                }
                if (bundle.containsKey("live.intent.extra.VS_AUTO_FROM_FIRST_SHOW")) {
                    bundle3.putInt("live.intent.extra.VS_AUTO_FROM_FIRST_SHOW", bundle.getInt("live.intent.extra.VS_AUTO_FROM_FIRST_SHOW", -1));
                }
                if (bundle.containsKey("search_params")) {
                    bundle3.putString("search_params", bundle.getString("search_params"));
                }
                if (bundle.containsKey("ecom_live_params")) {
                    bundle3.putString("ecom_live_params", bundle.getString("ecom_live_params"));
                }
                if (bundle.containsKey("carry_search_params")) {
                    bundle3.putString("carry_search_params", bundle.getString("carry_search_params"));
                }
                if (bundle.containsKey("pop_type")) {
                    bundle3.putString("pop_type", bundle.getString("pop_type"));
                }
                if (bundle.containsKey("log_params")) {
                    bundle3.putString("log_params", bundle.getString("log_params"));
                }
                if (bundle.containsKey("vs_panel_url")) {
                    bundle3.putString("vs_panel_url", bundle.getString("vs_panel_url"));
                }
                if (bundle.containsKey("live.intent.extra.EXTRA_VS_SCHEMA_PRE_REQUEST_STATUS")) {
                    bundle3.putString("live.intent.extra.EXTRA_VS_SCHEMA_PRE_REQUEST_STATUS", bundle.getString("live.intent.extra.EXTRA_VS_SCHEMA_PRE_REQUEST_STATUS"));
                }
                if (bundle.containsKey("live.intent.extra.VS_START_HIGHLIGHT_POSITION")) {
                    bundle3.putLong("live.intent.extra.VS_START_HIGHLIGHT_POSITION", bundle.getLong("live.intent.extra.VS_START_HIGHLIGHT_POSITION"));
                }
                if (bundle.containsKey("multitab_select_tabid")) {
                    bundle3.putLong("multitab_select_tabid", bundle.getLong("multitab_select_tabid"));
                }
                if (bundle.containsKey("collection_id")) {
                    bundle3.putString("collection_id", bundle.getString("collection_id"));
                }
                if (bundle.containsKey("live.intent.extra.VS_START_HIGHLIGHT_STANDARD")) {
                    bundle3.putBoolean("live.intent.extra.VS_START_HIGHLIGHT_STANDARD", bundle.getBoolean("live.intent.extra.VS_START_HIGHLIGHT_STANDARD"));
                }
                if (bundle.containsKey("live.intent.extra.VS_START_PLAY_DESCRIPTION")) {
                    bundle3.putString("live.intent.extra.VS_START_PLAY_DESCRIPTION", bundle.getString("live.intent.extra.VS_START_PLAY_DESCRIPTION"));
                }
                if (bundle.containsKey("live.intent.extra.VS_START_POSITION_FIRST")) {
                    bundle3.putBoolean("live.intent.extra.VS_START_POSITION_FIRST", bundle.getBoolean("live.intent.extra.VS_START_POSITION_FIRST"));
                }
            }
            bundle2.putAll(bundle3);
        }
        C1724606iP.LIZ().startLive(getContext(), j, bundle2);
        if (this.I && getActivity() != null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
            C187O.LIZJ().LIZIZ();
        }
    }

    @Override // X.C071S
    public final void tS(long j, String userId, boolean z, Episode episode, RoomError error) {
        EpisodeBasicInfo episodeBasicInfo;
        MultiTab replaysTabs;
        List<MultiTab.TabItem> validTabs;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        AnonymousClass0701.LJIILJJIL().forceStopLoadStallMonitor(j);
        ReplayUILatch.MAIN_UI.reset();
        ReplayDurationLogger replayDurationLogger = this.D;
        if (replayDurationLogger != null) {
            VideoContext videoContext = replayDurationLogger.LJI;
            if (videoContext != null) {
                videoContext.unregisterVideoPlayListener(replayDurationLogger.LJIILL);
            }
            replayDurationLogger.LIZ("exit");
            replayDurationLogger.LJIIJ = false;
        }
        C071I c071i = this.j;
        if (c071i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i = null;
        }
        if (!Intrinsics.areEqual(c071i.LJIIIZ.LJIIIIZZ.getValue(), Boolean.TRUE)) {
            return;
        }
        Episode episode2 = this.s;
        if (episode2 != null && (episodeBasicInfo = episode2.episodeBasicInfo) != null && (replaysTabs = episodeBasicInfo.getReplaysTabs()) != null && (validTabs = replaysTabs.getValidTabs()) != null) {
            for (MultiTab.TabItem tabItem : validTabs) {
                String schema = tabItem.getSchema();
                if (schema != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(schema);
                    sb.append("&room_id=");
                    DataCenter dataCenter = this.d;
                    if (dataCenter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                        dataCenter = null;
                    }
                    sb.append(DataCenterExtensionsKt.LJ(dataCenter).getId());
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(C1508540pFZ.LIZ(strRelease));
                    sb2.append("&tab_id=");
                    sb2.append(tabItem.getTabId());
                    C1508540pFZ.LIZLLL(StringBuilderCache.release(sb2));
                }
            }
        }
        Map<String, C073T> map = ReplayFloatWindowManager.LJIIIZ;
        ReplayFloatWindowManager replayFloatWindowManagerLIZ = C1707706fg.LIZ();
        replayFloatWindowManagerLIZ.LJ = null;
        replayFloatWindowManagerLIZ.LIZJ = null;
        DataCenter dataCenter2 = this.d;
        if (dataCenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter2 = null;
        }
        dataCenter2.lambda$put$1("data_audience_backtrace_service", null);
        MatchRoomLandScapeAnimUtil.LIZ.getClass();
        MatchRoomLandScapeAnimUtil.LJIIJJI(0L);
        InterfaceC1739206kl interfaceC1739206klLJ = C1739306km.LJ();
        if (interfaceC1739206klLJ != null) {
            interfaceC1739206klLJ.reset();
        }
        InterfaceC1819206xf interfaceC1819206xfLIZJ = C1704906fE.LIZJ();
        if (interfaceC1819206xfLIZJ != null) {
            interfaceC1819206xfLIZJ.LJIL(hashCode(), userId, z, error, new EndReason());
        }
    }

    @Override // X.InterfaceC1754406nD
    public final void K0(int i, int i2, int i3, String source, Object obj) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtDl1;
        Window window;
        Integer numValueOf;
        Window window2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtDl12;
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.f == null) {
            return;
        }
        DataCenter dataCenter = null;
        Integer numValueOf2 = null;
        if (i != 1) {
            if (i != 2 || !isViewValid()) {
                return;
            }
            C18419073e c18419073eLIZ = C1706706fW.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WHAT_SWITCH_TO_HORIZONTAL event to hide interaction; id");
            C071I c071i = this.j;
            if (c071i == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoSession");
                c071i = null;
            }
            sb.append(c071i.LIZIZ);
            c18419073eLIZ.d("ttlive_room_exit", StringBuilderCache.release(sb));
            DataCenter dataCenter2 = this.d;
            if (dataCenter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter2 = null;
            }
            ReplayDataContext replayDataContextVV = vV(dataCenter2);
            if (replayDataContextVV != null && (interfaceC1162204ZtDl12 = replayDataContextVV.dl1()) != null) {
                interfaceC1162204ZtDl12.setValue(0);
            }
            if (getActivity() != null) {
                DataCenter dataCenter3 = this.d;
                if (dataCenter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                    dataCenter3 = null;
                }
                dataCenter3.lambda$put$1("data_has_change_screen_orientation", Boolean.TRUE);
                FragmentActivity activity = getActivity();
                if (activity != null && (window2 = activity.getWindow()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 2048);
                }
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ReplayPlayFragment_changeOrientationPlayEvent");
                transmitHandler.postDelayed(new Runnable() { // from class: X.06mu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Window window3;
                        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
                        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(ReplayStatusBarUIState.class);
                        FragmentActivity activity2 = this.a.getActivity();
                        FragmentActivity activity3 = this.a.getActivity();
                        if (activity3 != null) {
                            window3 = activity3.getWindow();
                        } else {
                            window3 = null;
                        }
                        abstractC1711206gFLIZ.getClass();
                        ReplayStatusBarUIState.LJIILL(activity2, window3, true);
                    }
                }, 100L);
                if (i2 == 0) {
                    i2 = 0;
                }
                int iLIZJ = OrientationUtils.LIZJ(i2, true);
                if (i3 != 0) {
                    DataCenter dataCenter4 = this.d;
                    if (dataCenter4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                        dataCenter4 = null;
                    }
                    FragmentActivity activity2 = getActivity();
                    if (activity2 != null) {
                        numValueOf2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity2));
                    }
                    C1360005Dv.LIZ(dataCenter4, i3, numValueOf2, iLIZJ);
                }
                FragmentActivity activity3 = getActivity();
                if (activity3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity3, iLIZJ);
                }
            }
            Context context = getContext();
            if (context != null && (context instanceof Activity)) {
                C18359070w c18359070w = this.u;
                c18359070w.LIZLLL = 0;
                c18359070w.LIZ();
                return;
            }
            return;
        }
        if (!isViewValid()) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onEvent set isVSFullScreen:false isMagicWindows:");
        sb2.append(PadConfigUtils.LIZIZ());
        ALogger.d("pad_opt", StringBuilderCache.release(sb2));
        FragmentActivity activity4 = getActivity();
        if (activity4 != null && activity4.getWindow() != null) {
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(ReplayStatusBarUIState.class);
            FragmentActivity activity5 = getActivity();
            FragmentActivity activity6 = getActivity();
            if (activity6 != null) {
                window = activity6.getWindow();
            } else {
                window = null;
            }
            abstractC1711206gFLIZ.getClass();
            ReplayStatusBarUIState.LJIILL(activity5, window, false);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onEvent set requestedOrientation:SCREEN_ORIENTATION_PORTRAIT isMagicWindows");
            sb3.append(PadConfigUtils.LIZIZ());
            ALogger.d("pad_opt", StringBuilderCache.release(sb3));
            if (i3 != 0) {
                DataCenter dataCenter5 = this.d;
                if (dataCenter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                    dataCenter5 = null;
                }
                FragmentActivity activity7 = getActivity();
                if (activity7 != null) {
                    numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity7));
                } else {
                    numValueOf = null;
                }
                C1360005Dv.LIZ(dataCenter5, i3, numValueOf, 1);
            }
            FragmentActivity activity8 = getActivity();
            if (activity8 != null) {
                if (i2 == 0) {
                    i2 = 1;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity8, OrientationUtils.LIZJ(i2, true));
            }
        }
        C18419073e c18419073eLIZ2 = C1706706fW.LIZ();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("WHAT_SWITCH_TO_PORTRAIT event to hide interaction; id");
        C071I c071i2 = this.j;
        if (c071i2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i2 = null;
        }
        sb4.append(c071i2.LIZIZ);
        c18419073eLIZ2.d("ttlive_room_exit", StringBuilderCache.release(sb4));
        DataCenter dataCenter6 = this.d;
        if (dataCenter6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter6 = null;
        }
        ReplayDataContext replayDataContextVV2 = vV(dataCenter6);
        if (replayDataContextVV2 != null && (interfaceC1162204ZtDl1 = replayDataContextVV2.dl1()) != null) {
            interfaceC1162204ZtDl1.setValue(Integer.valueOf(OrientationUtils.LIZJ(1, true)));
        }
        if (getActivity() != null) {
            DataCenter dataCenter7 = this.d;
            if (dataCenter7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                dataCenter7 = null;
            }
            dataCenter7.lambda$put$1("data_has_change_screen_orientation", Boolean.TRUE);
        }
        if (Intrinsics.areEqual("source_for_share_request_landscape", source)) {
            DataCenter dataCenter8 = this.d;
            if (dataCenter8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            } else {
                dataCenter = dataCenter8;
            }
            dataCenter.lambda$put$1("data_pending_show_share_dialog", Boolean.TRUE);
        }
        C18359070w c18359070w2 = this.u;
        c18359070w2.LIZLLL = OrientationUtils.LIZJ(1, true);
        c18359070w2.LIZ();
    }

    @Override // X.InterfaceC1754406nD
    public final void Sg(final long j, final String str, final Bundle bundle, final String str2, final boolean z, boolean z2) {
        C1706706fW.LIZ().i("ttlive_room", "received JumpToOtherRoomEvent");
        C071I c071i = this.j;
        ReplayVideoEngine replayVideoEngine = null;
        if (c071i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i = null;
        }
        if (j == c071i.LIZIZ && !z2) {
            return;
        }
        C071I c071i2 = this.j;
        if (c071i2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i2 = null;
        }
        if (c071i2.LJII == ReplayRoomState.VIDEO_STARTED) {
            Runnable runnable = new Runnable(j, str, bundle, str2, z) { // from class: X.070z
                public CallbackRunnable _d_p;
                public final /* synthetic */ long b;
                public final /* synthetic */ String c;
                public final /* synthetic */ Bundle d;
                public final /* synthetic */ boolean e;

                {
                    this.e = z;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ReplayVideoEngine replayVideoEngine2 = this.a.h;
                    if (replayVideoEngine2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                        replayVideoEngine2 = null;
                    }
                    replayVideoEngine2.endVideo(EndReason.JUMP_TO_OTHER.INSTANCE);
                    this.a.BV(this.b, this.c, this.d, this.e);
                }
            };
            InterfaceC1774706qU interfaceC1774706qU = this.f;
            if (interfaceC1774706qU != null && interfaceC1774706qU.interceptClose(runnable)) {
                return;
            }
            runnable.run();
            return;
        }
        ReplayVideoEngine replayVideoEngine2 = this.h;
        if (replayVideoEngine2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
        } else {
            replayVideoEngine = replayVideoEngine2;
        }
        replayVideoEngine.endVideo(EndReason.JUMP_TO_OTHER.INSTANCE);
        BV(j, str, bundle, z);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.02Hh] */
    @Override // X.InterfaceC1754406nD
    public final void v0(Episode episode, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        String strLIZJ;
        String str7;
        String strValueOf;
        int i;
        String str8;
        String str9;
        VideoContext videoContext;
        String str10 = str3;
        String str11 = str5;
        String str12 = str4;
        if (TextUtils.isEmpty(AnonymousClass0701.LJIJ().LIZ())) {
            return;
        }
        C071I c071i = null;
        DataCenter dataCenter = null;
        if (!C1696306dq.LIZ().isLogin()) {
            DataCenter dataCenter2 = this.d;
            if (dataCenter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            } else {
                dataCenter = dataCenter2;
            }
            if (!((Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue()) {
                if (getContext() != null && (videoContext = VideoContext.getVideoContext(getContext())) != null) {
                    videoContext.exitFullScreen();
                }
                InterfaceC1818206xV interfaceC1818206xVLIZLLL = C1704906fE.LIZLLL();
                if (interfaceC1818206xVLIZLLL != null) {
                    interfaceC1818206xVLIZLLL.K0(1, 0, 0, "report", null);
                }
            }
            this.L.add(C1696306dq.LIZ().LIZLLL(getActivity(), null, null, null, null, null, 0).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(202), 179), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(203), 179)));
            return;
        }
        if (this.y == null) {
            this.y = new C1566705y2();
        }
        if (this.y != null) {
            final String strLIZ = AnonymousClass0701.LJIJ().LIZ();
            ?? r3 = new Object(strLIZ) { // from class: X.02Hh
                public final String LIZIZ;
                public final List<C2376871HuM> LIZ = new ArrayList();
                public final String LIZJ = "UTF-8";

                public final String toString() {
                    return LIZJ();
                }

                public final String LIZJ() {
                    if (((ArrayList) this.LIZ).isEmpty()) {
                        return this.LIZIZ;
                    }
                    String strLIZIZ = C603502Gw.LIZIZ(this.LIZ, this.LIZJ);
                    String str13 = this.LIZIZ;
                    if (str13 != null && str13.length() != 0) {
                        int iIndexOf = this.LIZIZ.indexOf(63);
                        if (iIndexOf >= 0) {
                            if (this.LIZIZ.indexOf(61, iIndexOf) > 0) {
                                int i2 = iIndexOf + 1;
                                String strSubstring = this.LIZIZ.substring(0, i2);
                                String strSubstring2 = this.LIZIZ.substring(i2);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(strSubstring);
                                sb.append(strLIZIZ);
                                sb.append("&");
                                sb.append(strSubstring2);
                                return StringBuilderCache.release(sb);
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(this.LIZIZ);
                            sb2.append("&");
                            sb2.append(strLIZIZ);
                            return StringBuilderCache.release(sb2);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(this.LIZIZ);
                        sb3.append("?");
                        sb3.append(strLIZIZ);
                        return StringBuilderCache.release(sb3);
                    }
                    return strLIZIZ;
                }

                {
                    this.LIZIZ = strLIZ;
                }

                public final void LIZIZ(String str13, String str14) {
                    ((ArrayList) this.LIZ).add(new C2376871HuM(str13, str14));
                }

                public final void LIZ(int i2, String str13) {
                    ((ArrayList) this.LIZ).add(new C2376871HuM(str13, String.valueOf(i2)));
                }
            };
            r3.LIZIZ("web_bg_color", "%2300000000");
            String str13 = "";
            if (str == null) {
                str7 = "";
            } else {
                str7 = str;
            }
            r3.LIZIZ("sec_target_anchor_id", str7);
            if (episode == null) {
                strValueOf = "";
                i = 0;
            } else {
                Map<String, String> mapLIZ = AnonymousClass0758.LIZ(episode).LIZ();
                strValueOf = String.valueOf(episode.getId());
                EpisodeMod episodeMod = episode.episodeMod;
                if (episodeMod != null) {
                    i = episodeMod.episodeStage;
                } else {
                    i = 0;
                }
                HashMap map = (HashMap) mapLIZ;
                for (Object obj : map.keySet()) {
                    Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                    String str14 = (String) obj;
                    if (!TextUtils.equals(str14, "vs_episode_stage")) {
                        String str15 = (String) map.get(str14);
                        if (str15 == null) {
                            str15 = "";
                        }
                        r3.LIZIZ(str14, str15);
                    }
                }
            }
            r3.LIZIZ("episode_id", strValueOf);
            r3.LIZ(i, "vs_episode_stage");
            if (str2 == null) {
                str8 = "";
            } else {
                str8 = str2;
            }
            r3.LIZIZ("user_id", str8);
            r3.LIZ(0, "is_full_page");
            if (str12 == null) {
                str12 = "";
            }
            r3.LIZIZ("target_audience_id", str12);
            if (str10 == null) {
                str10 = "";
            }
            r3.LIZIZ("sec_target_audience_id", str10);
            r3.LIZIZ("report_scene", "vs");
            if (str11 != null) {
                str13 = str11;
            }
            r3.LIZIZ("show_type", str13);
            if (TextUtils.isEmpty(str11)) {
                if (TextUtils.equals(str, str2)) {
                    str11 = "report_anchor";
                } else {
                    str11 = "report_user";
                }
            }
            r3.LIZIZ("report_type", str11);
            r3.LIZIZ("request_page", str6);
            if (!z) {
                str9 = "0";
            } else {
                str9 = ProfileManager.VERSION;
            }
            r3.LIZIZ("is_reported_user_authorized", str9);
            r3.LIZ(0, "anchor_ab_type");
            r3.LIZIZ("live_type", "video_live");
            r3.LIZIZ("livesdk_profile_hide_confirm", "0");
            strLIZJ = r3.LIZJ();
            Intrinsics.checkNotNullExpressionValue(strLIZJ, "build(...)");
        } else {
            strLIZJ = null;
        }
        C071I c071i2 = this.j;
        if (c071i2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            c071i2 = null;
        }
        if (OrientationUtils.LJ(c071i2.LJIILL)) {
            this.f6313t = strLIZJ;
            VideoContext.getVideoContext(getContext()).exitFullScreen();
            C18419073e c18419073eLIZ = C1706706fW.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ReportAnchorEvent cause to hide interaction; id");
            C071I c071i3 = this.j;
            if (c071i3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoSession");
            } else {
                c071i = c071i3;
            }
            sb.append(c071i.LIZIZ);
            c18419073eLIZ.d("ttlive_room_exit", StringBuilderCache.release(sb));
            K0(1, 0, 0, "report", null);
            return;
        }
        GV(strLIZJ);
    }
}
