package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Y7t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873340Y7t extends C873350Y7u implements InterfaceC881830Ybq {
    public final Lazy q;
    public final Lazy r;
    public final TransmitHandler s;

    /* renamed from: t, reason: collision with root package name */
    public C868830Xvy f2537t;
    public final int u;

    @Override // X.C873350Y7u, com.ss.android.ugc.aweme.flowfeed.utils.u
    public final void LJ() {
    }

    @Override // X.C873350Y7u, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final int LJIIJJI() {
        return this.f2538m;
    }

    @Override // X.InterfaceC881830Ybq
    public final void LIZLLL() {
        this.s.post(new Runnable() { // from class: X.0Y7s
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SearchVideoView searchVideoView;
                SearchVideoDataProvider dataProvider;
                C873340Y7t c873340Y7t = this.a;
                C868830Xvy c868830Xvy = c873340Y7t.f2537t;
                if (c868830Xvy != null) {
                    View view = c873340Y7t.j;
                    if ((view instanceof SearchVideoView) && (searchVideoView = (SearchVideoView) view) != null && (dataProvider = searchVideoView.getDataProvider()) != null) {
                        dataProvider.LIZLLL(c868830Xvy);
                    }
                }
            }
        });
    }

    @Override // X.C873350Y7u, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJ() {
        InterfaceC872040Y2t interfaceC872040Y2t;
        InterfaceC872110Y3a interfaceC872110Y3a = this.l;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJIIIZ();
        }
        InterfaceC873680Y9b interfaceC873680Y9b = this.k;
        if ((interfaceC873680Y9b instanceof InterfaceC872040Y2t) && (interfaceC872040Y2t = (InterfaceC872040Y2t) interfaceC873680Y9b) != null) {
            interfaceC872040Y2t.wI();
        }
    }

    @Override // X.C873350Y7u, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJIIJZLJL() {
        InterfaceC872040Y2t interfaceC872040Y2t;
        InterfaceC872110Y3a interfaceC872110Y3a = this.l;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJIIIZ();
        }
        InterfaceC873680Y9b interfaceC873680Y9b = this.k;
        if ((interfaceC873680Y9b instanceof InterfaceC872040Y2t) && (interfaceC872040Y2t = (InterfaceC872040Y2t) interfaceC873680Y9b) != null) {
            interfaceC872040Y2t.wI();
        }
    }

    @Override // X.C873350Y7u, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final String LJIIL() {
        Aweme aweme = this.n;
        if (aweme != null && aweme.getAuthor() != null) {
            Aweme aweme2 = this.n;
            Intrinsics.checkNotNull(aweme2);
            User author = aweme2.getAuthor();
            Intrinsics.checkNotNull(author);
            return UserNameUtils.LIZIZ(author, "");
        }
        Aweme aweme3 = this.n;
        if (aweme3 != null && aweme3.getTitle() != null) {
            Aweme aweme4 = this.n;
            if (aweme4 == null) {
                return null;
            }
            return aweme4.getTitle();
        }
        return "SearchVideoScrollObserver";
    }

    @Override // X.C873350Y7u, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final Rect getLocation() {
        View view = this.j;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, (int[]) this.q.getValue());
            ((Rect) this.r.getValue()).set(((int[]) this.q.getValue())[0], ((int[]) this.q.getValue())[1], ((int[]) this.q.getValue())[0] + view.getWidth(), ((int[]) this.q.getValue())[1] + view.getHeight());
        }
        return (Rect) this.r.getValue();
    }

    @Override // X.C873350Y7u, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJI(int i) {
        InterfaceC872110Y3a interfaceC872110Y3a;
        if (i == 0 && (interfaceC872110Y3a = this.l) != null) {
            interfaceC872110Y3a.LJLJLLL(0L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0Xvy] */
    @Override // X.InterfaceC881830Ybq
    public final void LJI(final Runnable callback) {
        SearchVideoView searchVideoView;
        SearchVideoDataProvider dataProvider;
        Intrinsics.checkNotNullParameter(callback, "callback");
        ?? r3 = new C0Y3F() { // from class: X.0Xvy
            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJIIIIZZ() {
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJIIIZ() {
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJJLI() {
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJJLIIIJLJLI() {
            }

            @Override // X.InterfaceC873680Y9b
            public final View LJJLIIIJLLLLLLLZ() {
                return null;
            }

            @Override // X.C0Y3F
            public final void LJJLJLI(int i) {
            }

            @Override // X.InterfaceC873680Y9b
            public final void LLIFFJFJJ() {
            }

            @Override // X.InterfaceC873680Y9b
            public final String M1() {
                return "defaultString";
            }

            @Override // X.C0Y3F
            public final boolean S3() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final OnUIPlayListener getWrapperedListener() {
                return null;
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBufferedPercent(String str, long j, int i) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBufferedTimeMs(String str, long j) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBuffering(String str, boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onBuffering(boolean z) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onCompleteLoaded(String str, boolean z) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onDecoderBuffering(String str, boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onDecoderBuffering(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPausePlay(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str, int i) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompletedFirstTime(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onPlayFailed(MediaError mediaError) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayFailed(String str, MediaError mediaError) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPause(String str) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPrepare(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onPlayProgressChange(float f) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(String str, long j, long j2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayRelease(String str) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str, JSONObject jSONObject) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str, boolean z) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPreRenderSessionMissed(String str) {
            }

            @Override // X.C0Y3F, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPreparePlay(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPreparePlay(String str, PlayerEvent playerEvent) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onRenderFirstFrameFromResume(String str) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onRenderReady(PlayerEvent playerEvent) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onResumePlay(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onRetryOnError(MediaError mediaError) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRetryOnError(String str, MediaError mediaError) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onSeekEnd(String str, boolean z) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onSeekStart(String str, int i, float f) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
            }

            @Override // X.C0Y3F, X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
            }

            @Override // X.C0Y3F, X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
            }

            @Override // X.C0Y3F, X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.C0Y3F, X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onVideoSizeChanged(String str, int i, int i2) {
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void releaseMedia() {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str) {
                callback.run();
            }

            @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // X.C0Y3F, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                C0Y3H.onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }
        };
        View view = this.j;
        if ((view instanceof SearchVideoView) && (searchVideoView = (SearchVideoView) view) != null && (dataProvider = searchVideoView.getDataProvider()) != null) {
            dataProvider.LIZ(r3);
        }
        this.f2537t = r3;
    }

    @Override // X.C873350Y7u, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJJLI(int i) {
        boolean z;
        InterfaceC872110Y3a interfaceC872110Y3a;
        if (this.k != null) {
            if (C0ZDU.LIZ == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                InterfaceC872110Y3a interfaceC872110Y3a2 = this.l;
                if (interfaceC872110Y3a2 != null) {
                    interfaceC872110Y3a2.LJLJLLL(50L);
                    return;
                }
                return;
            }
            int[] iArr = new int[2];
            View view = this.j;
            if (view == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            if (iArr[1] + view.getHeight() > this.u || (interfaceC872110Y3a = this.l) == null) {
                return;
            }
            interfaceC872110Y3a.LJLJLLL(50L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C873340Y7t(SearchVideoView searchVideoView, InterfaceC872040Y2t interfaceC872040Y2t, C873300Y7p c873300Y7p) {
        Context context;
        Context context2;
        Resources resources;
        super(searchVideoView, interfaceC872040Y2t, c873300Y7p, 0);
        int dimension = 0;
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(591));
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(592));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TopicVideoScrollObserver_<init>_handler");
        this.s = transmitHandler;
        if (searchVideoView != null) {
            context = searchVideoView.getContext();
        } else {
            context = null;
        }
        int screenHeight = UIUtils.getScreenHeight(context);
        if (searchVideoView != null && (context2 = searchVideoView.getContext()) != null && (resources = context2.getResources()) != null) {
            dimension = (int) resources.getDimension(R.dimen.__res_0x7f070a17);
        }
        this.u = screenHeight - dimension;
    }
}
