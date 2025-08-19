package X;

import Y.ACListenerS61S0100000_24;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.video.AdVideoBrandPresenter$onRequestData$1;
import com.ss.android.ugc.aweme.ad.video.AdVideoRootModule;
import com.ss.android.ugc.aweme.ad.video.utils.AdVideoBrandNetworkUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.player.sdk.api.OnPlayerPreparedListener;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.resolution.ResolutionWrapper;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.145N, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C145N extends QPresenter {
    public final LifecycleOwner a;
    public final int b;
    public final Lazy c;
    public boolean d;
    public int e;
    public VideoSurfaceHolderImpl f;
    public C145Q g;
    public Query h;
    public FrameLayout i;
    public long j;
    public C1682040tlP k;
    public CoroutineScope l;

    /* renamed from: m, reason: collision with root package name */
    public final C145R f4135m;
    public final C145P n;
    public final C145O o;
    public final C144Z p;

    public final void T() throws JSONException {
        QArchLiveData<Integer> qArchLiveData;
        C145Q c145q = this.g;
        if (c145q != null) {
            c145q.LJFF = true;
            c145q.LIZJ();
        }
        C08NI c08ni = (C08NI) this.c.getValue();
        if (c08ni != null && (qArchLiveData = c08ni.c) != null) {
            qArchLiveData.setValue(0);
        }
        getQContext().getUiManager().unbind(AdVideoRootModule.class);
    }

    public final void U() {
        AwemeRawAd awemeRawAdLIZ;
        int iLIZIZ;
        String string;
        C145Q c145q = this.g;
        if (c145q != null && (awemeRawAdLIZ = c145q.LIZ()) != null) {
            C145Q c145q2 = this.g;
            if (c145q2 != null) {
                iLIZIZ = c145q2.LIZIZ();
            } else {
                iLIZIZ = 0;
            }
            Long creativeId = awemeRawAdLIZ.getCreativeId();
            if (creativeId == null || (string = creativeId.toString()) == null) {
                string = "";
            }
            C202508145n.LIZ(Integer.valueOf(iLIZIZ), "break", string, awemeRawAdLIZ.getLogExtra(), String.valueOf(awemeRawAdLIZ.getGroupId()), null);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C145Q c145q;
        super.onUnBind();
        if (this.b == 0 && (c145q = this.g) != null) {
            c145q.LIZJ();
        }
        C145T.LIZ(getView());
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.f;
        if (videoSurfaceHolderImpl != null) {
            videoSurfaceHolderImpl.release();
        }
        this.f = null;
        FrameLayout frameLayout = this.i;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        this.a.getLifecycle().removeObserver(this.n);
        this.d = false;
        this.e = 0;
        this.j = 0L;
    }

    public final void V() {
        int width;
        ArrayList<AwemeRawAd> arrayList;
        AwemeRawAd awemeRawAd;
        Video videoInfo;
        ArrayList<AwemeRawAd> arrayList2;
        AwemeRawAd awemeRawAd2;
        Video videoInfo2;
        QArchLiveData<Boolean> qArchLiveData;
        C08NI c08ni = (C08NI) this.c.getValue();
        if (c08ni != null && (qArchLiveData = c08ni.e) != null) {
            qArchLiveData.setValue(Boolean.FALSE);
        }
        C145Q c145q = this.g;
        int height = 0;
        if (c145q != null && (arrayList2 = c145q.LJ) != null && (awemeRawAd2 = arrayList2.get(0)) != null && (videoInfo2 = awemeRawAd2.getVideoInfo()) != null) {
            width = videoInfo2.getWidth();
        } else {
            width = 0;
        }
        C145Q c145q2 = this.g;
        if (c145q2 != null && (arrayList = c145q2.LJ) != null && (awemeRawAd = arrayList.get(0)) != null && (videoInfo = awemeRawAd.getVideoInfo()) != null) {
            height = videoInfo.getHeight();
        }
        if (width > 0 && height > 0 && height / height != 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(width);
            sb.append(':');
            sb.append(height);
            String strRelease = StringBuilderCache.release(sb);
            FrameLayout frameLayout = this.i;
            if (frameLayout != null) {
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                layoutParams2.dimensionRatio = strRelease;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
            }
        }
    }

    public final void LIZLLL() {
        ArrayList<AwemeRawAd> arrayList;
        AwemeRawAd awemeRawAd;
        Video videoInfo;
        ArrayList<AwemeRawAd> arrayList2;
        AwemeRawAd awemeRawAd2;
        Long creativeId;
        String str;
        Surface surface;
        C145Q c145q = this.g;
        if (c145q != null && (arrayList = c145q.LJ) != null && (awemeRawAd = arrayList.get(c145q.LJIIJ)) != null && (videoInfo = awemeRawAd.getVideoInfo()) != null && (arrayList2 = c145q.LJ) != null && (awemeRawAd2 = arrayList2.get(c145q.LJIIJ)) != null && (creativeId = awemeRawAd2.getCreativeId()) != null) {
            long jLongValue = creativeId.longValue();
            C1682040tlP c1682040tlP = this.k;
            if (c1682040tlP != null) {
                str = c1682040tlP.b;
            } else {
                str = null;
            }
            videoInfo.setSourceId(String.valueOf(jLongValue));
            C20073313Zg c20073313Zg = new C20073313Zg();
            SimVideo simVideoLJIIJ = C20055213Sh.LJIIJ(String.valueOf(jLongValue), videoInfo);
            PlayRequest playRequest = c20073313Zg.LIZ;
            playRequest.LIZJ = simVideoLJIIJ;
            playRequest.setLoop(false);
            c20073313Zg.LIZ.setRequireSurface(true);
            PlayRequest playRequest2 = c20073313Zg.LIZ;
            playRequest2.LJJIFFI = 1.0f;
            playRequest2.LJJII = true;
            IResolution resolution = ResolutionWrapper.ExtremelyHigh.getResolution();
            PlayRequest playRequest3 = c20073313Zg.LIZ;
            playRequest3.LJ = resolution;
            playRequest3.setInitialStartTimeMs(0);
            c20073313Zg.LIZ.LIZIZ = new OnPlayerPreparedListener() { // from class: X.144a
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPlayerPreparedListener
                public final void onPreparedReady(String str2) {
                    AwemeRawAd awemeRawAdLIZ;
                    String string;
                    C145Q c145q2 = this.LIZ.g;
                    if (c145q2 != null && (awemeRawAdLIZ = c145q2.LIZ()) != null) {
                        Long creativeId2 = awemeRawAdLIZ.getCreativeId();
                        if (creativeId2 != null) {
                            string = creativeId2.toString();
                        } else {
                            string = null;
                        }
                        C202508145n.LIZJ(0, null, "video_request_end", null, string, null);
                    }
                }
            };
            c20073313Zg.LJFF("is_ads");
            c20073313Zg.LJ("long_video_page_ad");
            if (str == null) {
                str = "";
            }
            PlayRequest data = c20073313Zg.LIZ();
            Intrinsics.checkNotNullParameter(data, "data");
            c145q.LIZIZ = true;
            c145q.LIZJ = System.currentTimeMillis();
            c145q.LIZLLL = str;
            c145q.LIZ.prepare(data);
            ISimPlayer.IVideoInfoProvider videoInfoProvider = c145q.LIZ.getVideoInfoProvider();
            if (videoInfoProvider != null) {
                videoInfoProvider.LIZIZ(100);
            }
            c145q.LIZ.setLoop(false);
            VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.f;
            if (videoSurfaceHolderImpl != null && (surface = videoSurfaceHolderImpl.getSurface()) != null) {
                c145q.LIZ.setSurface(surface, true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        QArchLiveData<Boolean> qArchLiveData;
        C202508145n.LIZLLL("data_received");
        if (qModel instanceof C1682040tlP) {
            C145S.LIZ.getClass();
            C145Q c145q = C145S.LIZIZ;
            if (c145q == null || !c145q.LJFF) {
                this.k = (C1682040tlP) qModel;
                C145T.LIZIZ(getView());
                this.h = getQuery().find(R.id.p5v);
                this.i = (FrameLayout) getQuery().find(R.id._2__res_0x7f0a04e6).view();
                Query query = this.h;
                if (query != null) {
                    query.clickListener(new ACListenerS61S0100000_24(this, 10));
                }
                C145Q c145qLIZ = C145S.LIZ();
                this.g = c145qLIZ;
                C144Z listener = this.p;
                Intrinsics.checkNotNullParameter(listener, "listener");
                c145qLIZ.LIZ.setOnUIPlayListener(listener);
                FrameLayout frameLayout = this.i;
                if (frameLayout != null) {
                    Object parent = frameLayout.getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    View view = (View) parent;
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.width = -1;
                    marginLayoutParams.height = -1;
                    view.setPadding(0, 0, 0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                    ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
                    layoutParams3.dimensionRatio = "16:9";
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams3);
                    VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.f;
                    if (videoSurfaceHolderImpl != null) {
                        C145Q c145q2 = this.g;
                        if (c145q2 != null) {
                            c145q2.LIZ.setSurface(videoSurfaceHolderImpl.getSurface(), true);
                        }
                    } else {
                        final VideoSurfaceHolderImpl videoSurfaceHolderImplLJIIJ = VideoSurfaceHolderImpl.LJIIJ(frameLayout, false);
                        videoSurfaceHolderImplLJIIJ.LJ(new InterfaceC20176913qO() { // from class: X.144b
                            @Override // X.InterfaceC20176913qO
                            public final void onSurfaceDestroyed() {
                            }

                            @Override // X.InterfaceC20176913qO
                            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                            }

                            @Override // X.InterfaceC20176913qO
                            public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
                            }

                            @Override // X.InterfaceC20176913qO
                            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                            }

                            @Override // X.InterfaceC20176913qO
                            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                            }

                            @Override // X.InterfaceC20176913qO
                            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                            }

                            @Override // X.InterfaceC20176913qO
                            public final void onSurfaceAvailable(int i, int i2) {
                                C145Q c145q3 = this.a.g;
                                if (c145q3 != null) {
                                    c145q3.LIZ.setSurface(videoSurfaceHolderImplLJIIJ.getSurface(), true);
                                }
                            }

                            @Override // X.InterfaceC20176913qO
                            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                                onSurfaceAvailable(i, i2);
                            }
                        });
                        this.f = videoSurfaceHolderImplLJIIJ;
                    }
                }
                C145Q c145q3 = this.g;
                if (c145q3 != null && c145q3.LJ != null) {
                    V();
                    C145Q c145q4 = this.g;
                    if (c145q4 != null) {
                        if (!c145q4.LIZIZ) {
                            LIZLLL();
                        } else {
                            c145q4.LIZ.resume();
                            ISimPlayer.IVideoInfoProvider videoInfoProvider = c145q4.LIZ.getVideoInfoProvider();
                            if (videoInfoProvider != null) {
                                videoInfoProvider.LIZIZ(100);
                            }
                        }
                    }
                } else {
                    this.e = 0;
                    C08NI c08ni = (C08NI) this.c.getValue();
                    if (c08ni != null && (qArchLiveData = c08ni.e) != null) {
                        qArchLiveData.setValue(Boolean.TRUE);
                    }
                    C145Q c145q5 = this.g;
                    if (c145q5 != null) {
                        c145q5.LIZJ();
                    }
                    Lazy lazy = AdVideoBrandNetworkUtils.LIZ;
                    CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
                    this.l = CoroutineScope;
                    if (CoroutineScope != null) {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, this.f4135m, null, new AdVideoBrandPresenter$onRequestData$1(this, null), 2, null);
                    }
                }
                if (!hasBind()) {
                    this.a.getLifecycle().addObserver(this.o);
                    this.a.getLifecycle().addObserver(this.n);
                    return;
                }
                return;
            }
        }
        C145T.LIZ(getView());
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.145P] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.145O] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.144Z] */
    public C145N(int i, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = lifecycleOwner;
        this.b = i;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 61));
        this.d = true;
        this.f4135m = new C145R(CoroutineExceptionHandler.Key, this);
        this.n = new ByteXGenericLifecycleObserver() { // from class: X.145P
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) throws JSONException {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                } else if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                C145N c145n = this.a;
                c145n.d = false;
                C145Q c145q = c145n.g;
                if (c145q != null) {
                    c145q.LIZ.pause();
                    ISimPlayer.IVideoInfoProvider videoInfoProvider = c145q.LIZ.getVideoInfoProvider();
                    if (videoInfoProvider != null) {
                        videoInfoProvider.stopSamplePlayProgress();
                    }
                }
                C145Q c145q2 = this.a.g;
                if (c145q2 != null && c145q2.LIZIZ() > 0) {
                    this.a.U();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() throws JSONException {
                ArrayList<AwemeRawAd> arrayList;
                Surface surface;
                C145Q c145q;
                this.a.d = true;
                C145S.LIZ.getClass();
                C145Q c145q2 = C145S.LIZIZ;
                if (c145q2 != null && c145q2.LJFF) {
                    this.a.getQContext().getUiManager().unbind(AdVideoRootModule.class);
                    return;
                }
                C145N c145n = this.a;
                C145Q c145q3 = c145n.g;
                if (c145q3 != null) {
                    C144Z listener = c145n.p;
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    c145q3.LIZ.setOnUIPlayListener(listener);
                }
                VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.a.f;
                if (videoSurfaceHolderImpl != null && (surface = videoSurfaceHolderImpl.getSurface()) != null && (c145q = this.a.g) != null) {
                    c145q.LIZ.setSurface(surface, true);
                }
                C145N c145n2 = this.a;
                C145Q c145q4 = c145n2.g;
                if (c145q4 != null && (arrayList = c145q4.LJ) != null && arrayList.size() > 0) {
                    C145Q c145q5 = c145n2.g;
                    if (c145q5 != null) {
                        if (!c145q5.LIZIZ) {
                            c145n2.LIZLLL();
                            return;
                        }
                        c145q5.LIZ.resume();
                        ISimPlayer.IVideoInfoProvider videoInfoProvider = c145q5.LIZ.getVideoInfoProvider();
                        if (videoInfoProvider == null) {
                            return;
                        }
                        videoInfoProvider.LIZIZ(100);
                        return;
                    }
                    return;
                }
                if (c145n2.e != 2) {
                    return;
                }
                c145n2.T();
            }
        };
        this.o = new ByteXGenericLifecycleObserver() { // from class: X.145O
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) throws JSONException {
                if (event == Lifecycle.Event.ON_CREATE) {
                    onCreate();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
            public final void onCreate() {
                if (this.a.b == 0) {
                    C202508145n.LIZLLL("ad_long_video_vertical_create");
                } else {
                    C202508145n.LIZLLL("ad_long_video_horizontal_create");
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() throws JSONException {
                C145N c145n = this.a;
                c145n.a.getLifecycle().removeObserver(c145n.o);
                CoroutineScope coroutineScope = this.a.l;
                if (coroutineScope != null) {
                    CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
                }
                this.a.getQContext().getUiManager().unbind(AdVideoRootModule.class);
                C145N c145n2 = this.a;
                if (c145n2.b == 0) {
                    C145Q c145q = c145n2.g;
                    if (c145q != null) {
                        c145q.LIZJ();
                    }
                    C145S.LIZ.getClass();
                    C145Q c145q2 = C145S.LIZIZ;
                    if (c145q2 != null) {
                        c145q2.LIZIZ = false;
                        c145q2.LIZ.release();
                        c145q2.LIZLLL = "";
                        c145q2.LJFF = false;
                        c145q2.LJ = null;
                        c145q2.LJI = 0;
                        c145q2.LJII = 0;
                        c145q2.LJIIIIZZ = 0;
                        c145q2.LJIIIZ = 0;
                        c145q2.LJIIJ = 0;
                        c145q2.LJIIJJI = 0L;
                        c145q2.LJIIL = false;
                        C145S.LIZIZ = null;
                    }
                    C202508145n.LIZLLL("ad_long_video_vertical_destroy");
                    return;
                }
                C202508145n.LIZLLL("ad_long_video_horizontal_destroy");
            }
        };
        this.p = new OnUIPlayListener() { // from class: X.144Z
            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str, long j, int i2) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i2, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i2, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i2) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i2) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPause(String str) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, boolean z) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayerInternalEvent(String str, int i2, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i2, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str) {
                OnUIPlayListener.CC.$default$onPlaying(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekStart(String str, int i2, float f) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str, i2, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i2) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i2, int i3) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i2, i3);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPrepare(String str) {
                AwemeRawAd awemeRawAdLIZ;
                String string;
                OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
                C145Q c145q = this.a.g;
                if (c145q != null && (awemeRawAdLIZ = c145q.LIZ()) != null) {
                    Long creativeId = awemeRawAdLIZ.getCreativeId();
                    if (creativeId != null) {
                        string = creativeId.toString();
                    } else {
                        string = null;
                    }
                    C202508145n.LIZJ(0, null, "video_request_start", null, string, null);
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str) throws JSONException {
                AwemeRawAd awemeRawAdLIZ;
                Video videoInfo;
                int iLIZIZ;
                String string;
                C145Q c145q = this.a.g;
                if (c145q != null) {
                    awemeRawAdLIZ = c145q.LIZ();
                } else {
                    awemeRawAdLIZ = null;
                }
                int duration = 0;
                if (awemeRawAdLIZ != null) {
                    C145Q c145q2 = this.a.g;
                    if (c145q2 != null) {
                        iLIZIZ = c145q2.LIZIZ();
                    } else {
                        iLIZIZ = 0;
                    }
                    Long creativeId = awemeRawAdLIZ.getCreativeId();
                    if (creativeId == null || (string = creativeId.toString()) == null) {
                        string = "";
                    }
                    C202508145n.LIZ(Integer.valueOf(iLIZIZ), "over", string, awemeRawAdLIZ.getLogExtra(), String.valueOf(awemeRawAdLIZ.getGroupId()), null);
                    C202508145n.LIZIZ(0, null, awemeRawAdLIZ.getCreativeIdStr());
                }
                C145N c145n = this.a;
                C145Q c145q3 = c145n.g;
                if (c145q3 != null) {
                    if (c145q3.LJIIJ < c145q3.LJI - 1) {
                        AwemeRawAd awemeRawAdLIZ2 = c145q3.LIZ();
                        if (awemeRawAdLIZ2 != null && (videoInfo = awemeRawAdLIZ2.getVideoInfo()) != null) {
                            duration = videoInfo.getDuration();
                        }
                        c145q3.LJIIIZ += duration;
                        c145q3.LJIIJ++;
                        c145q3.LIZ.setSurface(null, true);
                        c145q3.LIZ.release();
                        c145n.LIZLLL();
                        return;
                    }
                    c145n.T();
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBuffering(String str, boolean z) {
                if (z) {
                    this.a.j = System.currentTimeMillis();
                } else {
                    if (this.a.j <= 10) {
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C145N c145n = this.a;
                    long j = jCurrentTimeMillis - c145n.j;
                    c145n.j = 0L;
                    C202508145n.LIZJ(0, Long.valueOf(j), "video_stall", null, null, null);
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayFailed(String str, MediaError mediaError) throws JSONException {
                AwemeRawAd awemeRawAdLIZ;
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
                this.a.U();
                C145Q c145q = this.a.g;
                String string = null;
                if (c145q != null && (awemeRawAdLIZ = c145q.LIZ()) != null) {
                    String strValueOf = String.valueOf(mediaError);
                    Long creativeId = awemeRawAdLIZ.getCreativeId();
                    if (creativeId != null) {
                        string = creativeId.toString();
                    }
                    C202508145n.LIZIZ(1, strValueOf, string);
                }
                this.a.T();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1 */
            /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r2v3 */
            /* JADX WARN: Type inference failed for: r2v4 */
            /* JADX WARN: Type inference failed for: r2v5 */
            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                C145Q c145q;
                int size;
                ArrayList<AwemeRawAd> arrayList;
                AwemeRawAd awemeRawAd;
                Video videoInfo;
                ArrayList<AwemeRawAd> arrayList2;
                AwemeRawAd awemeRawAd2;
                Long creativeId;
                AwemeRawAd awemeRawAdLIZ;
                long jLongValue;
                List<String> urlList;
                List<String> urlList2;
                String string;
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
                C145Q c145q2 = this.a.g;
                ?? r2 = 0;
                r2 = 0;
                r2 = 0;
                if (c145q2 != null) {
                    c145q2.LJIIL = false;
                    if (c145q2 != null && (awemeRawAdLIZ = c145q2.LIZ()) != null) {
                        Long creativeId2 = awemeRawAdLIZ.getCreativeId();
                        long jLongValue2 = 0;
                        if (creativeId2 != null) {
                            jLongValue = creativeId2.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        String logExtra = awemeRawAdLIZ.getLogExtra();
                        String strValueOf = String.valueOf(awemeRawAdLIZ.getGroupId());
                        UrlModel trackUrlList = awemeRawAdLIZ.getTrackUrlList();
                        if (trackUrlList != null) {
                            urlList = trackUrlList.getUrlList();
                        } else {
                            urlList = null;
                        }
                        C202508145n.LIZ(null, "show", String.valueOf(jLongValue), logExtra, strValueOf, null);
                        ISendTrackService.LIZ.getClass();
                        C930390aD4.LIZ().track("show", urlList, Long.valueOf(jLongValue), logExtra);
                        Long creativeId3 = awemeRawAdLIZ.getCreativeId();
                        if (creativeId3 != null) {
                            jLongValue2 = creativeId3.longValue();
                        }
                        String logExtra2 = awemeRawAdLIZ.getLogExtra();
                        String strValueOf2 = String.valueOf(awemeRawAdLIZ.getGroupId());
                        UrlModel playTrackUrlList = awemeRawAdLIZ.getPlayTrackUrlList();
                        if (playTrackUrlList != null) {
                            urlList2 = playTrackUrlList.getUrlList();
                        } else {
                            urlList2 = null;
                        }
                        C202508145n.LIZ(null, "play", String.valueOf(jLongValue2), logExtra2, strValueOf2, null);
                        C930390aD4.LIZ().track("play", urlList2, Long.valueOf(jLongValue2), logExtra2);
                        Long creativeId4 = awemeRawAdLIZ.getCreativeId();
                        if (creativeId4 != null) {
                            string = creativeId4.toString();
                        } else {
                            string = null;
                        }
                        r2 = 0;
                        C202508145n.LIZJ(0, null, "video_play", null, string, 0);
                    }
                }
                C145Q c145q3 = this.a.g;
                if (c145q3 != null) {
                    Intrinsics.checkNotNull(c145q3);
                    int i2 = c145q3.LJIIJ;
                    C145Q c145q4 = this.a.g;
                    Intrinsics.checkNotNull(c145q4);
                    if (i2 < c145q4.LJI - 1 && (c145q = this.a.g) != null) {
                        int i3 = c145q.LJIIJ + 1;
                        ArrayList<AwemeRawAd> arrayList3 = c145q.LJ;
                        if (arrayList3 != null) {
                            size = arrayList3.size();
                        } else {
                            size = 0;
                        }
                        if (i3 < size && (arrayList = c145q.LJ) != null && (awemeRawAd = arrayList.get(i3)) != null && (videoInfo = awemeRawAd.getVideoInfo()) != null && (arrayList2 = c145q.LJ) != null && (awemeRawAd2 = arrayList2.get(i3)) != null && (creativeId = awemeRawAd2.getCreativeId()) != null) {
                            long jLongValue3 = creativeId.longValue();
                            videoInfo.setSourceId(String.valueOf(jLongValue3));
                            C20073313Zg c20073313Zg = new C20073313Zg();
                            SimVideo simVideoLJIIJ = C20055213Sh.LJIIJ(String.valueOf(jLongValue3), videoInfo);
                            PlayRequest playRequest = c20073313Zg.LIZ;
                            playRequest.LIZJ = simVideoLJIIJ;
                            playRequest.setLoop(r2);
                            c20073313Zg.LIZ.setRequireSurface(true);
                            PlayRequest playRequest2 = c20073313Zg.LIZ;
                            playRequest2.LJJIFFI = 1.0f;
                            playRequest2.LJJII = true;
                            IResolution resolution = ResolutionWrapper.ExtremelyHigh.getResolution();
                            PlayRequest playRequest3 = c20073313Zg.LIZ;
                            playRequest3.LJ = resolution;
                            playRequest3.setInitialStartTimeMs(r2);
                            c20073313Zg.LJFF("is_ads");
                            c20073313Zg.LJ("long_video_page_ad");
                            PlayRequest data = c20073313Zg.LIZ();
                            Intrinsics.checkNotNullParameter(data, "data");
                            c145q.LIZ.prepareNext(data);
                        }
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(String str, long j, long j2) {
                AwemeRawAd awemeRawAdLIZ;
                long jLongValue;
                QArchLiveData<Long> qArchLiveData;
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
                C145N c145n = this.a;
                C145Q c145q = c145n.g;
                if (c145q != null) {
                    c145q.LJIIJJI = j;
                }
                C08NI c08ni = (C08NI) c145n.c.getValue();
                if (c08ni != null && (qArchLiveData = c08ni.f) != null) {
                    qArchLiveData.setValue(Long.valueOf(j));
                }
                C145Q c145q2 = this.a.g;
                if (c145q2 != null && !c145q2.LJIIL && ((int) (j / 1000.0f)) >= 5 && c145q2 != null) {
                    c145q2.LJIIL = true;
                    List<String> urlList = null;
                    if (c145q2 != null && (awemeRawAdLIZ = c145q2.LIZ()) != null) {
                        Long creativeId = awemeRawAdLIZ.getCreativeId();
                        if (creativeId != null) {
                            jLongValue = creativeId.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        String logExtra = awemeRawAdLIZ.getLogExtra();
                        UrlModel effectivePlayTrackUrlList = awemeRawAdLIZ.getEffectivePlayTrackUrlList();
                        if (effectivePlayTrackUrlList != null) {
                            urlList = effectivePlayTrackUrlList.getUrlList();
                        }
                        ISendTrackService.LIZ.getClass();
                        C930390aD4.LIZ().track("play_valid", urlList, Long.valueOf(jLongValue), logExtra);
                    }
                }
            }
        };
    }
}
