package X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PageDataParam;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareCommandParams;
import com.ss.android.ugc.aweme.feedliveshare.player.FeedShareVideoPlayerManager$getLiveAudioProcessor$1;
import com.ss.android.ugc.aweme.feedliveshare.setting.FsFloatWindowExp;
import com.ss.android.ugc.aweme.feedliveshare.sync.notifier.OperatorSyncNotifier;
import com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareKevaHelper;
import com.ss.android.ugc.aweme.feedliveshare.view.FeedVideoViewManager$autoPlayNextEpisodeAweme$1;
import com.ss.android.ugc.aweme.feedliveshare.view.FeedViewPagerLayoutManager;
import com.ss.android.ugc.aweme.feedliveshare.view.FsFloatWindowRecyclerview;
import com.ss.android.ugc.aweme.feedliveshare.view.RoundCornerLinearLayout;
import com.ss.android.ugc.aweme.feedliveshare.viewmodel.FeedShareCommandViewModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS28S1101000_40;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* renamed from: X.146b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202522146b implements InterfaceC202568147v, C148Q, AnonymousClass1495 {
    public int A;
    public int B;
    public Aweme C;
    public boolean D;
    public boolean E;
    public long F;
    public boolean G;
    public String H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f4138J;
    public C146T K;
    public AnonymousClass1478 L;
    public InterfaceC1827580xY9 M;
    public C146X N;

    /* renamed from: O, reason: collision with root package name */
    public final C1095880eVz f4139O;
    public final C146Q P;
    public final C144X Q;
    public final C870890XzI R;
    public final Lazy S;
    public Integer T;
    public boolean U;
    public boolean V;
    public final Lazy W;

    /* renamed from: X, reason: collision with root package name */
    public final C202540146t f4140X;
    public final String a;
    public Integer b;
    public final Context c;
    public FsFloatWindowRecyclerview d;
    public FeedViewPagerLayoutManager e;
    public final C202482144n f;
    public volatile View g;
    public RoundCornerLinearLayout h;
    public KeepSurfaceTextureView i;
    public View j;
    public LivePlayerView k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f4141m;
    public FrameLayout n;
    public ImageView o;
    public ImageView p;
    public ProgressBar q;
    public ImageView r;
    public PthreadTimer s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4142t;
    public DmtStatusView u;
    public DmtStatusView.Builder v;
    public boolean w;
    public boolean x;
    public boolean y;
    public int z;

    @Override // X.C0Z31
    public final void Sn(boolean z) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onDelete(C083W c083w) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onItemChanged(int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeleted(int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onItemDeletedNew(int i, String str) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeletedWithPosition(int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemInserted(List<Aweme> list, int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ boolean onItemInsertedNew(C21012084x<Aweme> c21012084x) {
        return false;
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Aweme> list, boolean z) {
    }

    @Override // X.InterfaceC1023470cdC
    public final int getCurrentIndex() {
        return this.z;
    }

    @Override // X.InterfaceC1023470cdC
    public final int getListCount() {
        return this.f.getItemCount();
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        C147P.LIZ("FeedVideoViewManagerTag_", "showLoadEmpty");
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
        C147P.LIZ("FeedVideoViewManagerTag_", "showLoadLatestLoading");
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        C147P.LIZ("FeedVideoViewManagerTag_", "showLoadMoreLoading");
    }

    @Override // X.C0XH9
    public final void showLoading() {
        C147P.LIZ("FeedVideoViewManagerTag_", "showLoadMoreLoading");
    }

    @Override // X.C148Q
    public final AbstractC202569147w<?, ?> He() {
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        C147O c147o = AnonymousClass1477.g;
        if (c147o != null) {
            return c147o.LIZIZ();
        }
        return null;
    }

    public final ImageView LIZJ() {
        ImageView imageView = this.l;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mLastButton");
        return null;
    }

    public final ImageView LIZLLL() {
        ImageView imageView = this.f4141m;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mNextButton");
        return null;
    }

    public final ImageView LJ() {
        ImageView imageView = this.p;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPauseButton");
        return null;
    }

    public final ImageView LJFF() {
        ImageView imageView = this.o;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPlayButton");
        return null;
    }

    public final FrameLayout LJI() {
        FrameLayout frameLayout = this.n;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPlayControl");
        return null;
    }

    public final ImageView LJII() {
        ImageView imageView = this.r;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPlayFail");
        return null;
    }

    public final LivePlayerView LJIIIIZZ() {
        LivePlayerView livePlayerView = this.k;
        if (livePlayerView != null) {
            return livePlayerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPreloadLiveView");
        return null;
    }

    public final KeepSurfaceTextureView LJIIIZ() {
        KeepSurfaceTextureView keepSurfaceTextureView = this.i;
        if (keepSurfaceTextureView != null) {
            return keepSurfaceTextureView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPreloadVideoView");
        return null;
    }

    public final ProgressBar LJIIJ() {
        ProgressBar progressBar = this.q;
        if (progressBar != null) {
            return progressBar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mProgressBar");
        return null;
    }

    public final HandlerC202524146d LJIIJJI() {
        return (HandlerC202524146d) this.W.getValue();
    }

    public final FsFloatWindowRecyclerview LJIIL() {
        FsFloatWindowRecyclerview fsFloatWindowRecyclerview = this.d;
        if (fsFloatWindowRecyclerview != null) {
            return fsFloatWindowRecyclerview;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recyclerVideoArea");
        return null;
    }

    public final RoundCornerLinearLayout LJIILIIL() {
        RoundCornerLinearLayout roundCornerLinearLayout = this.h;
        if (roundCornerLinearLayout != null) {
            return roundCornerLinearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("roundCornerView");
        return null;
    }

    public final void LJJIFFI() {
        PthreadTimer pthreadTimer = this.s;
        if (pthreadTimer != null) {
            pthreadTimer.cancel();
        }
        this.s = null;
    }

    public final void LJJI() {
        DmtStatusView dmtStatusView = this.u;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
        LJIILIIL().setBackground(ContextCompat.getDrawable(this.c, R.drawable.__res_0x7f081f16));
    }

    public final void onRenderPlayPreparedEvent() {
        if (AnonymousClass1477.a.LIZIZ()) {
            LJIIIIZZ().getClient().setAudioProcessor(new FeedShareVideoPlayerManager$getLiveAudioProcessor$1(), true);
        }
    }

    public final void LIZ() {
        if (this.G) {
            this.G = false;
            LJIIIIZZ().getClient().release();
            LJIIIIZZ().setVisibility(8);
            LJIIIIZZ().destroyDrawingCache();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkAndResetPreloadLiveState  currentPosition = ");
            sb.append(this.z);
            C147P.LIZ("FeedVideoViewManagerTag_", StringBuilderCache.release(sb));
        }
    }

    public final void onRenderLiveFirstFrameEvent() {
        DmtStatusView dmtStatusView = this.u;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        if (!this.f4138J) {
            C146X c146x = this.N;
            if (c146x != null) {
                c146x.LIZLLL(101);
            }
            View view = this.g;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedView");
                view = null;
            }
            view.setAlpha(1.0f);
            this.f4138J = true;
        }
    }

    public final void LIZIZ() {
        if (this.D) {
            this.D = false;
            LJIIIZ().setVisibility(8);
            View view = this.j;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPreloadVideoViewBackGround");
                view = null;
            }
            view.setVisibility(8);
            LJIIIZ().destroyDrawingCache();
            C20167913ow.LIZ.LIZJ(this.Q);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkAndResetPreloadState  currentPosition = ");
            sb.append(this.z);
            C147P.LIZ("FeedVideoViewManagerTag_", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ() {
        /*
            r6 = this;
            android.widget.ProgressBar r0 = r6.LJIIJ()
            int r1 = r0.getVisibility()
            r0 = 8
            if (r1 != r0) goto Ld
            return
        Ld:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.C
            if (r0 == 0) goto L7b
            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
            if (r0 == 0) goto L7b
            android.widget.ProgressBar r2 = r6.LJIIJ()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.C
            if (r0 == 0) goto L79
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r0.images
            if (r0 == 0) goto L79
            boolean r0 = r0.isEmpty()
            r1 = 1
            r0 = r0 ^ 1
            if (r0 != r1) goto L79
        L2c:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.C
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            if (r1 == 0) goto L6d
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r0.images
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.size()
        L3c:
            r2.setMax(r0)
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r2 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            r2.<init>(r0)
            java.lang.String r0 = "FeedVideoViewManager_startVideoProgress_mainHandler"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r2, r0)
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r2 = (com.ss.android.ugc.bytex.async.stack.TransmitHandler) r2
            com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer r0 = r6.s
            if (r0 != 0) goto L5c
            com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer r1 = new com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer
            java.lang.String r0 = "FeedVideoViewManager"
            r1.<init>(r0)
            r6.s = r1
        L5c:
            X.0ebN r1 = new X.0ebN
            r1.<init>()
            com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer r0 = r6.s
            if (r0 == 0) goto L6c
            r2 = 0
            r4 = 300(0x12c, double:1.48E-321)
            r0.schedule(r1, r2, r4)
        L6c:
            return
        L6d:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getDuration()
            goto L3c
        L79:
            r1 = 0
            goto L2c
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C202522146b.LJJ():void");
    }

    public final void LJIILJJIL() {
        C10LS c10ls;
        C147O c147o;
        LIZIZ();
        LIZ();
        C147H c147h = C147H.LIZ;
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        int i = AnonymousClass1477.d;
        c147h.getClass();
        int iLIZ = C147H.LIZ(i);
        this.b = Integer.valueOf(iLIZ);
        AnonymousClass1477.d = iLIZ;
        ((ArrayList) this.f.b).clear();
        this.f.notifyDataSetChanged();
        this.z = 0;
        this.A = 0;
        this.F = -1L;
        C146T c146t = new C146T(this);
        this.K = c146t;
        anonymousClass1477.LJI(c146t);
        LJJI();
        InterfaceC202542146v<?> interfaceC202542146v = AnonymousClass1477.l;
        if (interfaceC202542146v != null) {
            if ((interfaceC202542146v instanceof AbstractC202569147w) && (c147o = AnonymousClass1477.g) != null) {
                AbstractC202569147w<?, ?> operator = (AbstractC202569147w) interfaceC202542146v;
                Intrinsics.checkNotNullParameter(operator, "operator");
                if (c147o.LIZ.isEmpty() && operator.LJII()) {
                    c147o.LIZ.push(operator);
                }
            }
            interfaceC202542146v.onDestroyView();
        }
        FeedShareCommandViewModel feedShareCommandViewModel = AnonymousClass1477.n;
        InterfaceC202542146v<?> interfaceC202542146vLIZ = null;
        if (feedShareCommandViewModel != null) {
            c10ls = feedShareCommandViewModel.c;
        } else {
            c10ls = null;
        }
        C147O c147o2 = AnonymousClass1477.g;
        if (c147o2 != null) {
            interfaceC202542146vLIZ = c147o2.LIZ(AnonymousClass1477.d, c10ls);
        }
        AnonymousClass1477.l = interfaceC202542146vLIZ;
        if (interfaceC202542146vLIZ != null) {
            interfaceC202542146vLIZ.LJI(this, true);
            interfaceC202542146vLIZ.apply();
            interfaceC202542146vLIZ.LIZ();
        }
        C147O c147o3 = AnonymousClass1477.g;
        if (c147o3 != null) {
            c147o3.LIZ.clear();
        }
    }

    public final void LJJII() {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syncPlayState mRoomType = ");
        sb.append(this.T);
        sb.append(", aid = ");
        Aweme aweme = this.C;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", mCurrentPlayAweId = ");
        sb.append(this.H);
        C147P.LIZ("FeedVideoViewManagerTag_", StringBuilderCache.release(sb));
        Integer num = this.T;
        if (num != null) {
            num.intValue();
            if (!AnonymousClass1477.a.LJII() || this.H == null) {
                return;
            }
            Aweme aweme2 = this.C;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (TextUtils.equals(aid2, this.H) && TextUtils.equals(this.H, C20167913ow.LIZ.c)) {
                return;
            }
            Iterator it = ((ArrayList) this.f.b).iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (TextUtils.equals(this.H, ((Aweme) next).getAid())) {
                    LJJIIJ(this, i, 0, 0, 6);
                    return;
                }
                i = i2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, android.view.View] */
    @Override // X.AnonymousClass1495
    public final synchronized View getVideoView() {
        View view;
        view = null;
        if (this.g == null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.c), R.layout.__res_0x7f0d4540, null, false);
            }
            T t2 = callScope.getCallResult().value;
            View view2 = (View) t2;
            float fDip2Px = UIUtils.dip2Px(view2.getContext(), 10.0f);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.wji);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            RoundCornerLinearLayout roundCornerLinearLayout = (RoundCornerLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            Intrinsics.checkNotNullParameter(roundCornerLinearLayout, "<set-?>");
            this.h = roundCornerLinearLayout;
            LJIILIIL().setCornerRadius(fDip2Px);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.uf0);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            KeepSurfaceTextureView keepSurfaceTextureView = (KeepSurfaceTextureView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            Intrinsics.checkNotNullParameter(keepSurfaceTextureView, "<set-?>");
            this.i = keepSurfaceTextureView;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.uf1);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            if (LiveOuterService.LLLLLLIL().isLiveAvailable()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ufz);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                LivePlayerView livePlayerView = (LivePlayerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                Intrinsics.checkNotNullParameter(livePlayerView, "<set-?>");
                this.k = livePlayerView;
            }
            Intrinsics.checkNotNullExpressionValue(t2, "apply(...)");
            this.g = (View) t2;
        }
        View view3 = this.g;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedView");
        } else {
            view = view3;
        }
        return view;
    }

    @Override // X.AnonymousClass1495
    public final void B0() {
        AnonymousClass1478 anonymousClass1478 = this.L;
        if (anonymousClass1478 != null && !anonymousClass1478.LJIIZILJ()) {
            return;
        }
        Aweme aweme = this.C;
        if (aweme != null && aweme.isLive()) {
            return;
        }
        if (this.D) {
            C146X c146x = this.N;
            if (c146x != null) {
                c146x.LIZJ(this.E);
            }
            if (this.E) {
                Aweme aweme2 = this.C;
                if (aweme2 != null) {
                    C20167913ow.LIZ.LJIIJ(aweme2.getVideo());
                    LJFF().setVisibility(8);
                    LJ().setVisibility(0);
                    this.E = false;
                    LJJ();
                    LJIIJJI().postDelayed(new Runnable() { // from class: X.146j
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
                            if (bizMsgSynchronizer != null) {
                                bizMsgSynchronizer.LJIIJ(new C202558147l(Boolean.TRUE, null, null, 6));
                            }
                        }
                    }, 150L);
                    return;
                }
                return;
            }
            if (this.C == null) {
                return;
            }
            C20167913ow.LIZ.LJI();
            LJFF().setVisibility(0);
            LJ().setVisibility(8);
            this.E = true;
            LJJIFFI();
            LJIIJJI().postDelayed(new Runnable() { // from class: X.146k
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
                    if (bizMsgSynchronizer != null) {
                        bizMsgSynchronizer.LJIIJ(new C202558147l(Boolean.FALSE, null, null, 6));
                    }
                }
            }, 150L);
            return;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = LJIIL().findViewHolderForAdapterPosition(this.z);
        if (!(viewHolderFindViewHolderForAdapterPosition instanceof AbstractC202471144c)) {
            return;
        }
        boolean z = ((AbstractC202471144c) viewHolderFindViewHolderForAdapterPosition).e;
        C146X c146x2 = this.N;
        if (c146x2 != null) {
            c146x2.LIZJ(z);
        }
        if (z) {
            Aweme aweme3 = this.C;
            if (aweme3 == null) {
                return;
            }
            Set<C146V> set = C202472144d.LIZ;
            Iterator<C146V> it = C202472144d.LIZ.iterator();
            while (it.hasNext()) {
                it.next().C0(aweme3);
            }
            LJFF().setVisibility(8);
            LJ().setVisibility(0);
            LJJ();
            LJIIJJI().postDelayed(new Runnable() { // from class: X.146l
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
                    if (bizMsgSynchronizer != null) {
                        bizMsgSynchronizer.LJIIJ(new C202558147l(Boolean.TRUE, null, null, 6));
                    }
                }
            }, 150L);
            return;
        }
        Aweme aweme4 = this.C;
        if (aweme4 == null) {
            return;
        }
        Set<C146V> set2 = C202472144d.LIZ;
        Iterator<C146V> it2 = C202472144d.LIZ.iterator();
        while (it2.hasNext()) {
            it2.next().LLZLL(aweme4);
        }
        LJFF().setVisibility(0);
        LJ().setVisibility(8);
        LJJIFFI();
        LJIIJJI().postDelayed(new Runnable() { // from class: X.146m
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
                if (bizMsgSynchronizer != null) {
                    bizMsgSynchronizer.LJIIJ(new C202558147l(Boolean.FALSE, null, null, 6));
                }
            }
        }, 150L);
    }

    @Override // X.AnonymousClass1495
    public final void F1(boolean z) {
        this.f4142t = z;
    }

    @Override // X.InterfaceC202592148t
    public final void Cb(C1ISG c1isg) {
        this.L = c1isg;
        AnonymousClass1477.a.LJIIJJI(c1isg);
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        C147P.LIZ("FeedVideoViewManagerTag_", "showLoadError");
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
        C147P.LIZ("FeedVideoViewManagerTag_", "showLoadLatestLoading");
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        C147P.LIZ("FeedVideoViewManagerTag_", "showLoadMoreError");
    }

    @Override // X.C0G67
    public final void LJJJJL(PageDataParam pageDataParam) {
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
        if (bizMsgSynchronizer != null) {
            bizMsgSynchronizer.LJIILIIL(pageDataParam);
        }
    }

    public static boolean LJIILL(View view) {
        if (view == null) {
            return false;
        }
        int id = view.getId();
        Object tag = view.getTag(id);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (tag != null) {
            long jLongValue = jCurrentTimeMillis - ((Long) tag).longValue();
            if (1 <= jLongValue && jLongValue < 500) {
                return true;
            }
        }
        view.setTag(id, Long.valueOf(jCurrentTimeMillis));
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(int r4) {
        /*
            r3 = this;
            java.lang.String r1 = "FeedVideoViewManagerTag_"
            java.lang.String r0 = "sendFeedQueryRequest"
            X.C147P.LIZ(r1, r0)
            java.lang.Integer r0 = r3.T
            if (r0 == 0) goto L32
            r0.intValue()
            java.lang.Integer r0 = r3.T
            r2 = 1
            if (r0 == 0) goto L33
            X.147H r1 = X.C147H.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.intValue()
            boolean r0 = r1.LLLIIIIL(r0)
            if (r0 == 0) goto L33
            X.147k r1 = new X.147k
            r1.<init>()
            r1.LIZ = r4
            r1.LIZIZ = r2
        L2b:
            X.146v<?> r0 = X.AnonymousClass1477.l
            if (r0 == 0) goto L32
            r0.LJIIIZ(r4, r1, r2)
        L32:
            return
        L33:
            X.147d r1 = new X.147d
            r1.<init>()
            r1.LIZ = r4
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C202522146b.LJIL(int):void");
    }

    public final void LJJIII(String aid) {
        String aid2;
        List<Aweme> list;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Aweme aweme = this.C;
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        if (TextUtils.equals(aid, aid2)) {
            return;
        }
        C202482144n c202482144n = this.f;
        if (c202482144n != null && (list = c202482144n.b) != null) {
            Iterator it = ((ArrayList) list).iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (TextUtils.equals(aid, ((Aweme) next).getAid())) {
                    LIZIZ();
                    LIZ();
                    int i3 = this.z;
                    if (i != i3) {
                        LJIJJLI(i3, i);
                    } else {
                        LJJIIJ(this, i, 0, 0, 6);
                    }
                }
                i = i2;
            }
        }
        BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
        if (bizMsgSynchronizer != null) {
            bizMsgSynchronizer.LJIIJ(new C202558147l(Boolean.TRUE, null, null, 6));
        }
    }

    @Override // X.AnonymousClass1495
    public final void LLLZ(boolean z) {
        if (!FsFloatWindowExp.LIZ() || this.n == null) {
            return;
        }
        if (z) {
            LJIILLIIL(LJI(), false);
            LJIILLIIL(LIZJ(), false);
            LJIILLIIL(LIZLLL(), false);
            LJIILLIIL(LJIIJ(), false);
            return;
        }
        C2193408bp.LIZ(LJI());
        C2193408bp.LIZ(LIZJ());
        C2193408bp.LIZ(LIZLLL());
        C2193408bp.LIZ(LJIIJ());
    }

    @Subscribe
    public final void onEvent(C1656760t6d event) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent SlidesPhotoPositionChangeEvent position = ");
        sb.append(event.LIZJ);
        C147P.LIZ("FeedVideoViewManagerTag_", StringBuilderCache.release(sb));
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = LJIIL().findViewHolderForAdapterPosition(this.z);
        if (viewHolderFindViewHolderForAdapterPosition instanceof C146H) {
            C146H c146h = (C146H) viewHolderFindViewHolderForAdapterPosition;
            int iAbs = Math.abs(event.LIZJ - c146h.o);
            int i = event.LIZJ;
            boolean z = true;
            if (iAbs != 1) {
                z = false;
            }
            C202521146a c202521146a = c146h.j;
            c202521146a.LIZJ = z;
            c202521146a.LIZ.LIZLLL = z;
            c146h.i.setCurrentItem(i, z);
            LJIIJ().setProgress(event.LIZJ);
            C146I c146i = c146h.r;
            c146i.g = false;
            c146i.i = 0L;
            c146i.getClass();
            QmiHandler.removeMessages2(c146i.a, 10001);
            BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
            if (bizMsgSynchronizer != null) {
                bizMsgSynchronizer.LJI();
            }
        }
    }

    @Override // X.AnonymousClass1495
    public final void ld(View view) {
        InterfaceC202542146v<?> interfaceC202542146v;
        AnonymousClass1478 anonymousClass1478 = this.L;
        if (anonymousClass1478 != null && !anonymousClass1478.LJIIZILJ()) {
            if (FeedShareKevaHelper.LIZ().getBoolean("key_screen_once", true)) {
                FeedShareKevaHelper.LIZ().storeBoolean("key_screen_once", false);
                DmtToast.makeNeutralToast(ActivityStack.getValidTopActivity(), R.string.__res_0x7f11340d).show();
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_co_play_share_slide_toast", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.feedliveshare.view.FeedVideoViewManager", "com.ss.android.ugc.aweme.feedliveshare.view.FeedVideoViewManager", "fsFloatWindowChangeLastVideo", "(Landroid/view/View;)V", "0");
                return;
            }
            return;
        }
        if (!LJIILL(view) && this.w) {
            if (this.z == 0 && (interfaceC202542146v = AnonymousClass1477.l) != null && !interfaceC202542146v.LIZJ()) {
                return;
            }
            int i = this.z;
            if (i == 0) {
                LIZIZ();
                LIZ();
                if (this.r != null) {
                    LJII().setVisibility(8);
                }
                ((ArrayList) this.f.b).clear();
                this.f.notifyDataSetChanged();
                this.z = 0;
                this.A = 0;
                this.F = -1L;
                C14K1.a.getClass();
                C14K1.b = null;
                LJIL(1);
                LJJI();
            } else {
                this.y = true;
                LJIJJLI(i, i - 1);
                C146X c146x = this.N;
                if (c146x != null) {
                    c146x.LJ();
                }
            }
            System.currentTimeMillis();
        }
    }

    @Override // X.AnonymousClass1495
    public final void P(boolean z) {
        if (!FsFloatWindowExp.LIZ() || this.n == null) {
            return;
        }
        LJI().setVisibility(0);
        LJIILLIIL(LIZJ(), true);
        LIZJ().setVisibility(0);
        LJIILLIIL(LIZLLL(), true);
        LIZLLL().setVisibility(0);
        Aweme aweme = this.C;
        if (aweme != null && !aweme.isLive()) {
            LJIILLIIL(LJIIJ(), true);
            LJIIJ().setVisibility(0);
        }
        if (this.G) {
            LJI().setVisibility(0);
            LJFF().setVisibility(8);
            if (z) {
                LJIILLIIL(LJ(), true);
            }
            LJ().setVisibility(0);
            return;
        }
        if (!this.D && LJII().getVisibility() != 0) {
            if (LJIIL().findViewHolderForAdapterPosition(this.z) instanceof C202484144p) {
                LJFF().setVisibility(8);
                if (z) {
                    LJIILLIIL(LJ(), true);
                }
                LJ().setVisibility(0);
                return;
            }
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = LJIIL().findViewHolderForAdapterPosition(this.z);
            if (viewHolderFindViewHolderForAdapterPosition == null) {
                LJFF().setVisibility(8);
                if (z) {
                    LJIILLIIL(LJ(), true);
                }
                LJ().setVisibility(0);
                return;
            }
            if (!(viewHolderFindViewHolderForAdapterPosition instanceof AbstractC202471144c)) {
                return;
            }
            if (((AbstractC202471144c) viewHolderFindViewHolderForAdapterPosition).e) {
                LJ().setVisibility(8);
                if (z) {
                    LJIILLIIL(LJFF(), true);
                }
                LJFF().setVisibility(0);
                return;
            }
            LJFF().setVisibility(8);
            if (z) {
                LJIILLIIL(LJ(), true);
            }
            LJ().setVisibility(0);
            return;
        }
        LJI().setVisibility(0);
        if (this.E) {
            LJ().setVisibility(8);
            if (z) {
                LJIILLIIL(LJFF(), true);
            }
            LJFF().setVisibility(0);
            return;
        }
        LJFF().setVisibility(8);
        if (z) {
            LJIILLIIL(LJ(), true);
        }
        LJ().setVisibility(0);
    }

    @Override // X.AnonymousClass1495
    public final void Ym(View view) {
        InterfaceC202542146v<?> interfaceC202542146v;
        AnonymousClass1478 anonymousClass1478 = this.L;
        if (anonymousClass1478 != null && !anonymousClass1478.LJIIZILJ()) {
            String uid = C10W6.LIZJ().getUid();
            Lazy lazy = FeedShareKevaHelper.LIZ;
            if (uid != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(uid);
                sb.append("_key_share_feed_scroll_guide_from_click");
                if (FeedShareKevaHelper.LIZ().getInt(StringBuilderCache.release(sb), 0) < 3) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(uid);
                    sb2.append("_key_share_feed_scroll_guide_from_click");
                    String strRelease = StringBuilderCache.release(sb2);
                    FeedShareKevaHelper.LIZ().storeInt(strRelease, FeedShareKevaHelper.LIZ().getInt(strRelease, 0) + 1);
                    DmtToast.makeNeutralToast(ActivityStack.getValidTopActivity(), R.string.__res_0x7f11340d).show();
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("show_co_play_share_slide_toast", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.feedliveshare.view.FeedVideoViewManager", "com.ss.android.ugc.aweme.feedliveshare.view.FeedVideoViewManager", "fsFloatWindowChangeNextVideo", "(Landroid/view/View;)V", "0");
                    return;
                }
                return;
            }
            return;
        }
        if (!LJIILL(view) && this.w) {
            if (this.f.getItemCount() == this.z + 1 && (interfaceC202542146v = AnonymousClass1477.l) != null && !interfaceC202542146v.LJIIIIZZ()) {
                return;
            }
            if (this.f.getItemCount() == this.z + 1) {
                if (this.D || this.G) {
                    this.C = null;
                    LIZIZ();
                    LIZ();
                }
                LJJI();
                InterfaceC202542146v<?> interfaceC202542146v2 = AnonymousClass1477.l;
                if (interfaceC202542146v2 != null) {
                    interfaceC202542146v2.LJIIIZ(4, null, true);
                }
            } else if (!this.D && !this.G && LJII().getVisibility() != 0) {
                C147P.LIZ("FeedVideoViewManagerTag_", "mNextButton currentPosition = " + this.z);
                LJIILIIL().setBackground(ContextCompat.getDrawable(this.c, R.drawable.__res_0x7f081f16));
                int i = this.z;
                LJIJJLI(i, i + 1);
                this.y = true;
            } else {
                int i2 = this.z;
                LJIJJLI(i2, i2 + 1);
                this.y = true;
            }
            C146X c146x = this.N;
            if (c146x != null) {
                c146x.LIZ();
            }
            System.currentTimeMillis();
        }
    }

    public final void LJIILLIIL(final View view, final boolean z) {
        float f;
        if (!z && view.getVisibility() == 8) {
            return;
        }
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
            f2 = 1.0f;
        } else {
            f = 1.0f;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, f2);
        alphaAnimation.setDuration(250L);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.146S
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                if (!z) {
                    view.setVisibility(8);
                }
                if (Intrinsics.areEqual(view, this.LJIIJ())) {
                    if (!z) {
                        this.LJJIFFI();
                    } else {
                        this.LJJ();
                    }
                }
            }
        });
        view.startAnimation(alphaAnimation);
    }

    public final void LJIJJLI(int i, final int i2) {
        if (i2 == this.B) {
            return;
        }
        try {
            if (Math.abs(i - i2) <= 1 && !this.D && !this.G && LJII().getVisibility() != 0) {
                LJIIL().smoothScrollToPosition(i2);
                this.B = i2;
                return;
            }
            LJII().setVisibility(8);
            LIZIZ();
            LIZ();
            if (i2 <= i) {
                if (i > i2) {
                    LJIIL().scrollToPosition(i2 + 1);
                }
            } else {
                LJIIL().scrollToPosition(i2 - 1);
            }
            LJIIJJI().postDelayed(new Runnable() { // from class: X.146g
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C202522146b c202522146b = this.a;
                    if (c202522146b.d != null) {
                        c202522146b.LJIIL().smoothScrollToPosition(i2);
                        this.a.B = i2;
                    }
                }
            }, 300L);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.v.fee81", "scr1t", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRefreshResult list = ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", hasMore = ");
        sb.append(z);
        C147P.LIZ("FeedVideoViewManagerTag_", StringBuilderCache.release(sb));
        if (list != null) {
            int awemeType = -1;
            if (AnonymousClass1477.a.LJIIIIZZ()) {
                AnonymousClass1487 anonymousClass1487 = AnonymousClass1477.r;
                if (anonymousClass1487 != null) {
                    Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                    if (aweme != null) {
                        awemeType = aweme.getAwemeType();
                    }
                    anonymousClass1487.LIZLLL(awemeType);
                }
            } else {
                AnonymousClass1487 anonymousClass14872 = AnonymousClass1477.r;
                if (anonymousClass14872 != null) {
                    Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                    if (aweme2 != null) {
                        awemeType = aweme2.getAwemeType();
                    }
                    anonymousClass14872.LJ(awemeType);
                }
            }
            C202482144n c202482144n = this.f;
            synchronized (c202482144n) {
                AnonymousClass1477.LIZJ(list);
                ((ArrayList) c202482144n.b).clear();
                ((ArrayList) c202482144n.b).addAll(list);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((Aweme) it.next()).getAwemeType()));
                }
                arrayList.toString();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Aweme) it2.next()).getAid());
                }
                if (SettingsManager.getInstance().getBooleanValue("feed_share_long_video_fix", true)) {
                    C202522146b c202522146b = c202482144n.a;
                    if (!c202522146b.D && !c202522146b.G && c202522146b.LJII().getVisibility() != 0) {
                        c202482144n.notifyDataSetChanged();
                    }
                } else {
                    c202482144n.notifyDataSetChanged();
                }
                C20168113oy.LIZ(list);
                C20168113oy.LIZIZ(list);
            }
            if (SettingsManager.getInstance().getBooleanValue("feed_share_long_video_fix", true)) {
                if (!this.D) {
                    LJIIJJI().postDelayed(new Runnable() { // from class: X.146n
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (AnonymousClass1477.a.LJIIIIZZ()) {
                                C202522146b.LJJIIJ(this.a, 0, 0, 0, 6);
                            } else {
                                this.a.LJJII();
                            }
                        }
                    }, 100L);
                }
            } else if (AnonymousClass1477.a.LJIIIIZZ()) {
                LJJIIJ(this, 0, 0, 0, 6);
            } else {
                LJJII();
            }
            LJIIJJI().postDelayed(new Runnable() { // from class: X.146o
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DmtStatusView dmtStatusView = this.a.u;
                    if (dmtStatusView != null) {
                        dmtStatusView.reset(true);
                    }
                }
            }, 800L);
        }
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
        Integer numValueOf;
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadMoreResult list = ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", hasMore = ");
        sb.append(z);
        C147P.LIZ("FeedVideoViewManagerTag_", StringBuilderCache.release(sb));
        if (list != null) {
            final C202482144n c202482144n = this.f;
            synchronized (c202482144n) {
                AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                AnonymousClass1477.LIZJ(list);
                c202482144n.a.w = false;
                CollectionsKt__CollectionsKt.emptyList();
                HashSet hashSet = new HashSet();
                Iterator it = ((ArrayList) c202482144n.b).iterator();
                while (it.hasNext()) {
                    Aweme aweme = (Aweme) it.next();
                    if (aweme.getVideo() != null && (aid = aweme.getAid()) != null) {
                        hashSet.add(aid);
                    }
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!CollectionsKt___CollectionsKt.contains(hashSet, ((Aweme) obj).getAid())) {
                        arrayList.add(obj);
                    }
                }
                if (((ArrayList) c202482144n.b).size() > 0 && list.size() > 0 && !Intrinsics.areEqual(((Aweme) ((ArrayList) c202482144n.b).get(0)).getAid(), list.get(0).getAid())) {
                    ((ArrayList) c202482144n.b).set(0, list.get(0));
                    c202482144n.notifyItemChanged(0);
                } else {
                    int itemCount = c202482144n.getItemCount();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.addAll(c202482144n.b);
                    arrayList2.addAll(list);
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) C202482144n.LLLLIL(arrayList2, AFLambdaS353S0000000_1.get$arr$(290)));
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("addItems videoDataList = ");
                    List<Aweme> list2 = c202482144n.b;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator it2 = ((ArrayList) list2).iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(Integer.valueOf(((Aweme) it2.next()).getAwemeType()));
                    }
                    sb2.append(arrayList3);
                    sb2.append("newAwemeList = ");
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
                    Iterator it3 = mutableList.iterator();
                    while (it3.hasNext()) {
                        arrayList4.add(Integer.valueOf(((Aweme) it3.next()).getAwemeType()));
                    }
                    sb2.append(arrayList4);
                    sb2.append("videoDataList 1= ");
                    List<Aweme> list3 = c202482144n.b;
                    ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                    Iterator it4 = ((ArrayList) list3).iterator();
                    while (it4.hasNext()) {
                        arrayList5.add(((Aweme) it4.next()).getAid());
                    }
                    sb2.append(arrayList5);
                    sb2.append("newAwemeList 1= ");
                    ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
                    Iterator it5 = mutableList.iterator();
                    while (it5.hasNext()) {
                        arrayList6.add(((Aweme) it5.next()).getAid());
                    }
                    sb2.append(arrayList6);
                    IMLog.i("FeedVideoViewAdapter", sb2.toString());
                    int size = ((ArrayList) c202482144n.b).size() - itemCount;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("addItems videos = ");
                    ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it6 = list.iterator();
                    while (it6.hasNext()) {
                        arrayList7.add(((Aweme) it6.next()).getAid());
                    }
                    sb3.append(arrayList7);
                    sb3.append("addItems videosType = ");
                    ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it7 = list.iterator();
                    while (it7.hasNext()) {
                        arrayList8.add(Integer.valueOf(((Aweme) it7.next()).getAwemeType()));
                    }
                    sb3.append(arrayList8);
                    sb3.append("videosNUll = ");
                    ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it8 = list.iterator();
                    while (it8.hasNext()) {
                        arrayList9.add(((Aweme) it8.next()).getVideo());
                    }
                    sb3.append(arrayList9);
                    sb3.append("diffPos:");
                    sb3.append(size);
                    sb3.append(" = videoDataSet.size:");
                    sb3.append(mutableList.size());
                    sb3.append(" - pos:");
                    sb3.append(itemCount);
                    IMLog.i("FeedVideoViewAdapter", sb3.toString());
                    new ALambdaS561S0200000_36(c202482144n, (C202482144n) mutableList, (List<Aweme>) 80).invoke();
                    Looper looperMyLooper = Looper.myLooper();
                    if (looperMyLooper != null) {
                        TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
                        QmiHandler.setName2(transmitHandler, "FeedVideoViewAdapter_addItems");
                        transmitHandler.postDelayed(new Runnable() { // from class: X.146i
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                IMLog.i("FeedVideoViewAdapter", "addItems, videoViewManager.canChangeVideo = true");
                                c202482144n.a.w = true;
                            }
                        }, 800L);
                    }
                    C20168113oy.LIZ(arrayList);
                    C20168113oy.LIZIZ(arrayList);
                }
            }
            DmtStatusView dmtStatusView = this.u;
            if (dmtStatusView != null) {
                dmtStatusView.reset(true);
            }
            AnonymousClass1478 anonymousClass1478 = this.L;
            if (anonymousClass1478 != null && anonymousClass1478.LJIJJ()) {
                LJIIJJI().postDelayed(new Runnable() { // from class: X.146q
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJII();
                    }
                }, 100L);
            } else {
                LJJII();
            }
        }
    }

    @Override // X.InterfaceC202594148v
    public final void LJIJ(int i, List list, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHostOperatorChanged position: ");
        sb.append(i);
        sb.append(" currentPosition = ");
        sb.append(this.z);
        C147P.LIZ("FeedVideoViewManagerTag_", StringBuilderCache.release(sb));
        onRefreshResult(list, z);
        this.z = i;
        this.A = i;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.146t] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0eVz] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.146Q] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.144X] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0XzI] */
    public C202522146b(String str, Integer num, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = str;
        this.b = num;
        this.c = context;
        this.f = new C202482144n(this);
        this.w = true;
        this.B = -1;
        this.F = -1L;
        this.f4139O = new InterfaceC1095090eUi() { // from class: X.0eVz
            @Override // X.InterfaceC1095090eUi
            public final void LIZ(Pair<Integer, FeedShareCommandParams> pair) {
                Integer first;
                if (pair != null && (first = pair.getFirst()) != null) {
                    if (first.intValue() == 2) {
                        this.LIZ.LJIILJJIL();
                    } else {
                        if (first.intValue() == 3 || first.intValue() == 5 || first.intValue() == 0) {
                            return;
                        }
                        first.intValue();
                    }
                }
            }
        };
        this.P = new InterfaceC202478144j() { // from class: X.146Q
            @Override // X.InterfaceC202478144j
            public final void onRenderFirstFrame(String str2) {
                Integer numValueOf;
                String aid;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRenderFirstFrame mHasRenderFirstFrame = ");
                sb.append(this.LIZ.f4138J);
                C147P.LIZ("FeedVideoViewManagerTag_", StringBuilderCache.release(sb));
                DmtStatusView dmtStatusView = this.LIZ.u;
                if (dmtStatusView != null) {
                    dmtStatusView.reset();
                }
                C202522146b c202522146b = this.LIZ;
                if (c202522146b.F > 0) {
                    Aweme aweme = c202522146b.C;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(str2, aid)) {
                        C202522146b c202522146b2 = this.LIZ;
                        c202522146b2.A = c202522146b2.z;
                        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ.F;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onRenderFirstFrame waitTime = ");
                        sb2.append(jCurrentTimeMillis);
                        C147P.LIZ("FeedVideoViewManagerTag_", StringBuilderCache.release(sb2));
                        C146X c146x = this.LIZ.N;
                        if (c146x != null) {
                            c146x.LIZIZ(jCurrentTimeMillis, true);
                        }
                        this.LIZ.F = -1L;
                    }
                }
                C202522146b c202522146b3 = this.LIZ;
                C146X c146x2 = c202522146b3.N;
                if (c146x2 != null) {
                    Aweme aweme2 = c202522146b3.C;
                    if (aweme2 != null) {
                        numValueOf = Integer.valueOf(aweme2.getAwemeType());
                    } else {
                        numValueOf = null;
                    }
                    c146x2.LIZLLL(numValueOf);
                }
                View view = this.LIZ.g;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedView");
                    view = null;
                }
                view.setAlpha(1.0f);
                this.LIZ.f4138J = true;
                BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
                if (bizMsgSynchronizer != null && (bizMsgSynchronizer.LIZIZ instanceof OperatorSyncNotifier)) {
                    bizMsgSynchronizer.LJIIJ(new C202558147l(Boolean.TRUE, null, null, 6));
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:38:0x0091  */
            @Override // X.InterfaceC202478144j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onPlayCompleted(java.lang.String r11) {
                /*
                    Method dump skipped, instructions count: 260
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C146Q.onPlayCompleted(java.lang.String):void");
            }

            @Override // X.InterfaceC202478144j
            public final void LIZ(int i, int i2, View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                C202522146b.LJIJI(this.LIZ, view, null, i, i2, 18);
            }
        };
        this.Q = new OnUIPlayListener() { // from class: X.144X
            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str2, long j, int i) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str2, j, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str2, long j) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str2, j);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str2, boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, str2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str2, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str2, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str2, boolean z) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str2, boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str2, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str2, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str2, ManualResolution manualResolution, int i) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str2, manualResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str2, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str2, barrageMaskData);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str2) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str2, int i) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str2, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str2) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str2, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str2, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str2, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str2, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPause(String str2) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepare(String str2) {
                OnUIPlayListener.CC.$default$onPlayPrepare(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str2) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str2, long j, long j2) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str2, j, j2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str2, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str2, j, j2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str2) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str2) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str2, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str2, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2, jSONObject, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayerInternalEvent(String str2, int i, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str2, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str2) {
                OnUIPlayListener.CC.$default$onPlaying(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreRenderSessionMissed(String str2) {
                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str2) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(String str2, PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str2, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str2) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str2) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str2, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str2, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str2, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str2, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekEnd(String str2, boolean z) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekStart(String str2, int i, float f) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str2, i, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str2, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str2, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str2, IResolution iResolution, int i) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str2, iResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str2, int i, int i2) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str2, i, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str2) {
                String aid;
                Integer numValueOf;
                Aweme aweme = this.a.C;
                String strLJJII = null;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (TextUtils.equals(str2, aid)) {
                    Aweme aweme2 = this.a.C;
                    if (aweme2 != null) {
                        numValueOf = Integer.valueOf(aweme2.getAwemeType());
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf != null && numValueOf.intValue() == 128) {
                        C202522146b c202522146b = this.a;
                        Aweme aweme3 = c202522146b.C;
                        if (!AnonymousClass1477.a.LJIIIIZZ()) {
                            return;
                        }
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FeedVideoViewManager$autoPlayNextEpisodeAweme$1(aweme3, c202522146b, null), 2, null);
                        return;
                    }
                }
                C202522146b c202522146b2 = this.a;
                if (!c202522146b2.D || !c202522146b2.f4142t) {
                    return;
                }
                int itemCount = c202522146b2.f.getItemCount();
                C202522146b c202522146b3 = this.a;
                if (itemCount <= c202522146b3.z + 1) {
                    return;
                }
                AnonymousClass1478 anonymousClass1478 = c202522146b3.L;
                if (anonymousClass1478 != null) {
                    strLJJII = anonymousClass1478.LJJII();
                }
                if (!Intrinsics.areEqual(strLJJII, C10W6.LIZJ().getUid())) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPlayCompleted currentPosition = ");
                sb.append(this.a.z);
                C147P.LIZ("FeedVideoViewManagerTag_", StringBuilderCache.release(sb));
                C202522146b c202522146b4 = this.a;
                if (c202522146b4.w) {
                    int i = c202522146b4.z;
                    c202522146b4.LJIJJLI(i, i + 1);
                    this.a.y = true;
                    return;
                }
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == null) {
                    return;
                }
                final C202522146b c202522146b5 = this.a;
                TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
                QmiHandler.setName2(transmitHandler, "FeedVideoViewManager$preLoadVideoUIPlayListener$1_onPlayCompleted");
                transmitHandler.postDelayed(new Runnable() { // from class: X.144Y
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C202522146b c202522146b6 = c202522146b5;
                        int i2 = c202522146b6.z;
                        c202522146b6.LJIJJLI(i2, i2 + 1);
                        c202522146b5.y = true;
                    }
                }, 800L);
            }
        };
        this.R = new OnUIPlayListener() { // from class: X.0XzI
            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str2, long j, int i) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str2, j, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str2, long j) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str2, j);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str2, boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, str2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str2, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str2, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str2, boolean z) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str2, boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str2, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str2, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str2, ManualResolution manualResolution, int i) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str2, manualResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str2, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str2, barrageMaskData);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str2) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str2, int i) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str2, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str2) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str2, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str2, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str2, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str2, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPause(String str2) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepare(String str2) {
                OnUIPlayListener.CC.$default$onPlayPrepare(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str2) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str2, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str2, j, j2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str2) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str2) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str2, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str2, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2, jSONObject, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayerInternalEvent(String str2, int i, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str2, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str2) {
                OnUIPlayListener.CC.$default$onPlaying(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreRenderSessionMissed(String str2) {
                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str2) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(String str2, PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str2, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str2) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str2) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str2, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str2, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str2, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str2, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekEnd(String str2, boolean z) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekStart(String str2, int i, float f) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str2, i, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str2, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str2, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str2, IResolution iResolution, int i) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str2, iResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str2, int i, int i2) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str2, i, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(String str2, long j, long j2) {
                String aid;
                Aweme aweme = this.a.C;
                Integer numValueOf = null;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(str2, aid)) {
                    AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                    Aweme aweme2 = this.a.C;
                    if (aweme2 != null) {
                        numValueOf = Integer.valueOf(aweme2.getAwemeType());
                    }
                    AnonymousClass1477.LJIILJJIL((int) j, numValueOf, str2);
                }
            }
        };
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, BalanceExecutionNormalLow.ID));
        this.U = true;
        this.W = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 159));
        this.f4140X = new C148S() { // from class: X.146t
            /* JADX WARN: Removed duplicated region for block: B:217:0x04a3  */
            @Override // X.C148S
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJII(com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg r20) {
                /*
                    Method dump skipped, instructions count: 1190
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C202540146t.LJII(com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg):void");
            }
        };
    }

    public final void LJIJJ(RecyclerView.ViewHolder viewHolder, int i, int i2) {
        Video video;
        Video video2;
        C147P.LIZ("FeedVideoViewManagerTag_", "resizeVideoSizeAndTryPlay real startPlay");
        if (viewHolder instanceof C202476144h) {
            Aweme aweme = this.C;
            if (aweme != null && (video2 = aweme.getVideo()) != null) {
                C202476144h c202476144h = (C202476144h) viewHolder;
                LJIJI(this, c202476144h.k, c202476144h.f, video2.getWidth(), video2.getHeight(), 16);
            } else {
                return;
            }
        } else if (viewHolder instanceof C146H) {
            Aweme aweme2 = this.C;
            if (aweme2 != null && (video = aweme2.getVideo()) != null) {
                C146H c146h = (C146H) viewHolder;
                LJIJI(this, c146h.i, c146h.f, video.getWidth(), video.getHeight(), 16);
            } else {
                return;
            }
        }
        DmtStatusView dmtStatusView = this.u;
        if (dmtStatusView != null) {
            dmtStatusView.reset(true);
        }
        Aweme aweme3 = this.C;
        if (aweme3 == null) {
            return;
        }
        Set<C146V> set = C202472144d.LIZ;
        Iterator<C146V> it = C202472144d.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LLJJIJI(i, i2, aweme3);
        }
        LJFF().setVisibility(8);
        LJ().setVisibility(0);
        if (LJI().getVisibility() == 0) {
            Aweme aweme4 = this.C;
            if (aweme4 != null && !aweme4.isLive()) {
                LJIIJ().setVisibility(0);
                LJJIFFI();
                LJJ();
            } else {
                Aweme aweme5 = this.C;
                if (aweme5 != null && aweme5.isLive()) {
                    LJIIJ().setVisibility(8);
                    LJJIFFI();
                }
            }
        }
        if (this.y) {
            BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
            if (bizMsgSynchronizer != null) {
                bizMsgSynchronizer.LJIIJ(new C202558147l(null, Boolean.TRUE, null, 5));
            }
            this.y = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x0480  */
    /* JADX WARN: Type inference failed for: r0v120, types: [T, kotlin.Unit] */
    @Override // X.AnonymousClass1495
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Mq(android.os.Bundle r22, X.C1815080xDz r23, X.C149A r24) {
        /*
            Method dump skipped, instructions count: 1365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C202522146b.Mq(android.os.Bundle, X.0xDz, X.149A):void");
    }

    public final void LJIIZILJ(String fromAwemeId, Aweme aweme, String toAwemeId, int i, int i2) {
        Intrinsics.checkNotNullParameter(fromAwemeId, "fromAwemeId");
        Intrinsics.checkNotNullParameter(toAwemeId, "toAwemeId");
        if (aweme == null) {
            AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
            FeedShareCommandViewModel feedShareCommandViewModel = AnonymousClass1477.n;
            if (feedShareCommandViewModel != null) {
                feedShareCommandViewModel.al1(new FeedShareAwemeSimpleInfo(Long.valueOf(Long.parseLong(toAwemeId)), i2), this.a, new ALambdaS28S1101000_40(this, i, toAwemeId, 2));
                return;
            }
            return;
        }
        LIZIZ();
        LIZ();
        AnonymousClass1477 anonymousClass14772 = AnonymousClass1477.a;
        InterfaceC202542146v<?> interfaceC202542146v = AnonymousClass1477.l;
        if (interfaceC202542146v != null) {
            interfaceC202542146v.LJIIJ(i, aweme);
        }
        LJJIII(toAwemeId);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJIIJ(X.C202522146b r9, int r10, int r11, int r12, int r13) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C202522146b.LJJIIJ(X.146b, int, int, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006b, code lost:
    
        if ((r15 / r16) == 1.7777778f) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006d, code lost:
    
        r12.LJIILIIL().setBackground(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0074, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0079, code lost:
    
        if ((r0 / r0) == 0.5625f) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0097, code lost:
    
        r12.LJIILIIL().setBackground(androidx.core.content.ContextCompat.getDrawable(r12.c, com.ss.android.ugc.aweme.R.drawable.__res_0x7f081f16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a7, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJI(final X.C202522146b r12, android.view.View r13, com.ss.android.ugc.aweme.base.ui.AnimatedImageView r14, int r15, int r16, int r17) {
        /*
            r7 = r14
            r0 = r17 & 2
            r2 = 0
            if (r0 == 0) goto L7
            r7 = r2
        L7:
            r0 = r17 & 16
            if (r0 == 0) goto L94
            r3 = 1
        Lc:
            r12.getClass()
            android.util.DisplayMetrics r1 = new android.util.DisplayMetrics
            r1.<init>()
            kotlin.Lazy r0 = r12.S
            java.lang.Object r0 = r0.getValue()
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            android.view.Display r0 = r0.getDefaultDisplay()
            r0.getMetrics(r1)
            int r4 = r1.widthPixels
            r9 = r16
            r8 = r15
            boolean r11 = X.C202483144o.LIZ(r8, r9)
            boolean r0 = r12.V
            r6 = r13
            if (r11 == r0) goto L3d
            if (r3 == 0) goto L3d
            r12.V = r11
            X.146e r0 = new X.146e
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r6, r0)
        L3d:
            r5 = 1058013184(0x3f100000, float:0.5625)
            if (r11 == 0) goto L82
            android.content.Context r1 = r12.c
            r0 = 1098907648(0x41800000, float:16.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            int r0 = (int) r0
            int r4 = r4 - r0
            float r0 = (float) r4
            float r0 = r0 * r5
        L4d:
            int r3 = (int) r0
            com.ss.android.ugc.aweme.feedliveshare.view.FsFloatWindowRecyclerview r1 = r12.LJIIL()
            int r0 = r12.z
            r1.findViewHolderForAdapterPosition(r0)
            if (r4 <= r3) goto L7c
            X.144q r10 = new X.144q
            r10.<init>(r3, r4)
        L5e:
            X.C202483144o.LIZJ(r6, r7, r8, r9, r10, r11)
            if (r11 == 0) goto L75
            float r1 = (float) r8
            float r0 = (float) r9
            float r1 = r1 / r0
            r0 = 1071877689(0x3fe38e39, float:1.7777778)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L97
        L6d:
            com.ss.android.ugc.aweme.feedliveshare.view.RoundCornerLinearLayout r0 = r12.LJIILIIL()
            r0.setBackground(r2)
            return
        L75:
            float r0 = (float) r8
            float r0 = r0 / r0
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 != 0) goto L97
            goto L6d
        L7c:
            X.144q r10 = new X.144q
            r10.<init>(r4, r3)
            goto L5e
        L82:
            android.content.Context r1 = r12.c
            r0 = 1125122048(0x43100000, float:144.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            int r4 = (int) r0
            android.content.Context r1 = r12.c
            r0 = 1132462080(0x43800000, float:256.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            goto L4d
        L94:
            r3 = 0
            goto Lc
        L97:
            com.ss.android.ugc.aweme.feedliveshare.view.RoundCornerLinearLayout r2 = r12.LJIILIIL()
            android.content.Context r1 = r12.c
            r0 = 2131238678(0x7f081f16, float:1.8093641E38)
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            r2.setBackground(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C202522146b.LJIJI(X.146b, android.view.View, com.ss.android.ugc.aweme.base.ui.AnimatedImageView, int, int, int):void");
    }
}
