package com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast;

import X.AbstractC1724506iO;
import X.AnonymousClass0701;
import X.C1704406f9;
import X.C1704806fD;
import X.C1704906fE;
import X.C1718006hL;
import X.C1724906iS;
import X.C1727506is;
import X.C1739306km;
import X.C1741306l6;
import X.C18365071c;
import X.InterfaceC1162204Zt;
import X.InterfaceC1669606Yx;
import X.InterfaceC1725006iT;
import X.InterfaceC1786006sJ;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livehostapi.business.IMiddlewareHostLiveByteCast;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastLiveScreenMode;
import com.bytedance.android.livesdk.chatroom.replay.widget.ReplayPortraitTabsWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.android.livesdk.chatroom.vs_base.cache.historyprogress.ReplayProgressUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.sdk.widgets.info.WidgetInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.ttvideoengine.TTVideoEngine;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayCastScreenConnectWidgetForByteCast extends AbstractC1724506iO implements Observer<KVData> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(105));
    public final ReplayCastScreenConnectWidgetForByteCast$videoPlayListener$1 b = new IVideoPlayListener.Stub() { // from class: com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayCastScreenConnectWidgetForByteCast$videoPlayListener$1
        @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
        public final void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
            super.onVideoPlay(videoStateInquirer, playEntity);
            if (C1704806fD.LIZ(this.a.dataCenter)) {
                this.a.th();
            }
        }

        @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
        public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
            IReplayInnerProgressService iReplayInnerProgressServiceKg;
            super.onVideoPause(videoStateInquirer, playEntity);
            Lazy lazy = ReplayByteCastHelper.LIZ;
            if (Intrinsics.areEqual(AnonymousClass0701.LIZIZ().LIZJ(this.a.dataCenter), Boolean.TRUE) && (iReplayInnerProgressServiceKg = this.a.Kg()) != null) {
                iReplayInnerProgressServiceKg.handleProgressListener(ReplayCastScreenConnectWidgetForByteCast$videoPlayListener$1$onVideoPause$1.INSTANCE);
            }
        }
    };
    public final CompositeDisposable c = new CompositeDisposable();
    public View d;
    public boolean e;
    public ReplayByteCastDepend f;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d40db;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // X.AbstractC1724506iO, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final class ReplayByteCastDepend implements InterfaceC1786006sJ {
        @Override // X.InterfaceC1786006sJ
        public final void LIZ() {
            ReplayCastScreenConnectWidgetForByteCast.this.Ig();
        }

        @Override // X.InterfaceC1786006sJ
        public final void LJ() {
            ReplayCastScreenConnectWidgetForByteCast.this.Jg();
        }

        @Override // X.InterfaceC1786006sJ
        public final LiveCastLiveScreenMode LIZJ() {
            if (ReplayCastScreenConnectWidgetForByteCast.this.isScreenPortrait()) {
                return LiveCastLiveScreenMode.LANDSCAPE_SCREEN;
            }
            return LiveCastLiveScreenMode.FULL_SCREEN;
        }

        @Override // X.InterfaceC1786006sJ
        public final void LJFF() {
            AnonymousClass0701.LIZIZ().LJJ(ReplayCastScreenConnectWidgetForByteCast.this.dataCenter, false);
        }

        @Override // X.InterfaceC1786006sJ
        public final void onVideoPause() {
            IReplayInnerProgressService iReplayInnerProgressServiceKg = ReplayCastScreenConnectWidgetForByteCast.this.Kg();
            if (iReplayInnerProgressServiceKg != null) {
                iReplayInnerProgressServiceKg.handleProgressListener(ReplayCastScreenConnectWidgetForByteCast$ReplayByteCastDepend$onVideoPause$1.INSTANCE);
            }
        }

        @Override // X.InterfaceC1786006sJ
        public final Integer LIZIZ() {
            WidgetInfo widgetInfo;
            if (!ReplayCastScreenConnectWidgetForByteCast.this.isScreenPortrait() || (widgetInfo = ReplayCastScreenConnectWidgetForByteCast.this.getWidgetInfo(ReplayPortraitTabsWidget.class)) == null) {
                return null;
            }
            return Integer.valueOf(widgetInfo.getContentViewHeight());
        }

        @Override // X.InterfaceC1786006sJ
        public final Integer LJI() {
            ViewGroup viewGroup = ReplayCastScreenConnectWidgetForByteCast.this.containerView;
            if (viewGroup != null) {
                return Integer.valueOf(viewGroup.getWidth());
            }
            return null;
        }

        @Override // X.InterfaceC1786006sJ
        public final Integer LJII() {
            ViewGroup viewGroup = ReplayCastScreenConnectWidgetForByteCast.this.containerView;
            if (viewGroup != null) {
                return Integer.valueOf(viewGroup.getHeight());
            }
            return null;
        }

        @Override // X.InterfaceC1786006sJ
        public final void onError() {
            AnonymousClass0701.LIZIZ().LJJ(ReplayCastScreenConnectWidgetForByteCast.this.dataCenter, !r0.isScreenPortrait());
            IReplayInnerProgressService iReplayInnerProgressServiceKg = ReplayCastScreenConnectWidgetForByteCast.this.Kg();
            if (iReplayInnerProgressServiceKg != null) {
                iReplayInnerProgressServiceKg.handleProgressListener(ReplayCastScreenConnectWidgetForByteCast$ReplayByteCastDepend$onError$1.INSTANCE);
            }
        }

        @Override // X.InterfaceC1786006sJ
        public final void onVideoPlay() {
            ReplayCastScreenConnectWidgetForByteCast.this.th();
            IReplayInnerProgressService iReplayInnerProgressServiceKg = ReplayCastScreenConnectWidgetForByteCast.this.Kg();
            if (iReplayInnerProgressServiceKg != null) {
                iReplayInnerProgressServiceKg.handleProgressListener(ReplayCastScreenConnectWidgetForByteCast$ReplayByteCastDepend$onVideoPlay$1.INSTANCE);
            }
            AnonymousClass0701.LIZIZ().LJJ(ReplayCastScreenConnectWidgetForByteCast.this.dataCenter, true);
        }

        @Override // X.InterfaceC1786006sJ
        public final void onVideoComplete() {
            C18365071c c18365071c;
            NextLiveData<Boolean> nextLiveData;
            DataCenter dataCenter = ReplayCastScreenConnectWidgetForByteCast.this.dataCenter;
            if (dataCenter != null && (c18365071c = (C18365071c) dataCenter.get("zygote_event_hub", (String) null)) != null && (nextLiveData = c18365071c.LJIILJJIL) != null) {
                nextLiveData.setValue(Boolean.TRUE);
            }
            AnonymousClass0701.LIZIZ().LJJ(ReplayCastScreenConnectWidgetForByteCast.this.dataCenter, false);
        }

        public ReplayByteCastDepend() {
        }

        @Override // X.InterfaceC1786006sJ
        public final void LIZLLL(int i, boolean z) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIIJJI;
            if (z) {
                C1727506is.LIZ(1, 0);
                IMiddlewareHostLiveByteCast iMiddlewareHostLiveByteCastLIZJ = ReplayByteCastManager.LIZJ();
                if (iMiddlewareHostLiveByteCastLIZJ != null) {
                    iMiddlewareHostLiveByteCastLIZJ.closeAllCastActivity();
                }
                if (i != 1) {
                    if (i == 3 && (interfaceC1162204ZtLJIIJJI = AnonymousClass0701.LIZIZ().LJIIJJI(ReplayCastScreenConnectWidgetForByteCast.this.dataCenter)) != null) {
                        interfaceC1162204ZtLJIIJJI.setValue(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIIJ = AnonymousClass0701.LIZIZ().LJIIJ(ReplayCastScreenConnectWidgetForByteCast.this.dataCenter);
                if (interfaceC1162204ZtLJIIJ == null) {
                    return;
                }
                interfaceC1162204ZtLJIIJ.setValue(Boolean.TRUE);
            }
        }

        @Override // X.InterfaceC1786006sJ
        public final void onPositionChange(long j, long j2) {
            IReplayInnerProgressService iReplayInnerProgressServiceKg;
            ReplayCastScreenConnectWidgetForByteCast replayCastScreenConnectWidgetForByteCast = ReplayCastScreenConnectWidgetForByteCast.this;
            if (replayCastScreenConnectWidgetForByteCast.dataCenter != null && (iReplayInnerProgressServiceKg = replayCastScreenConnectWidgetForByteCast.Kg()) != null) {
                DataCenter dataCenter = replayCastScreenConnectWidgetForByteCast.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                C1718006hL c1718006hLProvideContext = iReplayInnerProgressServiceKg.provideContext(dataCenter);
                if (c1718006hLProvideContext != null && (!c1718006hLProvideContext.rl1().getValue().booleanValue())) {
                    c1718006hLProvideContext.bl1().setValue(Long.valueOf(j));
                    c1718006hLProvideContext.pl1().setValue(Long.valueOf(j2));
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        this.e = true;
    }

    public final IReplayInnerProgressService Kg() {
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null) {
            return interfaceC1669606YxLJ.provideVSProgressService(this.dataCenter);
        }
        return null;
    }

    public final VideoContext Lg() {
        return VideoContext.getVideoContext(getContext());
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.f = null;
        ReplayByteCastHelper.LIZLLL.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        this.e = false;
        if (C1704806fD.LIZ(this.dataCenter)) {
            th();
        }
    }

    public final void th() {
        VideoContext videoContextLg = Lg();
        if (videoContextLg != null) {
            videoContextLg.pause();
        }
        VideoContext videoContextLg2 = Lg();
        if (videoContextLg2 != null) {
            videoContextLg2.setMute(true);
        }
    }

    public final void uh() {
        ViewGroup viewGroup;
        View view = this.d;
        if (view != null) {
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
        }
        this.d = null;
        UIUtils.setViewVisibility(this.containerView, 8);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        ViewGroup viewGroup;
        Activity activity;
        Window window;
        C1724906iS c1724906iS;
        this.e = false;
        VideoContext videoContextLg = Lg();
        if (videoContextLg != null) {
            videoContextLg.unregisterVideoPlayListener(this.b);
        }
        Context context = this.context;
        if (context != null && (context instanceof Activity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null && window.getCallback() != null && (window.getCallback() instanceof C1724906iS)) {
            Window.Callback callback = window.getCallback();
            if ((callback instanceof C1724906iS) && (c1724906iS = (C1724906iS) callback) != null) {
                c1724906iS.b = null;
            }
        }
        View view = this.contentView;
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        uh();
        this.c.clear();
        MatchRoomLandScapeAnimUtil.LIZ.getClass();
        MatchRoomLandScapeAnimUtil.LJJII.remove("ReplayCastScreenConnectWidgetForByteCast");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ig() {
        /*
            r10 = this;
            X.06gt r1 = X.AnonymousClass0701.LIZIZ()
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r10.dataCenter
            X.04Zt r1 = r1.castScreenMode(r0)
            if (r1 == 0) goto L11
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
        L11:
            X.06gt r0 = X.AnonymousClass0701.LIZIZ()
            r1 = 1
            r0.LJIJI(r1)
            java.util.Map<java.lang.String, X.073T> r0 = com.bytedance.android.livesdk.chatroom.replay.floatwindow.ReplayFloatWindowManager.LJIIIZ
            com.bytedance.android.livesdk.chatroom.replay.floatwindow.ReplayFloatWindowManager r0 = X.C1707706fg.LIZ()
            r0.LJI = r1
            r10.th()
            android.view.View r3 = r10.contentView
            boolean r0 = r3 instanceof android.view.ViewGroup
            r9 = 0
            if (r0 == 0) goto L7f
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            if (r3 == 0) goto L7f
            int r0 = r3.getChildCount()
            r5 = 0
            if (r0 >= r1) goto L7a
            kotlin.Lazy r0 = com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayByteCastHelper.LIZ
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZJ()
            if (r0 != 0) goto L8d
            boolean r1 = r10.isScreenPortrait()
        L42:
            com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastResolutionInfo r0 = com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayByteCastManager.LIZ
            android.content.Context r2 = r10.context
            if (r1 == 0) goto L80
            com.bytedance.android.livehostapi.business.IMiddlewareHostLiveByteCast r1 = com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayByteCastManager.LIZJ()
            if (r1 == 0) goto L78
            com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayCastSourceUIDepend r0 = com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayByteCastManager.LIZLLL
            android.view.View r4 = r1.getCastHalfControlView(r2, r0)
        L54:
            if (r4 == 0) goto L78
            r4.setClickable(r5)
            r3.addView(r4)
            com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil r2 = com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil.LIZ
            java.lang.String r3 = "ReplayCastScreenConnectWidgetForByteCast"
            r8 = 24
            r6 = r5
            r7 = r5
            com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil.addOtherContainer$default(r2, r3, r4, r5, r6, r7, r8, r9)
            android.view.ViewGroup$LayoutParams r1 = r4.getLayoutParams()
            boolean r0 = r1 instanceof androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            if (r0 == 0) goto L77
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r1 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r1
            if (r1 == 0) goto L77
            r1.topToTop = r5
            r1.bottomToBottom = r5
        L77:
            r9 = r4
        L78:
            r10.d = r9
        L7a:
            android.view.ViewGroup r0 = r10.containerView
            com.bytedance.common.utility.UIUtils.setViewVisibility(r0, r5)
        L7f:
            return
        L80:
            com.bytedance.android.livehostapi.business.IMiddlewareHostLiveByteCast r1 = com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayByteCastManager.LIZJ()
            if (r1 == 0) goto L78
            com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayCastSourceUIDepend r0 = com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayByteCastManager.LIZLLL
            android.view.View r4 = r1.getCastLandscapeControlView(r2, r0)
            goto L54
        L8d:
            android.content.Context r0 = r10.context
            if (r0 == 0) goto La2
            android.content.res.Resources r0 = r0.getResources()
            if (r0 == 0) goto La2
            android.content.res.Configuration r0 = r0.getConfiguration()
            if (r0 == 0) goto La2
            int r0 = r0.orientation
            if (r0 != r1) goto La2
            goto L42
        La2:
            r1 = 0
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayCastScreenConnectWidgetForByteCast.Ig():void");
    }

    public final void Jg() {
        Episode episodeLIZ;
        VideoContext videoContextLg;
        VideoContext videoContextLg2;
        TTVideoEngine videoEngine;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode = AnonymousClass0701.LIZIZ().castScreenMode(this.dataCenter);
        if (interfaceC1162204ZtCastScreenMode != null) {
            interfaceC1162204ZtCastScreenMode.setValue(Boolean.FALSE);
        }
        AnonymousClass0701.LIZIZ().LJIJI(false);
        IMiddlewareHostLiveByteCast iMiddlewareHostLiveByteCastLIZJ = ReplayByteCastManager.LIZJ();
        if (iMiddlewareHostLiveByteCastLIZJ != null) {
            iMiddlewareHostLiveByteCastLIZJ.closeAllCastActivity();
        }
        VideoContext videoContextLg3 = Lg();
        if (videoContextLg3 != null) {
            videoContextLg3.setMute(false);
        }
        InterfaceC1725006iT interfaceC1725006iTLIZIZ = C1739306km.LIZIZ();
        if (interfaceC1725006iTLIZIZ != null) {
            interfaceC1725006iTLIZIZ.LIZJ();
        }
        IMiddlewareHostLiveByteCast iMiddlewareHostLiveByteCastLIZJ2 = ReplayByteCastManager.LIZJ();
        if (iMiddlewareHostLiveByteCastLIZJ2 != null) {
            iMiddlewareHostLiveByteCastLIZJ2.closeAllCastActivity();
        }
        uh();
        VideoContext videoContextLg4 = Lg();
        if (videoContextLg4 != null) {
            videoContextLg4.play();
        }
        Lazy lazy = ReplayByteCastHelper.LIZ;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter);
        } else {
            episodeLIZ = null;
        }
        long j = ReplayProgressUtil.LIZ(ReplayByteCastHelper.LIZIZ(episodeLIZ)).LIZ;
        if (j > 0 && (videoContextLg2 = Lg()) != null && (videoEngine = videoContextLg2.getVideoEngine()) != null) {
            videoEngine.seekTo((int) j, null);
        }
        if (this.e && (videoContextLg = Lg()) != null) {
            videoContextLg.pause();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void vh() {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayCastScreenConnectWidgetForByteCast.vh():void");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 1207005751 && key.equals("live_cast_screen_sjb_show_search_dialog")) {
            IMiddlewareHostLiveByteCast iMiddlewareHostLiveByteCastLIZJ = ReplayByteCastManager.LIZJ();
            if (iMiddlewareHostLiveByteCastLIZJ != null && iMiddlewareHostLiveByteCastLIZJ.isCasting()) {
                C1741306l6.LIZIZ("正在投屏中", 0);
            } else {
                ReplayByteCastManager.LJ(this.context, this.dataCenter);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        IReplayInnerProgressService iReplayInnerProgressServiceKg;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1;
        Disposable disposableLIZ;
        Activity activity;
        Window window;
        C1724906iS c1724906iS;
        ViewGroup viewGroup;
        IMiddlewareHostLiveByteCast iMiddlewareHostLiveByteCastLIZJ = ReplayByteCastManager.LIZJ();
        if (iMiddlewareHostLiveByteCastLIZJ != null) {
            iMiddlewareHostLiveByteCastLIZJ.closeAllCastActivity();
        }
        View view = this.contentView;
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        vh();
        UIUtils.setViewVisibility(this.containerView, 8);
        NextLiveData<Boolean> nextLiveDataLJII = AnonymousClass0701.LIZIZ().LJII(this.dataCenter);
        if (nextLiveDataLJII != null) {
            nextLiveDataLJII.observe(this, new AObjectS143S0100000_3(this, 34));
        }
        Context context = this.context;
        ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(this, 262);
        if (context != null && (context instanceof Activity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null && window.getCallback() != null) {
            if (window.getCallback() instanceof C1724906iS) {
                Window.Callback callback = window.getCallback();
                if ((callback instanceof C1724906iS) && (c1724906iS = (C1724906iS) callback) != null) {
                    c1724906iS.b = aLambdaS887S0100000_3;
                }
            } else {
                Window.Callback callback2 = window.getCallback();
                Intrinsics.checkNotNullExpressionValue(callback2, "getCallback(...)");
                window.setCallback(new C1724906iS(callback2, aLambdaS887S0100000_3));
            }
        }
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162204ZtLl1 = replayDataContextLIZIZ.ll1()) != null && (disposableLIZ = DataContextExtensionKt.LIZ(interfaceC1162204ZtLl1, new ALambdaS887S0100000_3(this, 260))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.c);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observe("live_cast_screen_sjb_show_search_dialog", this);
        }
        Lazy lazy = ReplayByteCastHelper.LIZ;
        if (ReplayByteCastHelper.LIZ(this.dataCenter) && ReplayByteCastManager.LIZ(this.dataCenter)) {
            VideoContext videoContextLg = Lg();
            if (videoContextLg != null) {
                videoContextLg.registerVideoPlayListener(this.b);
            }
            if (C1704806fD.LIZ(this.dataCenter)) {
                Ig();
                if (Intrinsics.areEqual(AnonymousClass0701.LIZIZ().LIZJ(this.dataCenter), Boolean.TRUE) && (iReplayInnerProgressServiceKg = Kg()) != null) {
                    iReplayInnerProgressServiceKg.handleProgressListener(ReplayCastScreenConnectWidgetForByteCast$tryResumeCast$1.INSTANCE);
                }
            }
        } else if (C1704806fD.LIZ(this.dataCenter)) {
            Jg();
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode = AnonymousClass0701.LIZIZ().castScreenMode(this.dataCenter);
        if (interfaceC1162204ZtCastScreenMode != null && (observableOnValueChanged = interfaceC1162204ZtCastScreenMode.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 261), 146))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.c);
        }
    }
}
