package com.bytedance.android.livesdk.chatroom.replay.element;

import X.AbstractC1711206gF;
import X.AnonymousClass0701;
import X.AnonymousClass0711;
import X.AnonymousClass0726;
import X.AnonymousClass0736;
import X.AnonymousClass0758;
import X.C06Y0;
import X.C071I;
import X.C071T;
import X.C072A;
import X.C072C;
import X.C072D;
import X.C073D;
import X.C1634230sWI;
import X.C1704306f8;
import X.C1704406f9;
import X.C1706706fW;
import X.C1706906fY;
import X.C1711706gK;
import X.C1721806hx;
import X.C1739306km;
import X.C1739906ks;
import X.C1754106nA;
import X.C1810106wC;
import X.C18367071e;
import X.C18372071j;
import X.C18385071w;
import X.C18419073e;
import X.C18444074d;
import X.C1HSV;
import X.C1HSX;
import X.C2350681GtD;
import X.C2350701GtF;
import X.C2362191HSc;
import X.C847640X6x;
import X.C907870Zck;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1679306b6;
import X.InterfaceC1702506eq;
import X.InterfaceC1705406fJ;
import X.InterfaceC1711406gH;
import X.InterfaceC1725006iT;
import X.InterfaceC1730406jL;
import X.InterfaceC1740106ku;
import X.InterfaceC18388071z;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.chatroom.replay.element.ReplayPlayerWidget;
import com.bytedance.android.livesdk.chatroom.replay.floatwindow.ReplayFloatWindowManager;
import com.bytedance.android.livesdk.chatroom.replay.ui.ReplayResolutionChangeAnimHolder;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayABSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayConfigSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.player.ReplayPlayerScene;
import com.bytedance.android.livesdk.chatroom.vs_base.session.video.ReplayVideoMetrics;
import com.bytedance.android.livesdk.chatroom.vs_base.toolbar.widget.ReplayScheduleCloseTimeManager;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayOrientationControlUIState;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayStatusBarUIState;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.log.model.ReplayEpisodeLog;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.mediaview.LayerHostMediaLayout;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.Error;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class ReplayPlayerWidget extends AnonymousClass0711 implements InterfaceC1679306b6 {
    public final C071I a;
    public final InterfaceC18388071z b;
    public final SimpleMediaView c;
    public ViewGroup d;
    public ViewGroup e;
    public int f;
    public Disposable g;
    public Disposable h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f6295m;
    public int n;
    public String o;
    public int p;
    public boolean q;
    public final Lazy r;
    public ReplayResolutionChangeAnimHolder s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6296t;
    public final C18385071w u;
    public boolean v;
    public final C072A w;
    public AObjectS143S0100000_3 x;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d43a3;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // X.AnonymousClass0711, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C071I zh() {
        return this.a;
    }

    @Override // X.InterfaceC1679306b6
    public final int currentWatchDuration() {
        TTVideoEngine videoEngine;
        SimpleMediaView simpleMediaView = this.c;
        if (simpleMediaView != null && (videoEngine = simpleMediaView.getVideoEngine()) != null) {
            return videoEngine.getWatchedDuration();
        }
        return 0;
    }

    @Override // X.AnonymousClass0711
    public final void n4() {
        if (this.s == null) {
            ViewGroup viewGroup = this.containerView;
            if (viewGroup == null) {
                return;
            } else {
                this.s = new ReplayResolutionChangeAnimHolder(viewGroup, this.dataCenter);
            }
        }
        ReplayResolutionChangeAnimHolder replayResolutionChangeAnimHolder = this.s;
        if (replayResolutionChangeAnimHolder != null) {
            replayResolutionChangeAnimHolder.LIZ();
        }
    }

    @Override // X.InterfaceC1679306b6
    public final int z() {
        VideoStateInquirer videoStateInquirer;
        VideoContext videoContext = VideoContext.getVideoContext(this.context);
        if (videoContext != null && (videoStateInquirer = videoContext.getVideoStateInquirer()) != null) {
            return videoStateInquirer.getCurrentPosition();
        }
        return this.l;
    }

    @Override // X.AnonymousClass0711
    public final int Jg() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtKl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtKl12;
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ == null || (interfaceC1162204ZtKl12 = replayDataContextLIZIZ.kl1()) == null || interfaceC1162204ZtKl12.getValue().intValue() < 0) {
            Hh();
        }
        if (replayDataContextLIZIZ == null || (interfaceC1162204ZtKl1 = replayDataContextLIZIZ.kl1()) == null) {
            return -1;
        }
        return interfaceC1162204ZtKl1.getValue().intValue();
    }

    @Override // X.AnonymousClass0711
    public final void Kg() {
        boolean zIsPaused = VideoContext.getVideoContext(this.context).isPaused();
        this.v = zIsPaused;
        if (!zIsPaused && Intrinsics.areEqual(this.a.LJIIIZ.LJII.getValue(), Boolean.TRUE) && !C1704306f8.LIZIZ(this.context)) {
            VideoContext.getVideoContext(this.context).pause();
        }
        this.a.LJIIIZ.LJJIFFI.setValue(Boolean.FALSE);
    }

    public final void Kh() {
        if (this.context == null || this.dataCenter == null) {
            return;
        }
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        C1739906ks c1739906ks = (C1739906ks) ReplayRoomFragmentScopeUtil.LIZ(C1739906ks.class);
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        VideoViewParams videoViewParamsLJIJJ = c1739906ks.LJIJJ(context, dataCenter);
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("live_render_view_params", videoViewParamsLJIJJ);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        Function1<? super ReplayVideoMetrics.Behavior, Unit> function1 = this.a.LJIIIZ.LJJIII;
        if (function1 != null) {
            function1.invoke(ReplayVideoMetrics.Behavior.BACKGROUND);
        }
        if (C1704306f8.LIZIZ(this.context)) {
            this.i = true;
            this.b.LIZLLL(this.u);
        }
    }

    public final void vh() {
        LayerHostMediaLayout layerHostMediaLayout;
        ViewParent parent = this.c.getParent();
        ViewGroup viewGroup = this.d;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaViewContainer");
            viewGroup = null;
        }
        if (parent != viewGroup && (layerHostMediaLayout = this.c.getLayerHostMediaLayout()) != null) {
            layerHostMediaLayout.LIZIZ(new Runnable() { // from class: X.0722
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final ReplayPlayerWidget replayPlayerWidget = this.a;
                    TimonTransmit.android_view_View_post(replayPlayerWidget.c, new Runnable() { // from class: X.0720
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            View viewFindViewById;
                            ViewGroup viewGroup2;
                            View viewFindViewById2;
                            ViewGroup viewGroup3;
                            Activity activity;
                            Activity activity2;
                            ViewParent parent2 = replayPlayerWidget.c.getParent();
                            ViewGroup viewGroup4 = replayPlayerWidget.d;
                            ViewGroup viewGroup5 = null;
                            if (viewGroup4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mediaViewContainer");
                                viewGroup4 = null;
                            }
                            if (parent2 == viewGroup4) {
                                return;
                            }
                            if (PadConfigUtils.LIZJ()) {
                                Context context = replayPlayerWidget.context;
                                if ((context instanceof Activity) && (activity2 = (Activity) context) != null) {
                                    viewFindViewById = activity2.findViewById(R.id._4lf_res_0x7f0ac676);
                                } else {
                                    viewFindViewById = null;
                                }
                                View view = replayPlayerWidget.contentView;
                                if (view instanceof ViewGroup) {
                                    viewGroup2 = (ViewGroup) view;
                                } else {
                                    viewGroup2 = null;
                                }
                                ReplayPlayerWidget.Eh(viewFindViewById, viewGroup2);
                                Context context2 = replayPlayerWidget.context;
                                if ((context2 instanceof Activity) && (activity = (Activity) context2) != null) {
                                    viewFindViewById2 = activity.findViewById(R.id._4lg_res_0x7f0ac677);
                                } else {
                                    viewFindViewById2 = null;
                                }
                                View view2 = replayPlayerWidget.contentView;
                                if (view2 instanceof ViewGroup) {
                                    viewGroup3 = (ViewGroup) view2;
                                } else {
                                    viewGroup3 = null;
                                }
                                ReplayPlayerWidget.Eh(viewFindViewById2, viewGroup3);
                            }
                            ReplayPlayerWidget replayPlayerWidget2 = replayPlayerWidget;
                            SimpleMediaView simpleMediaView = replayPlayerWidget2.c;
                            ViewGroup viewGroup6 = replayPlayerWidget2.d;
                            if (viewGroup6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mediaViewContainer");
                            } else {
                                viewGroup5 = viewGroup6;
                            }
                            ReplayPlayerWidget.Eh(simpleMediaView, viewGroup5);
                            VideoContext.sSurfaceViewDismissCoverInterval = 100;
                            VideoContext videoContext = VideoContext.getVideoContext(replayPlayerWidget.context);
                            if (videoContext != null) {
                                videoContext.dismissSurfaceCoverFrameIfUseSurfaceView(true);
                            }
                        }
                    });
                }
            });
        }
    }

    public final void wh() {
        if (this.context != null && this.dataCenter != null) {
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            C1739906ks c1739906ks = (C1739906ks) ReplayRoomFragmentScopeUtil.LIZ(C1739906ks.class);
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            VideoViewParams videoViewParamsLJIJJ = c1739906ks.LJIJJ(context, dataCenter);
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null) {
                dataCenter2.lambda$put$1("live_render_view_params", videoViewParamsLJIJJ);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, com.bytedance.android.livesdk.log.model.ReplayEpisodeLog] */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.bytedance.android.livesdk.log.model.ReplayEpisodeLog] */
    public final void Bh() {
        Map<String, String> map;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Episode episode = this.a.LJIIJJI;
            if (episode != null) {
                objectRef.element = AnonymousClass0758.LIZ(episode);
            }
            if (objectRef.element == 0) {
                ?? replayEpisodeLog = new ReplayEpisodeLog();
                String strValueOf = String.valueOf(this.a.LIZIZ);
                Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                replayEpisodeLog.LIZIZ = strValueOf;
                objectRef.element = replayEpisodeLog;
            }
            ReplayEpisodeLog replayEpisodeLog2 = (ReplayEpisodeLog) objectRef.element;
            if (replayEpisodeLog2 != null) {
                map = replayEpisodeLog2.LIZ();
            } else {
                map = new HashMap<>();
            }
            Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(map);
            mutableMap.put("is_preview", "0");
            C1721806hx.LIZ(dataCenter).LIZLLL("start_play", mutableMap, IRoom.class);
        }
    }

    public final void Fh() {
        InterfaceC1162704Zy<InterfaceC1705406fJ> interfaceC1162704ZyHl1;
        InterfaceC1705406fJ value;
        this.a.LJIILLIIL = false;
        this.c.setAsyncRelease(true);
        this.b.release();
        this.o = null;
        NextLiveData<Boolean> nextLiveData = this.a.LJIIIZ.LIZIZ;
        Boolean bool = Boolean.FALSE;
        nextLiveData.setValue(bool);
        setValue(new Pair(bool, 0L));
        this.a.LJIIIZ.LJJII.setValue(new Pair<>(bool, 0L));
        C071I c071i = this.a;
        c071i.LJIJI = false;
        c071i.LJIJJ = false;
        this.b.LIZLLL(this.u);
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162704ZyHl1 = replayDataContextLIZIZ.hl1()) != null && (value = interfaceC1162704ZyHl1.getValue()) != null) {
            value.release();
        }
    }

    public final void Mh() {
        int iLJFF = this.f6295m;
        if (iLJFF < 0) {
            iLJFF = C847640X6x.LJFF();
        }
        int i = this.n;
        if (i < 0) {
            C847640X6x.LJFF();
            i = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateVideoSize width:");
        sb.append(iLJFF);
        sb.append(" height:");
        sb.append(i);
        ALogger.d("pad_opt", StringBuilderCache.release(sb));
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        C1711706gK c1711706gK = (C1711706gK) ReplayRoomFragmentScopeUtil.LIZ(C1711706gK.class);
        Integer numValueOf = Integer.valueOf(iLJFF);
        Integer numValueOf2 = Integer.valueOf(i);
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        ConstraintLayout.LayoutParams layoutParamsLJIILL = c1711706gK.LJIILL(context, numValueOf, numValueOf2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateVideoSize width:");
        sb2.append(((ViewGroup.MarginLayoutParams) layoutParamsLJIILL).width);
        sb2.append(" height:");
        sb2.append(((ViewGroup.MarginLayoutParams) layoutParamsLJIILL).height);
        ALogger.d("pad_opt", StringBuilderCache.release(sb2));
        Jh(layoutParamsLJIILL);
        Ih(((ViewGroup.MarginLayoutParams) layoutParamsLJIILL).width, ((ViewGroup.MarginLayoutParams) layoutParamsLJIILL).height);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        C1HSV textureContainer;
        DataCenter dataCenter;
        Episode episodeLIZ;
        super.onResume();
        this.c.setMute(false);
        wh();
        if (this.i && (C1704306f8.LIZIZ < 0 || ((dataCenter = this.dataCenter) != null && (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter)) != null && C1704306f8.LIZIZ == episodeLIZ.getId()))) {
            this.i = false;
            this.b.LIZJ(this.u);
        }
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1810106wC.class);
        LayerHostMediaLayout layerHostMediaLayout = this.c.getLayerHostMediaLayout();
        abstractC1711206gFLIZ.getClass();
        if (layerHostMediaLayout != null) {
            textureContainer = layerHostMediaLayout.getTextureContainer();
        } else {
            textureContainer = null;
        }
        if (!(textureContainer instanceof C2350701GtF) && (textureContainer instanceof C2350681GtD)) {
            ((C2350681GtD) textureContainer).getVideoContainer();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        HSImageView hSImageView;
        ViewGroup viewGroup;
        InterfaceC1730406jL interfaceC1730406jLLIZ = C1754106nA.LIZ(this.dataCenter, null);
        if (interfaceC1730406jLLIZ != null) {
            interfaceC1730406jLLIZ.LIZ();
        }
        Function1<? super ReplayVideoMetrics.Behavior, Unit> function1 = this.a.LJIIIZ.LJJIII;
        if (function1 != null) {
            function1.invoke(ReplayVideoMetrics.Behavior.RESET);
        }
        Fh();
        ReplayResolutionChangeAnimHolder replayResolutionChangeAnimHolder = this.s;
        if (replayResolutionChangeAnimHolder != null && (hSImageView = replayResolutionChangeAnimHolder.LIZJ) != null) {
            ViewParent parent = hSImageView.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, hSImageView);
            }
        }
        this.q = false;
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.h;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        VideoContext.getVideoContext(this.context).unregisterLifeCycleVideoHandler(getLifecycle());
    }

    public final void Ah() {
        float fFloatValue;
        DataCenter dataCenter;
        Object obj;
        InterfaceC1162204Zt<Float> interfaceC1162204ZtQl1;
        Integer num;
        InterfaceC1162204Zt<Float> interfaceC1162204ZtQl12;
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            ReplayDataContext.Q.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter2);
            float fFloatValue2 = 0.0f;
            if (replayDataContextLIZIZ != null && (interfaceC1162204ZtQl12 = replayDataContextLIZIZ.ql1()) != null) {
                fFloatValue = interfaceC1162204ZtQl12.getValue().floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            if (fFloatValue != 1.0f && ((dataCenter = this.dataCenter) == null || (num = (Integer) dataCenter.get("video_start_seek_record", (String) (-1))) == null || num.intValue() != -1)) {
                C1721806hx c1721806hxLIZ = C1721806hx.LIZ(this.dataCenter);
                Pair[] pairArr = new Pair[4];
                DataCenter dataCenter3 = this.dataCenter;
                if (dataCenter3 != null) {
                    obj = dataCenter3.get("video_start_seek_record", (String) (-1));
                } else {
                    obj = null;
                }
                pairArr[0] = TuplesKt.to("vs_start_watch_record", String.valueOf(obj));
                long jCurrentTimeMillis = System.currentTimeMillis();
                Object obj2 = this.dataCenter.get("video_start_seek_ts", (String) (-1L));
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                pairArr[1] = TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis - ((Number) obj2).longValue()));
                pairArr[2] = TuplesKt.to("vs_exit_watch_record", String.valueOf(z()));
                ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(this.dataCenter);
                if (replayDataContextLIZIZ2 != null && (interfaceC1162204ZtQl1 = replayDataContextLIZIZ2.ql1()) != null) {
                    fFloatValue2 = interfaceC1162204ZtQl1.getValue().floatValue();
                }
                pairArr[3] = TuplesKt.to("vs_play_speed_type", String.valueOf(fFloatValue2));
                c1721806hxLIZ.LIZLLL("play_speed_time", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
            }
        }
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null) {
            dataCenter4.lambda$put$1("video_start_seek_record", -1);
        }
        DataCenter dataCenter5 = this.dataCenter;
        if (dataCenter5 != null) {
            dataCenter5.lambda$put$1("video_start_seek_ts", -1L);
        }
    }

    public final void Hh() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtKl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtKl12;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtKl13;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtKl14;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtKl15;
        this.f = this.b.LJI().LJ().LIZIZ;
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (this.a.LJIILLIIL) {
            if (replayDataContextLIZIZ != null && (interfaceC1162204ZtKl15 = replayDataContextLIZIZ.kl1()) != null) {
                interfaceC1162204ZtKl15.setValue(4);
                return;
            }
            return;
        }
        int i = this.f;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return;
                        }
                    } else {
                        if (replayDataContextLIZIZ == null || (interfaceC1162204ZtKl14 = replayDataContextLIZIZ.kl1()) == null) {
                            return;
                        }
                        interfaceC1162204ZtKl14.setValue(2);
                        return;
                    }
                } else {
                    if (replayDataContextLIZIZ == null || (interfaceC1162204ZtKl13 = replayDataContextLIZIZ.kl1()) == null) {
                        return;
                    }
                    interfaceC1162204ZtKl13.setValue(1);
                    return;
                }
            }
            if (replayDataContextLIZIZ == null || (interfaceC1162204ZtKl12 = replayDataContextLIZIZ.kl1()) == null) {
                return;
            }
            interfaceC1162204ZtKl12.setValue(3);
            return;
        }
        if (replayDataContextLIZIZ == null || (interfaceC1162204ZtKl1 = replayDataContextLIZIZ.kl1()) == null) {
            return;
        }
        interfaceC1162204ZtKl1.setValue(0);
    }

    @Override // X.AnonymousClass0711
    public final void Lg() {
        VideoContext videoContext;
        DataCenter dataCenter;
        Episode episodeLIZ;
        ViewGroup viewGroup;
        SimpleMediaView simpleMediaView = this.c;
        if (C1704306f8.LIZIZ(this.context) && simpleMediaView.getParent() != null) {
            if (this.b.getScene() == ReplayPlayerScene.PRE_PLAY) {
                vh();
            } else {
                ViewParent parent = simpleMediaView.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, simpleMediaView);
                }
                ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.ycg)).addView(simpleMediaView);
            }
        }
        if (ReplayScheduleCloseTimeManager.LIZIZ) {
            return;
        }
        if (!this.v && (((videoContext = VideoContext.getVideoContext(this.context)) == null || !videoContext.isShouldPlay()) && this.context != null)) {
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            ReplayOrientationControlUIState replayOrientationControlUIState = (ReplayOrientationControlUIState) ReplayRoomFragmentScopeUtil.LIZ(ReplayOrientationControlUIState.class);
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            replayOrientationControlUIState.LJIILL(context);
            if ((!VideoContext.getVideoContext(this.context).isReleased() && Intrinsics.areEqual(this.a.LJIIIZ.LJII.getValue(), Boolean.TRUE) && !C1704306f8.LIZIZ(this.context)) || (dataCenter = this.dataCenter) == null || (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter)) == null || C1704306f8.LIZIZ != episodeLIZ.getId()) {
                VideoContext.getVideoContext(this.context).play();
            }
        }
        this.a.LJIIIZ.LJJIFFI.setValue(Boolean.TRUE);
    }

    public final void Dh() {
        Boolean value;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtTl1;
        Context context;
        Activity activity;
        ReplayFloatWindowManager replayFloatWindowManagerLIZIZ;
        ReplayFloatWindowManager replayFloatWindowManagerLIZIZ2;
        ReplayDataContext replayDataContextLIZIZ;
        InterfaceC1702506eq interfaceC1702506eq;
        InterfaceC1702506eq interfaceC1702506eq2;
        LayerHostMediaLayout layerHostMediaLayout;
        boolean z;
        InterfaceC1162704Zy<VideoResolutionItem> interfaceC1162704ZyPl1;
        String string;
        Resolution resolution;
        VideoContext videoContext = VideoContext.getVideoContext(this.context);
        this.b.LIZJ(this.u);
        this.b.LJIIJ();
        this.b.LJIIIZ();
        if (this.a.LJIILLIIL) {
            this.c.bringToFront();
            C2362191HSc c2362191HSc = C072D.LIZ;
            C072D.LIZ = null;
            if (c2362191HSc != null) {
                Lh(c2362191HSc.LJIIIIZZ, c2362191HSc.LJIIIZ, Boolean.TRUE);
            }
        }
        this.b.LJI().LIZ();
        this.o = this.b.LJI().LIZJ();
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ2 != null && (interfaceC1162704ZyPl1 = replayDataContextLIZIZ2.pl1()) != null) {
            PlaySettings playSettings = this.b.getPlayEntity().getPlaySettings();
            if (playSettings == null || (resolution = playSettings.getResolution()) == null || (string = resolution.toString(VideoRef.TYPE_VIDEO)) == null) {
                string = "";
            }
            interfaceC1162704ZyPl1.setValue(C907870Zck.LIZIZ(string));
        }
        Hh();
        PlaySettings playSettings2 = this.b.getPlayEntity().getPlaySettings();
        if (playSettings2 != null) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode = AnonymousClass0701.LIZIZ().castScreenMode(this.dataCenter);
            if (interfaceC1162204ZtCastScreenMode != null && interfaceC1162204ZtCastScreenMode.getValue().booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            playSettings2.setMute(z);
        }
        if (this.b.LJ()) {
            this.a.LJIJJLI = this.o;
        }
        this.k = this.b.LJIIIIZZ();
        this.a.LJIIZILJ = this.b.LJIIIIZZ();
        View view = this.contentView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        videoContext.setFullScreenRoot((ViewGroup) view);
        Context context2 = this.context;
        if (context2 != null) {
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            ((ReplayOrientationControlUIState) ReplayRoomFragmentScopeUtil.LIZ(ReplayOrientationControlUIState.class)).LJIILL(context2);
        }
        if (!this.a.LJIILLIIL) {
            TTVideoEngine videoEngine = this.c.getVideoEngine();
            if (videoEngine != null) {
                videoEngine.setTag("vs_long_video");
            }
            TTVideoEngine videoEngine2 = this.c.getVideoEngine();
            if (videoEngine2 != null) {
                videoEngine2.setSubTag("vs_video_enter");
            }
        }
        VideoContext videoContext2 = VideoContext.getVideoContext(this.context);
        if (videoContext2 != null && (layerHostMediaLayout = videoContext2.getLayerHostMediaLayout()) != null) {
            value = Boolean.valueOf(layerHostMediaLayout.isUseSurfaceView());
        } else {
            value = ReplayABSettingKeys.LIVE_REPLAY_PLAYER_USE_SURFACEVIEW.getValue();
        }
        if (this.k && !Intrinsics.areEqual(value, Boolean.TRUE) && (replayDataContextLIZIZ = C1704406f9.LIZIZ(this.dataCenter)) != null && (interfaceC1702506eq = (InterfaceC1702506eq) replayDataContextLIZIZ.d.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[2])) != null && ((Boolean) interfaceC1702506eq.getValue()).booleanValue()) {
            TimonTransmit.android_view_View_post(this.c, new Runnable() { // from class: X.0723
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b.LJFF();
                }
            });
            ReplayDataContext replayDataContextLIZIZ3 = C1704406f9.LIZIZ(this.dataCenter);
            if (replayDataContextLIZIZ3 != null && (interfaceC1702506eq2 = (InterfaceC1702506eq) replayDataContextLIZIZ3.d.LIZ(replayDataContextLIZIZ3, ReplayDataContext.R[2])) != null) {
                interfaceC1702506eq2.LIZLLL(Boolean.FALSE);
            }
        } else {
            this.b.LJFF();
        }
        this.k = false;
        this.c.setLoop(false);
        this.c.setReleaseEngineEnabled(true);
        TimonTransmit.android_view_View_post(this.c, new Runnable() { // from class: X.0727
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.Kh();
            }
        });
        InterfaceC1725006iT interfaceC1725006iT = (InterfaceC1725006iT) this.r.getValue();
        if (interfaceC1725006iT != null && (replayFloatWindowManagerLIZIZ2 = interfaceC1725006iT.LIZIZ()) != null) {
            replayFloatWindowManagerLIZIZ2.LIZJ = this.c;
        }
        InterfaceC1725006iT interfaceC1725006iT2 = (InterfaceC1725006iT) this.r.getValue();
        if (interfaceC1725006iT2 != null && (replayFloatWindowManagerLIZIZ = interfaceC1725006iT2.LIZIZ()) != null) {
            replayFloatWindowManagerLIZIZ.LIZLLL = Long.valueOf(this.a.LIZIZ);
        }
        Context context3 = this.context;
        if (context3 != null) {
            ReplayFragmentScope replayFragmentScope2 = ReplayRoomFragmentScopeUtil.LIZ;
            ((ReplayOrientationControlUIState) ReplayRoomFragmentScopeUtil.LIZ(ReplayOrientationControlUIState.class)).LJIILL(context3);
        }
        ReplayDataContext replayDataContextLIZIZ4 = C1704406f9.LIZIZ(this.dataCenter);
        if (replayDataContextLIZIZ4 != null && (interfaceC1162204ZtTl1 = replayDataContextLIZIZ4.tl1()) != null && interfaceC1162204ZtTl1.getValue().booleanValue() && this.a.LJIILL == 0 && (context = this.context) != null) {
            ReplayFragmentScope replayFragmentScope3 = ReplayRoomFragmentScopeUtil.LIZ;
            AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(ReplayOrientationControlUIState.class);
            abstractC1711206gFLIZ.getClass();
            if (!CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 8}).contains(Integer.valueOf(OrientationUtils.LIZ())) && !abstractC1711206gFLIZ.LJIIL()) {
                InterfaceC1711406gH interfaceC1711406gHLIZIZ = ReplayRoomFragmentScopeUtil.LIZIZ();
                if (interfaceC1711406gHLIZIZ != null) {
                    interfaceC1711406gHLIZIZ.LJIIIIZZ(true);
                }
                if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity, 0);
                }
            }
        }
    }

    public final void Ch(boolean z) {
        String str;
        C1721806hx c1721806hxLIZ = C1721806hx.LIZ(this.dataCenter);
        if (z) {
            str = "pause";
        } else {
            str = "play";
        }
        c1721806hxLIZ.LIZLLL("livesdk_replay_video_pause", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_type", str)), new Object[0]);
    }

    public final void Jh(ViewGroup.LayoutParams layoutParams) {
        InterfaceC1162704Zy<ViewGroup.LayoutParams> interfaceC1162704ZyOl1;
        ViewGroup viewGroup = this.d;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaViewContainer");
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162704ZyOl1 = replayDataContextLIZIZ.ol1()) != null) {
            interfaceC1162704ZyOl1.setValue(layoutParams);
        }
    }

    @Override // X.AnonymousClass0711
    public final void th(C1706906fY c1706906fY) {
        if (c1706906fY.LIZ != null) {
            Fh();
            Disposable disposable = this.g;
            if (disposable != null) {
                disposable.dispose();
            }
            InterfaceC18388071z interfaceC18388071z = this.b;
            C071I c071i = this.a;
            interfaceC18388071z.LIZIZ(new AnonymousClass0726(c071i.LIZIZ, c071i));
            this.a.LJIIIZ.LJIIIZ.setValue(Boolean.TRUE);
            Dh();
        }
    }

    public final void uh(Configuration configuration) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLJIIZILJ;
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1711706gK.class);
        boolean z = this.q;
        boolean z2 = true;
        if (!abstractC1711206gFLIZ.LIZJ() && !abstractC1711206gFLIZ.LJIIL() && !z && this.dataCenter != null) {
            ViewGroup viewGroup = this.d;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaViewContainer");
                viewGroup = null;
            }
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                if (configuration == null) {
                    ReplayStatusBarUIState replayStatusBarUIState = (ReplayStatusBarUIState) ReplayRoomFragmentScopeUtil.LIZ(ReplayStatusBarUIState.class);
                    Context context = this.context;
                    DataCenter dataCenter = this.dataCenter;
                    Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                    iLJIIZILJ = replayStatusBarUIState.LJIIZILJ(context, dataCenter, replayStatusBarUIState.LJ());
                } else {
                    ReplayStatusBarUIState replayStatusBarUIState2 = (ReplayStatusBarUIState) ReplayRoomFragmentScopeUtil.LIZ(ReplayStatusBarUIState.class);
                    Context context2 = this.context;
                    DataCenter dataCenter2 = this.dataCenter;
                    Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
                    if (configuration.orientation != 2) {
                        z2 = false;
                    }
                    iLJIIZILJ = replayStatusBarUIState2.LJIIZILJ(context2, dataCenter2, z2);
                }
                marginLayoutParams.topMargin += iLJIIZILJ;
                Jh(marginLayoutParams);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.071w] */
    public ReplayPlayerWidget(C071I session) {
        InterfaceC18388071z anonymousClass0736;
        Intrinsics.checkNotNullParameter(session, "session");
        this.a = session;
        long j = session.LIZIZ;
        ConcurrentHashMap<Long, WeakReference<InterfaceC18388071z>> concurrentHashMap = C18372071j.LIZIZ;
        WeakReference<InterfaceC18388071z> weakReference = concurrentHashMap.get(Long.valueOf(j));
        if (weakReference != null && (anonymousClass0736 = weakReference.get()) != null && anonymousClass0736.LJI().id() == j) {
            if (anonymousClass0736.getScene() == ReplayPlayerScene.PRE_PLAY) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("retrieve pre play player to video player widget, episode_id = ");
                sb.append(j);
                C072C.LIZ(StringBuilderCache.release(sb));
            } else {
                concurrentHashMap.remove(Long.valueOf(j));
                anonymousClass0736.release();
                anonymousClass0736 = new AnonymousClass0736(session.LIZ, new AnonymousClass0726(j, session));
                concurrentHashMap.put(Long.valueOf(j), new WeakReference<>(anonymousClass0736));
            }
        } else {
            anonymousClass0736 = new AnonymousClass0736(session.LIZ, new AnonymousClass0726(j, session));
            concurrentHashMap.put(Long.valueOf(j), new WeakReference<>(anonymousClass0736));
        }
        this.b = anonymousClass0736;
        this.c = anonymousClass0736.LIZ();
        this.f6295m = -1;
        this.n = -1;
        this.p = 1;
        this.r = C18444074d.LIZ(AFLambdaS299S0000000_3.get$arr$(112));
        this.u = new C1HSX() { // from class: X.071w
            @Override // X.C1HSX
            public final void LJII(long j2) {
                this.a.zh().LJIIIZ.LJJII.setValue(new Pair<>(Boolean.TRUE, Long.valueOf(j2)));
                this.a.Bh();
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onUpdateVideoSize(VideoInfo videoInfo) {
                super.onUpdateVideoSize(videoInfo);
                if (videoInfo != null) {
                    videoInfo.getValueInt(1);
                    videoInfo.getValueInt(2);
                    ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
                    C1739906ks c1739906ks = (C1739906ks) ReplayRoomFragmentScopeUtil.LIZ(C1739906ks.class);
                    ReplayPlayerWidget replayPlayerWidget = this.a;
                    c1739906ks.LJIJI(replayPlayerWidget.c, replayPlayerWidget.context, false);
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoCompleted(videoStateInquirer, playEntity);
                this.a.zh().LJIIIZ.LJIILJJIL.setValue(Boolean.TRUE);
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoReleased(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoReleased(videoStateInquirer, playEntity);
                DataCenter dataCenter = this.a.dataCenter;
                if (dataCenter == null || !Intrinsics.areEqual(dataCenter.get("cmd_video_pause", (String) Boolean.FALSE), Boolean.TRUE)) {
                    this.a.Ah();
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPreRelease(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                VideoModel videoModel;
                String videoRefStr;
                super.onVideoPreRelease(videoStateInquirer, playEntity);
                if (videoStateInquirer != null && (videoModel = videoStateInquirer.getVideoModel()) != null && (videoRefStr = videoModel.getVideoRefStr(2)) != null) {
                    ConcurrentHashMap<String, C072E> concurrentHashMap2 = C072B.LIZ;
                    if (concurrentHashMap2.contains(videoRefStr)) {
                        concurrentHashMap2.remove(videoRefStr);
                        TTVideoEngine.cancelPreloadTaskByVideoId(videoRefStr);
                    }
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoPause(videoStateInquirer, playEntity);
                this.a.zh().LJIIIZ.LJFF.setValue(Boolean.FALSE);
                this.a.zh().LJIIIZ.LJIIJ.setValue(2);
                this.a.Ch(true);
                ReplayPlayerWidget replayPlayerWidget = this.a;
                replayPlayerWidget.f6296t = true;
                replayPlayerWidget.Ah();
                DataCenter dataCenter = this.a.dataCenter;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("cmd_video_pause", Boolean.TRUE);
                }
                DataCenter dataCenter2 = this.a.dataCenter;
                if (dataCenter2 != null) {
                    dataCenter2.lambda$put$1("video_play_time", null);
                }
                DataCenter dataCenter3 = this.a.dataCenter;
                if (dataCenter3 != null) {
                    dataCenter3.lambda$put$1("video_start_seek_ts", -1L);
                }
                DataCenter dataCenter4 = this.a.dataCenter;
                if (dataCenter4 != null) {
                    dataCenter4.lambda$put$1("video_play_record", null);
                }
                DataCenter dataCenter5 = this.a.dataCenter;
                if (dataCenter5 != null) {
                    dataCenter5.lambda$put$1("video_start_seek_record", -1);
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onError(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Error error) {
                String str;
                Integer numValueOf;
                String str2;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
                C1704406f9 c1704406f9 = ReplayDataContext.Q;
                DataCenter dataCenter = this.a.dataCenter;
                c1704406f9.getClass();
                ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
                if (replayDataContextLIZIZ != null && (interfaceC1162204ZtAl1 = replayDataContextLIZIZ.al1()) != null && interfaceC1162204ZtAl1.getValue().booleanValue()) {
                    str = "enter";
                } else {
                    str = "switch";
                }
                long j2 = this.a.zh().LIZIZ;
                DataCenter dataCenter2 = this.a.dataCenter;
                if (error != null) {
                    numValueOf = Integer.valueOf(error.code);
                } else {
                    numValueOf = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(this.a.zh().LJIIIZ.LIZIZ.getValue(), Boolean.TRUE);
                Pair[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("play_scene", str);
                pairArr[1] = TuplesKt.to("error_code", String.valueOf(numValueOf));
                pairArr[2] = TuplesKt.to("replay_episode_id", String.valueOf(j2));
                if (zAreEqual) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                pairArr[3] = TuplesKt.to("after_first_frame", str2);
                Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                if (dataCenter2 != null) {
                    C1721806hx.LIZ(dataCenter2).LJ("livesdk_replay_video_play_fail", mapMutableMapOf, new Object[0]);
                } else {
                    C1721806hx.LIZIZ.LJ("livesdk_replay_video_play_fail", mapMutableMapOf, new Object[0]);
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onRenderSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
                ReplayPlayerWidget replayPlayerWidget;
                DataCenter dataCenter;
                DataCenter dataCenter2;
                Object objValueOf;
                ReplayPlayerWidget replayPlayerWidget2;
                DataCenter dataCenter3;
                Integer num;
                InterfaceC1162204Zt<Integer> interfaceC1162204ZtUl1;
                ReplayPlayerWidget replayPlayerWidget3;
                DataCenter dataCenter4;
                DataCenter dataCenter5;
                Long l;
                DataCenter dataCenter6;
                InterfaceC1162204Zt<Float> interfaceC1162204ZtQl1;
                super.onRenderSeekComplete(videoStateInquirer, playEntity, z);
                ReplayPlayerWidget replayPlayerWidget4 = this.a;
                if (!replayPlayerWidget4.j) {
                    replayPlayerWidget4.Ah();
                    C1704406f9 c1704406f9 = ReplayDataContext.Q;
                    DataCenter dataCenter7 = this.a.dataCenter;
                    c1704406f9.getClass();
                    ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter7);
                    DataCenter dataCenter8 = this.a.dataCenter;
                    if (dataCenter8 != null) {
                        dataCenter8.lambda$put$1("cmd_video_seek_complete", Boolean.TRUE);
                    }
                    DataCenter dataCenter9 = this.a.dataCenter;
                    if ((dataCenter9 == null || dataCenter9.get("video_play_record", (String) null) == null) && (dataCenter = (replayPlayerWidget = this.a).dataCenter) != null) {
                        dataCenter.lambda$put$1("video_play_record", Integer.valueOf(replayPlayerWidget.z()));
                    }
                    DataCenter dataCenter10 = this.a.dataCenter;
                    if ((dataCenter10 == null || dataCenter10.get("video_play_time", (String) null) == null) && (dataCenter2 = this.a.dataCenter) != null) {
                        dataCenter2.lambda$put$1("video_play_time", Long.valueOf(System.currentTimeMillis()));
                    }
                    if (replayDataContextLIZIZ != null && (interfaceC1162204ZtQl1 = replayDataContextLIZIZ.ql1()) != null) {
                        objValueOf = Float.valueOf(interfaceC1162204ZtQl1.getValue().floatValue());
                    } else {
                        objValueOf = 0;
                    }
                    if (!Intrinsics.areEqual(objValueOf, Float.valueOf(1.0f)) && (dataCenter5 = this.a.dataCenter) != null && (l = (Long) dataCenter5.get("video_start_seek_ts", (String) (-1L))) != null && l.longValue() == -1 && (dataCenter6 = this.a.dataCenter) != null) {
                        dataCenter6.lambda$put$1("video_start_seek_ts", Long.valueOf(System.currentTimeMillis()));
                    }
                    DataCenter dataCenter11 = this.a.dataCenter;
                    if ((dataCenter11 == null || dataCenter11.get("video_first_frame_record", (String) null) == null) && (dataCenter3 = (replayPlayerWidget2 = this.a).dataCenter) != null) {
                        dataCenter3.lambda$put$1("video_first_frame_record", Integer.valueOf(replayPlayerWidget2.z()));
                    }
                    DataCenter dataCenter12 = this.a.dataCenter;
                    if (dataCenter12 != null && (num = (Integer) dataCenter12.get("video_start_seek_record", (String) (-1))) != null && num.intValue() == -1 && replayDataContextLIZIZ != null) {
                        InterfaceC1162204Zt<Float> interfaceC1162204ZtQl12 = replayDataContextLIZIZ.ql1();
                        if ((interfaceC1162204ZtQl12 == null || (interfaceC1162204ZtQl12.getValue().floatValue() != 1.0f && replayDataContextLIZIZ != null)) && (interfaceC1162204ZtUl1 = replayDataContextLIZIZ.ul1()) != null && interfaceC1162204ZtUl1.getValue().intValue() == 0 && (dataCenter4 = (replayPlayerWidget3 = this.a).dataCenter) != null) {
                            dataCenter4.lambda$put$1("video_start_seek_record", Integer.valueOf(replayPlayerWidget3.z()));
                            return;
                        }
                        return;
                    }
                    return;
                }
                replayPlayerWidget4.j = false;
            }

            @Override // X.C1HSX
            public final void LJIIL(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, VideoEngineInfos videoEngineInfos, long j2) {
                if (videoEngineInfos != null && Intrinsics.areEqual(videoEngineInfos.getKey(), "mdlhitcachesize")) {
                    String usingMDLPlayTaskKey = videoEngineInfos.getUsingMDLPlayTaskKey();
                    long usingMDLHitCacheSize = videoEngineInfos.getUsingMDLHitCacheSize();
                    if (usingMDLHitCacheSize > 0) {
                        this.a.zh().LJIJI = true;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("hit cache: ");
                    sb2.append(usingMDLPlayTaskKey);
                    sb2.append(", cacheSize: ");
                    sb2.append(usingMDLHitCacheSize);
                    StringBuilderCache.release(sb2);
                }
            }

            @Override // X.C1HSX
            public final void LJFF(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z, long j2) {
                int i;
                int i2;
                int i3;
                VideoInfo currentVideoInfo;
                VideoInfo currentVideoInfo2;
                VideoInfo currentVideoInfo3;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onFetchVideoModel videoWidth = ");
                int i4 = 0;
                if (videoStateInquirer != null && (currentVideoInfo3 = videoStateInquirer.getCurrentVideoInfo()) != null) {
                    i = currentVideoInfo3.mVWidth;
                } else {
                    i = 0;
                }
                sb2.append(i);
                sb2.append(" videoHeight = ");
                if (videoStateInquirer != null && (currentVideoInfo2 = videoStateInquirer.getCurrentVideoInfo()) != null) {
                    i2 = currentVideoInfo2.mVHeight;
                } else {
                    i2 = 0;
                }
                sb2.append(i2);
                Logger.d("VSLoading", StringBuilderCache.release(sb2));
                ReplayPlayerWidget replayPlayerWidget = this.a;
                if (videoStateInquirer != null && (currentVideoInfo = videoStateInquirer.getCurrentVideoInfo()) != null) {
                    i3 = currentVideoInfo.mVWidth;
                } else {
                    i3 = 0;
                    if (videoStateInquirer != null) {
                    }
                    replayPlayerWidget.Lh(i3, i4, Boolean.TRUE);
                }
                VideoInfo currentVideoInfo4 = videoStateInquirer.getCurrentVideoInfo();
                if (currentVideoInfo4 != null) {
                    i4 = currentVideoInfo4.mVHeight;
                }
                replayPlayerWidget.Lh(i3, i4, Boolean.TRUE);
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
                TTVideoEngine videoEngine;
                Integer num;
                DataCenter dataCenter;
                if (videoStateInquirer != null) {
                    i = videoStateInquirer.getCurrentPosition();
                    i2 = videoStateInquirer.getDuration();
                }
                ReplayPlayerWidget replayPlayerWidget = this.a;
                replayPlayerWidget.l = i;
                DataCenter dataCenter2 = replayPlayerWidget.dataCenter;
                if (dataCenter2 != null && (num = (Integer) dataCenter2.get("video_max_watch_record", (String) 0)) != null && i > num.intValue() && (dataCenter = this.a.dataCenter) != null) {
                    dataCenter.lambda$put$1("video_max_watch_record", Integer.valueOf(i));
                }
                if (i >= i2) {
                    VideoContext videoContext = VideoContext.getVideoContext(this.a.context);
                    if (videoContext != null && (videoEngine = videoContext.getVideoEngine()) != null) {
                        videoEngine.stop();
                    }
                    this.a.zh().LJIIIZ.LJIILJJIL.setValue(Boolean.TRUE);
                }
            }

            @Override // X.C1HSX
            public final void LJIIJJI(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j2, long j3) {
                Integer numValueOf;
                Integer numValueOf2;
                DataCenter dataCenter;
                TTVideoEngine videoEngine;
                TTVideoEngine videoEngine2;
                ReplayDataContext replayDataContextLIZIZ;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
                C1HSV textureContainer;
                ViewGroup viewGroup;
                int i;
                VideoEngineInfos videoEngineInfos;
                InterfaceC1705406fJ value;
                C1704406f9 c1704406f9 = ReplayDataContext.Q;
                DataCenter dataCenter2 = this.a.dataCenter;
                c1704406f9.getClass();
                ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(dataCenter2);
                if (replayDataContextLIZIZ2 != null && (value = replayDataContextLIZIZ2.hl1().getValue()) != null) {
                    value.LIZ();
                }
                if (videoStateInquirer != null && (videoEngineInfos = videoStateInquirer.getVideoEngineInfos("mdlhitcachesize")) != null) {
                    ReplayPlayerWidget replayPlayerWidget = this.a;
                    if (videoEngineInfos.getUsingMDLHitCacheSize() > 0) {
                        replayPlayerWidget.zh().LJIJI = true;
                    }
                }
                MatchRoomLandScapeAnimUtil.LIZ.getClass();
                MatchRoomLandScapeAnimUtil.LJIIJ();
                if (ReplayConfigSettingKeys.LIVE_REPLAY_VIDEO_RESIZE_ENABLE.getValue().booleanValue()) {
                    LayerHostMediaLayout layerHostMediaLayout = this.a.c.getLayerHostMediaLayout();
                    if (layerHostMediaLayout != null) {
                        textureContainer = layerHostMediaLayout.getTextureContainer();
                    } else {
                        textureContainer = null;
                    }
                    if ((textureContainer instanceof C2350701GtF) && (viewGroup = this.a.containerView) != null) {
                        float translationX = viewGroup.getTranslationX();
                        if (new Random().nextInt(10) >= 5) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        viewGroup.setTranslationX(translationX + i);
                    }
                }
                this.a.xh(j2);
                this.a.zh().LJIIIZ.LJFF.setValue(Boolean.TRUE);
                if (!this.a.zh().LJIILLIIL && ((replayDataContextLIZIZ = C1704406f9.LIZIZ(this.a.dataCenter)) == null || (interfaceC1162204ZtAl1 = replayDataContextLIZIZ.al1()) == null || !interfaceC1162204ZtAl1.getValue().booleanValue())) {
                    ReplayPlayerWidget replayPlayerWidget2 = this.a;
                    replayPlayerWidget2.getClass();
                    AObjectS143S0100000_3 aObjectS143S0100000_3 = new AObjectS143S0100000_3(replayPlayerWidget2, 55);
                    replayPlayerWidget2.x = aObjectS143S0100000_3;
                    DataCenter dataCenter3 = replayPlayerWidget2.dataCenter;
                    if (dataCenter3 != null) {
                        dataCenter3.observe("cmd_widget_loaded", aObjectS143S0100000_3, true);
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onRenderStart videoWidth = ");
                if (videoStateInquirer != null && (videoEngine2 = videoStateInquirer.getVideoEngine()) != null) {
                    numValueOf = Integer.valueOf(videoEngine2.getVideoWidth());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                sb2.append(" videoHeight = ");
                if (videoStateInquirer != null && (videoEngine = videoStateInquirer.getVideoEngine()) != null) {
                    numValueOf2 = Integer.valueOf(videoEngine.getVideoHeight());
                } else {
                    numValueOf2 = null;
                }
                sb2.append(numValueOf2);
                Logger.d("VSLoading", StringBuilderCache.release(sb2));
                DataCenter dataCenter4 = this.a.dataCenter;
                if ((dataCenter4 == null || dataCenter4.get("video_first_frame_time", (String) null) == null) && (dataCenter = this.a.dataCenter) != null) {
                    dataCenter.lambda$put$1("video_first_frame_time", Long.valueOf(j2));
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x009c  */
            /* JADX WARN: Removed duplicated region for block: B:92:0x01c8  */
            /* JADX WARN: Removed duplicated region for block: B:96:0x01d3 A[PHI: r1
              0x01d3: PHI (r1v7 int) = (r1v6 int), (r1v24 int) binds: [B:94:0x01cf, B:19:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.C1HSX
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIILIIL(com.ss.android.videoshop.api.VideoStateInquirer r10, com.ss.android.videoshop.entity.PlayEntity r11, long r12, long r14) {
                /*
                    Method dump skipped, instructions count: 473
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C18385071w.LJIILIIL(com.ss.android.videoshop.api.VideoStateInquirer, com.ss.android.videoshop.entity.PlayEntity, long, long):void");
            }

            @Override // X.C1HSX
            public final void LJIILJJIL(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2, long j2) {
                if (i * i2 > 0) {
                    ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
                    C1739906ks c1739906ks = (C1739906ks) ReplayRoomFragmentScopeUtil.LIZ(C1739906ks.class);
                    ReplayPlayerWidget replayPlayerWidget = this.a;
                    c1739906ks.LJIJI(replayPlayerWidget.c, replayPlayerWidget.context, false);
                }
            }
        };
        this.w = new C072A(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, com.bytedance.android.livesdk.log.model.ReplayEpisodeLog] */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, com.bytedance.android.livesdk.log.model.ReplayEpisodeLog] */
    public final void xh(long j) {
        Map<String, String> map;
        C073D c073dLIZIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIl12;
        C18367071e c18367071e = this.a.LJIIIZ.LIZJ;
        Boolean bool = Boolean.TRUE;
        c18367071e.setValue(new Pair(bool, Long.valueOf(j)));
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            ReplayDataContext.Q.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
            if (replayDataContextLIZIZ != null && (((interfaceC1162204ZtIl1 = replayDataContextLIZIZ.il1()) == null || !interfaceC1162204ZtIl1.getValue().booleanValue()) && (interfaceC1162204ZtIl12 = replayDataContextLIZIZ.il1()) != null)) {
                interfaceC1162204ZtIl12.setValue(bool);
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Episode episode = this.a.LJIIJJI;
            if (episode != null) {
                objectRef.element = AnonymousClass0758.LIZ(episode);
            }
            if (objectRef.element == 0) {
                ?? replayEpisodeLog = new ReplayEpisodeLog();
                String strValueOf = String.valueOf(this.a.LIZIZ);
                Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                replayEpisodeLog.LIZIZ = strValueOf;
                String str = this.a.LJIIIIZZ.LJIILIIL;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                replayEpisodeLog.LJI = str;
                objectRef.element = replayEpisodeLog;
            }
            ReplayEpisodeLog replayEpisodeLog2 = (ReplayEpisodeLog) objectRef.element;
            if (replayEpisodeLog2 != null) {
                map = replayEpisodeLog2.LIZ();
            } else {
                map = new HashMap<>();
            }
            Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(map);
            C071T c071tLIZLLL = C1739306km.LIZLLL();
            if (c071tLIZLLL != null && (c073dLIZIZ = c071tLIZLLL.LIZIZ()) != null && c073dLIZIZ.LIZ(this.a.LIZIZ)) {
                mutableMap.put("hit_show_preload_cache", ProfileManager.VERSION);
            }
            C1721806hx.LIZ(dataCenter).LIZLLL("first_frame", mutableMap, new Object[0]);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Observable<Boolean> observableOnValueChanged;
        Observable observableOnValueChanged2;
        InterfaceC918970Zue interfaceC918970Zue;
        Observable<Integer> observableOnValueChanged3;
        InterfaceC918970Zue interfaceC918970Zue2;
        this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ycg);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.zd_);
        Disposable disposableSubscribe = null;
        InterfaceC1730406jL interfaceC1730406jLLIZ = C1754106nA.LIZ(this.dataCenter, null);
        if (interfaceC1730406jLLIZ != null) {
            ALambdaS834S0100000_3 aLambdaS834S0100000_3 = new ALambdaS834S0100000_3(this, 129);
            ViewGroup containerView = this.containerView;
            Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            interfaceC1730406jLLIZ.LJFF(context, containerView, aLambdaS834S0100000_3);
        }
        ReplayPlayerScene scene = this.b.getScene();
        ReplayPlayerScene replayPlayerScene = ReplayPlayerScene.PRE_PLAY;
        if (scene == replayPlayerScene) {
            vh();
        } else {
            SimpleMediaView simpleMediaView = this.c;
            ViewGroup viewGroup = this.d;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaViewContainer");
                viewGroup = null;
            }
            Eh(simpleMediaView, viewGroup);
        }
        Function1<? super ReplayVideoMetrics.Behavior, Unit> function1 = this.a.LJIIIZ.LJJIII;
        if (function1 != null) {
            function1.invoke(ReplayVideoMetrics.Behavior.RESET);
        }
        InterfaceC1740106ku interfaceC1740106kuLJII = C1739306km.LJII();
        if (interfaceC1740106kuLJII != null) {
            interfaceC1740106kuLJII.LIZ(this.context);
        }
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        ReplayOrientationControlUIState replayOrientationControlUIState = (ReplayOrientationControlUIState) ReplayRoomFragmentScopeUtil.LIZ(ReplayOrientationControlUIState.class);
        Context context2 = this.context;
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        replayOrientationControlUIState.LJIILL(context2);
        C06Y0.LIZ(this.dataCenter);
        Mh();
        wh();
        uh(null);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("video_watch_record_logger_key", this);
        }
        this.a.LJIIIZ.LJII.observe(this, new AObjectS143S0100000_3(this, 44));
        this.a.LJIIIZ.LJIILLIIL.observe(this, new AObjectS143S0100000_3(this, 45));
        this.a.LJIIIZ.LJJ.observe(this, new AObjectS143S0100000_3(this, 46));
        this.a.LJIIIZ.LJIIIIZZ.observe(this, new AObjectS143S0100000_3(this, 47));
        this.a.LJIIIZ.LJIJ.observe(this, new AObjectS143S0100000_3(this, 48));
        this.a.LJIIIZ.LJIIZILJ.observe(this, new AObjectS143S0100000_3(this, 49));
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("video_watch_record_logger_key", this);
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.lambda$put$1("vs_danmaku_ai_barrage_dispatcher", this);
        }
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter4 = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter4);
        if (replayDataContextLIZIZ != null) {
            InterfaceC1162204Zt<Integer> interfaceC1162204ZtDl1 = replayDataContextLIZIZ.dl1();
            if (interfaceC1162204ZtDl1 != null && (observableOnValueChanged3 = interfaceC1162204ZtDl1.onValueChanged()) != null && (interfaceC918970Zue2 = (InterfaceC918970Zue) observableOnValueChanged3.as(C1634230sWI.LJFF(this))) != null) {
                interfaceC918970Zue2.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 286), BalanceExecutionNormalLow.ID));
            }
            InterfaceC1162204Zt interfaceC1162204Zt = (InterfaceC1162204Zt) replayDataContextLIZIZ.K.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[39]);
            if (interfaceC1162204Zt != null && (observableOnValueChanged2 = interfaceC1162204Zt.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged2.as(C1634230sWI.LJFF(this))) != null) {
                interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 287), BalanceExecutionNormalLow.ID));
            }
        }
        VideoContext.getVideoContext(this.context).registerLifeCycleVideoHandler(getLifecycle(), this.w);
        VideoContext videoContext = VideoContext.getVideoContext(this.context);
        if (videoContext != null) {
            videoContext.setAutoUpdateUiFlags(false);
        }
        VideoContext videoContext2 = VideoContext.getVideoContext(this.context);
        if (videoContext2 != null) {
            videoContext2.setAutoChangeOrientation(false);
        }
        if (PadConfigUtils.LIZJ()) {
            ViewGroup viewGroup2 = this.e;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaViewCover");
                viewGroup2 = null;
            }
            viewGroup2.setVisibility(8);
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode = AnonymousClass0701.LIZIZ().castScreenMode(this.dataCenter);
            if (interfaceC1162204ZtCastScreenMode != null && (observableOnValueChanged = interfaceC1162204ZtCastScreenMode.onValueChanged()) != null) {
                disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 285), BalanceExecutionNormalLow.ID));
            }
            this.h = disposableSubscribe;
        }
        if (this.b.getScene() == replayPlayerScene) {
            C071I c071i = this.a;
            c071i.LJIJJ = true;
            Boolean value = c071i.LJIIIZ.LJII.getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool)) {
                this.a.LJIIIZ.LJII.setValue(bool);
            }
            this.b.LIZJ(this.u);
        } else {
            this.a.LJIJJ = false;
        }
        this.b.LJII();
    }

    public static void Eh(View view, ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        if (view == null || viewGroup == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
        }
        viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    public final void Ih(int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (PadConfigUtils.LIZJ()) {
            ViewGroup viewGroup = this.e;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaViewCover");
                viewGroup = null;
            }
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.height = i2;
                marginLayoutParams.width = i;
            }
        }
    }

    @Override // X.AnonymousClass0711
    public final void Ig(boolean z, Configuration configuration) {
        boolean z2;
        ReplayDataContext replayDataContextLIZIZ;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtDl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtDl12;
        int i;
        if (configuration != null && configuration.orientation == 2) {
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            ((C1739906ks) ReplayRoomFragmentScopeUtil.LIZ(C1739906ks.class)).LJIILL(this.containerView, this.c, true);
        } else if (!C1704306f8.LIZLLL) {
            ReplayFragmentScope replayFragmentScope2 = ReplayRoomFragmentScopeUtil.LIZ;
            ((C1739906ks) ReplayRoomFragmentScopeUtil.LIZ(C1739906ks.class)).LJIILL(this.containerView, this.c, false);
        }
        if (this.c.isReleased()) {
            wh();
            return;
        }
        Function0<? extends Fragment> function0 = this.a.LJI;
        Long lValueOf = null;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("getFragment");
            function0 = null;
        }
        FragmentActivity activity = function0.invoke().getActivity();
        if (activity != null) {
            int iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity);
            if (UtilityKotlinExtentionsKt.LJ(Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation), 6, 1, 9, 0, 8) && iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation != this.a.LJIILL) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z) {
                if (configuration != null) {
                    i = configuration.orientation;
                } else {
                    i = 1;
                }
                if (PadConfigUtils.LIZJ() && this.p != i) {
                    this.p = i;
                    z2 = true;
                    this.a.LJIILL = iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation;
                } else if (z2) {
                    this.a.LJIILL = iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation;
                }
            } else {
                z2 = true;
                this.a.LJIILL = iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation;
            }
            C1704406f9 c1704406f9 = ReplayDataContext.Q;
            DataCenter dataCenter = this.dataCenter;
            c1704406f9.getClass();
            ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(dataCenter);
            if ((replayDataContextLIZIZ2 == null || (interfaceC1162204ZtDl12 = replayDataContextLIZIZ2.dl1()) == null || iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation != interfaceC1162204ZtDl12.getValue().intValue()) && (replayDataContextLIZIZ = C1704406f9.LIZIZ(this.dataCenter)) != null && (interfaceC1162204ZtDl1 = replayDataContextLIZIZ.dl1()) != null) {
                interfaceC1162204ZtDl1.setValue(Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation));
            }
            C18419073e c18419073eLIZ = C1706706fW.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onConfigurationChanged cause show interaction; id");
            sb.append(this.a.LIZIZ);
            c18419073eLIZ.d("ttlive_room_exit", StringBuilderCache.release(sb));
            Mh();
            uh(configuration);
            TimonTransmit.android_view_View_post(this.contentView, new Runnable() { // from class: X.0728
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.Kh();
                }
            });
            if (z2) {
                C071I c071i = this.a;
                TimonTransmit.android_view_View_post(this.contentView, new Runnable() { // from class: X.0729
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.wh();
                    }
                });
                C18419073e c18419073eLIZ2 = C1706706fW.LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onConfigurationChanged real cause show interaction; id$");
                Episode episode = c071i.LJIIJJI;
                if (episode != null) {
                    lValueOf = Long.valueOf(episode.getId());
                }
                sb2.append(lValueOf);
                c18419073eLIZ2.d("ttlive_room_exit", StringBuilderCache.release(sb2));
                C071I c071i2 = this.a;
                c071i2.LJIIIZ.LJIILLIIL.setValue(c071i2.LJIIJJI);
            }
        }
    }

    public final void Lh(int i, int i2, Boolean bool) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateVideoSize width:");
        sb.append(i);
        sb.append(" height:");
        sb.append(i2);
        ALogger.i("pad_opt", StringBuilderCache.release(sb));
        if (i > 0 && i2 > 0) {
            this.f6295m = i;
            this.n = i2;
            if (i2 > i) {
                z = true;
            } else {
                z = false;
            }
            this.q = z;
            InterfaceC1711406gH interfaceC1711406gHLIZIZ = ReplayRoomFragmentScopeUtil.LIZIZ();
            if (interfaceC1711406gHLIZIZ != null) {
                interfaceC1711406gHLIZIZ.LJII(true ^ this.q);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateVideoSize videoWidth = ");
            sb2.append(i);
            sb2.append(" videoHeight = ");
            sb2.append(i2);
            ALogger.i("ReplayLoading", StringBuilderCache.release(sb2));
            C1711706gK c1711706gK = (C1711706gK) ReplayRoomFragmentScopeUtil.LIZ(C1711706gK.class);
            Integer numValueOf = Integer.valueOf(this.f6295m);
            Integer numValueOf2 = Integer.valueOf(this.n);
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            ConstraintLayout.LayoutParams layoutParamsLJIILL = c1711706gK.LJIILL(context, numValueOf, numValueOf2);
            Jh(layoutParamsLJIILL);
            ((C1739906ks) ReplayRoomFragmentScopeUtil.LIZ(C1739906ks.class)).LJIJI(this.c, this.context, this.q);
            Ih(((ViewGroup.MarginLayoutParams) layoutParamsLJIILL).width, ((ViewGroup.MarginLayoutParams) layoutParamsLJIILL).height);
            wh();
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                UtilityKotlinExtentionsKt.LJI(new ALambdaS834S0100000_3(this, 130));
            }
            uh(null);
        }
    }
}
