package X;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.metrics.VideoPlayEvent;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayer;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* renamed from: X.0Y17, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0Y17 extends AbsSearchViewHolder implements WeakHandler.IHandler, C0Y3G, InterfaceC880830YaE, C0Y8W {
    public FrameLayout h;
    public KeepSurfaceTextureView i;
    public RemoteImageView j;
    public TextView k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C0YWY f2494m;
    public final PlayStatusHelper n;
    public IPlayerManager o;
    public C0Y11 p;
    public final a0 q;
    public final WeakHandler r;
    public Aweme s;

    /* renamed from: t, reason: collision with root package name */
    public SearchMixFeed f2495t;
    public final Rect u;
    public final int[] v;
    public final InterfaceC872300Y3t w;
    public boolean x;
    public final boolean y;
    public final C0Y18 z;

    public void A2() {
    }

    public void LJJLJLI(int i) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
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

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPrepared(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(float f) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public abstract /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject);

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSpeedChanged(String str, float f) {
        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
    }

    public void s2() {
    }

    public String t2() {
        return null;
    }

    public String u2() {
        return null;
    }

    @Override // X.C0Y8W
    public final void LJLJJI() {
        C0Y18 c0y18 = this.z;
        if (c0y18 != null) {
            c0y18.LJIIIZ();
        }
    }

    public void F2() {
        FollowStatisticsServiceImpl.LJJI().LJIJJLI(this.s, null, t2(), u2());
    }

    public void H2() {
        p pVarW2 = w2();
        if (pVarW2 != null && this.o != null) {
            pVarW2.LJIIIZ(u2(), null, t2());
        }
    }

    public final void pauseVideo() {
        if (this.s == null) {
            return;
        }
        QmiHandler.removeMessages2(this.r, 16);
        if (this.y || this.w.isActive()) {
            this.f2494m.LJIIIIZZ();
        }
    }

    public final void G2() {
        this.j.setVisibility(0);
        if (this.s.getVideo() != null) {
            FrescoHelper.LIZLLL(this.j, this.s.getVideo().getOriginCover(), this.j.getWidth(), this.j.getHeight(), null);
        }
    }

    public Rect getLocation() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.j, this.v);
        Rect rect = this.u;
        int[] iArr = this.v;
        int i = iArr[0];
        rect.set(i, iArr[1], this.j.getWidth() + i, this.v[1] + this.j.getHeight());
        return this.u;
    }

    public final IPlayerManager v2() {
        IPlayerManager iPlayerManager;
        if (this.o == null) {
            p pVarW2 = w2();
            if (pVarW2 != null && (iPlayerManager = pVarW2.LJI) != null) {
                this.o = iPlayerManager;
            } else {
                if (C0Y14.LIZ == null) {
                    int i = C0YVD.LIZJ;
                    C0Y14.LIZ = C0LOC.LIZ.LIZ();
                }
                this.o = C0Y14.LIZ;
            }
        }
        return this.o;
    }

    public void D2() {
        Intent intent;
        p pVarW2 = w2();
        if (pVarW2 != null) {
            pVarW2.LJFF(u2(), null, t2(), null);
            if ((this.itemView.getContext() instanceof Activity) && (intent = ((Activity) this.itemView.getContext()).getIntent()) != null && intent.getBooleanExtra("from_notification", false)) {
                String stringExtra = intent.getStringExtra("rule_id");
                if (!TextUtils.isEmpty(stringExtra)) {
                    VideoPlayEvent videoPlayEvent = new VideoPlayEvent(0);
                    videoPlayEvent.LJLJJLL = stringExtra;
                    videoPlayEvent.post();
                }
            }
        }
    }

    public final p w2() {
        if (this.s == null) {
            return null;
        }
        p pVarLIZJ = q.a.LIZ.LIZJ(p.LIZ(this.w.getIdentifier(), this.s.getAid()));
        if (pVarLIZJ == null) {
            String strLIZ = p.LIZ(this.w.getIdentifier(), this.s.getAid());
            if (this.y) {
                Aweme aweme = this.s;
                if (aweme == null) {
                    return null;
                }
                p pVar = new p(aweme, new C0Y1C(1), strLIZ);
                q.a.LIZ.LIZLLL(pVar, strLIZ);
                return pVar;
            }
            p pVar2 = new p(this.s, new C0Y1C(256), strLIZ);
            q.a.LIZ.LIZLLL(pVar2, strLIZ);
            return pVar2;
        }
        return pVarLIZJ;
    }

    @Override // X.InterfaceC880830YaE
    public final void LLLII(boolean z) {
        if (!z) {
            pauseVideo();
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        if (!z2(str)) {
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        LJJLJLI(i);
    }

    @Subscribe
    public void onFollowFeedDetailEvent(C868690Xvk c868690Xvk) {
        if (getContext() == null) {
        } else {
            throw null;
        }
    }

    @Subscribe
    public void onPauseFollowVideoEvent(C0Y1B c0y1b) {
        if (this.n.LIZ != 3) {
            pauseVideo();
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(MediaError mediaError) {
        if (!z2(mediaError.sourceId)) {
            return;
        }
        LJJLJLI(1);
    }

    private boolean z2(String str) {
        Aweme aweme = this.s;
        if (aweme != null && TextUtils.equals(str, aweme.getAid())) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i != 16) {
                if (i == 17) {
                    this.f2494m.LJIIL(0.0f);
                    return;
                }
                return;
            }
            C2((Aweme) message.obj);
            return;
        }
        A2();
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        if (!z2(str)) {
            return;
        }
        F2();
        C16EO.LJJIFFI(this.s);
        EventBusWrapper.post(new C868640Xvf());
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPreparePlay(String str) {
        if (!z2(str)) {
            return;
        }
        LJJLJLI(2);
        this.n.LIZ = 1;
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.x = true;
        this.q.LJIJI(this.z);
        if (this.s == null) {
            return;
        }
        w2();
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        if (!z2(str)) {
            return;
        }
        if (this.n.LIZ != 3) {
            LJJLJLI(1);
            this.n.LIZ = 3;
        }
        p pVarW2 = w2();
        if (pVarW2 == null || !pVarW2.LIZJ.LIZ(ViewCompat.MEASURED_STATE_TOO_SMALL)) {
            H2();
        }
        KeepSurfaceTextureView keepSurfaceTextureView = this.i;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setKeepScreenOn(false);
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderReady(PlayerEvent playerEvent) {
        int awemeType;
        if (!z2(playerEvent.LIZ)) {
            return;
        }
        C20058113Tk.LIZJ();
        LJJLJLI(0);
        this.n.LIZ = 2;
        Aweme aweme = this.s;
        String str = playerEvent.LIZ;
        if (aweme != null) {
            awemeType = aweme.getAwemeType();
        } else {
            awemeType = 0;
        }
        C2266291DgO.LIZIZ(str, 0, awemeType, this.s);
        EventBusWrapper.post(new C0Y16(this.s));
        KeepSurfaceTextureView keepSurfaceTextureView = this.i;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setKeepScreenOn(true);
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        if (!z2(str)) {
            return;
        }
        this.j.setVisibility(8);
        LJJLJLI(0);
        this.n.LIZ = 2;
        this.f2494m.LJI();
        this.f2494m.LIZLLL();
        D2();
        p pVarW2 = w2();
        if (pVarW2 != null) {
            pVarW2.LJII();
        }
        KeepSurfaceTextureView keepSurfaceTextureView = this.i;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setKeepScreenOn(true);
        }
    }

    public void x2(View view) {
        this.h = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xh__res_0x7f0a99bd);
        this.i = (KeepSurfaceTextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0ff_res_0x7f0aac3f);
        this.j = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b3);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4gv_res_0x7f0ac5be);
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Y1A
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view2) {
                this.a.onViewAttachedToWindow(view2);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view2) {
                this.a.onViewDetachedFromWindow(view2);
            }
        });
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        String id = playerFirstFrameEvent.getId();
        if (!z2(id)) {
            return;
        }
        C0Z1W.LIZ().setVideoId(id);
        this.j.setVisibility(8);
        D2();
        p pVarW2 = w2();
        if (pVarW2 != null) {
            pVarW2.LJII();
        }
        if (TextUtils.equals(u2(), "homepage_follow") && (getContext() instanceof FragmentActivity)) {
            C1299460joL.Zk1((FragmentActivity) getContext()).al1();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        Aweme aweme;
        this.x = false;
        p pVarW2 = w2();
        if (pVarW2 != null) {
            pVarW2.LJIIJ(u2());
        }
        this.q.LJIJJ(this.z);
        if (this.s == null) {
            return;
        }
        QmiHandler.removeCallbacksAndMessages2(this.r, null);
        QmiHandler.removeMessages2(this.r, 16);
        pauseVideo();
        p pVarW22 = w2();
        if (pVarW22 != null) {
            pVarW22.LIZIZ = 0;
        }
        if (this.o != null && (aweme = this.s) != null) {
            C13S7.LJ(aweme);
        }
        if (this.y) {
            G2();
            if (this.o != null) {
                this.f2494m.LIZJ();
                this.f2494m.LJIILJJIL(null);
                this.o = null;
            }
        }
    }

    public void C2(Aweme aweme) {
        Aweme aweme2;
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            LJJLJLI(3);
            DmtToast.makeNegativeToast(getContext(), R.string.network_unavailable).show();
            return;
        }
        if (this.x && this.w.isActive() && this.w.M() && aweme != null && (aweme2 = this.s) != null && TextUtils.equals(aweme2.getAid(), aweme.getAid())) {
            p pVarW2 = w2();
            if (pVarW2 != null) {
                pVarW2.LJ();
                if (pVarW2.LIZJ.LIZ(ViewCompat.MEASURED_STATE_TOO_SMALL)) {
                    return;
                }
                if (pVarW2.LIZIZ == 3 && !C0Y1L.LIZIZ().LJ) {
                    this.f2494m.LJIILJJIL(v2());
                    this.f2494m.LJIIJ();
                    pauseVideo();
                    LJJLJLI(1);
                    this.n.LIZ = 3;
                    this.f2494m.LJI();
                    this.f2494m.LIZLLL();
                    return;
                }
                if (C0Y1L.LIZIZ().LJ) {
                    C0Y1L.LIZIZ().LJ = false;
                }
            } else {
                this.n.LIZ = 4;
            }
            this.f2494m.LJIILJJIL(v2());
            this.f2494m.LJIIJ();
            C0Y11 c0y11 = this.p;
            if (c0y11 != null) {
                c0y11.IU(this.s);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Y18] */
    public C0Y17(View view, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var) {
        super(view);
        this.n = new PlayStatusHelper();
        this.u = new Rect();
        this.v = new int[2];
        this.y = true;
        final C1HIH c1hih = (C1HIH) this;
        this.z = new ScrollStateObserver() { // from class: X.0Y18
            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJIJI() {
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJIJJ() {
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJJ() {
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final int LJIIJJI() {
                return c1hih.getAdapterPosition();
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final Rect getLocation() {
                return c1hih.getLocation();
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
            public final void LJ() {
                C0Y17 c0y17 = c1hih;
                p pVarW2 = c0y17.w2();
                if (pVarW2 != null) {
                    pVarW2.LJIIIIZZ(c0y17.u2());
                }
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final String LJIIL() {
                Aweme aweme = c1hih.s;
                if (aweme != null && aweme.getAuthor() != null) {
                    return UserNameUtils.LIZ(c1hih.s.getAuthor());
                }
                return "";
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final View LJIILIIL() {
                View view2 = c1hih.itemView;
                Intrinsics.checkNotNullParameter(view2, "view");
                return (View) C0YN2.LIZIZ(view2, SearchPlayer.class);
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJIJ() {
                p pVarW2;
                C0Y17 c0y17 = c1hih;
                c0y17.pauseVideo();
                if (c0y17.s != null && (pVarW2 = c0y17.w2()) != null) {
                    pVarW2.LIZIZ = 0;
                }
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJIJJLI(int i) {
                C0Y17 c0y17 = c1hih;
                c0y17.getClass();
                if (i != 0 && i != 1) {
                    return;
                }
                QmiHandler.removeMessages2(c0y17.r, 16);
                Message message = new Message();
                message.what = 16;
                message.obj = c0y17.s;
                c0y17.r.sendMessageDelayed(message, 150L);
                if (c0y17.l) {
                    return;
                }
                QmiHandler.removeMessages2(c0y17.r, 17);
                Message message2 = new Message();
                message2.what = 17;
                c0y17.r.sendMessageDelayed(message2, 150L);
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJJI(int i) {
                C0Y17 c0y17 = c1hih;
                c0y17.getClass();
                if (i != 0 && i != 1) {
                    return;
                }
                QmiHandler.removeMessages2(c0y17.r, 16);
                Message message = new Message();
                message.what = 16;
                message.obj = c0y17.s;
                c0y17.r.sendMessage(message);
                if (!c0y17.l) {
                    QmiHandler.removeMessages2(c0y17.r, 17);
                    Message message2 = new Message();
                    message2.what = 17;
                    c0y17.r.sendMessage(message2);
                }
                if (C1066960dlL.LIZ) {
                    return;
                }
                c0y17.l = false;
            }
        };
        this.w = interfaceC872300Y3t;
        this.q = a0Var;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "BaseSearchVideoViewHolder_<init>_mHandler");
        this.r = weakHandler;
        x2(view);
        VideoSurfaceHolderImpl videoSurfaceHolderImplLJJIIJ = VideoSurfaceHolderImpl.LJJIIJ(this.i);
        this.f2494m = new C0YWY(this.i, this);
        videoSurfaceHolderImplLJJIIJ.LJ(new InterfaceC20176913qO() { // from class: X.0Y19
            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                throw null;
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
                C0Y17 c0y17 = c1hih;
                if (c0y17.y) {
                    c0y17.G2();
                }
                EventBusWrapper.unregister(c1hih);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                onSurfaceDestroyed();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(int i, int i2) {
                if (c1hih.s.getVideo() != null) {
                    C878690YSi.LIZIZ(r0.s.getVideo().getHeight() / c1hih.s.getVideo().getWidth(), i, i2, c1hih.i);
                }
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
                c1hih.getClass();
                C0Y17 c0y17 = c1hih;
                c0y17.q.LJIJI(c0y17.z);
                c1hih.q.LJII();
                if (c1hih.s.getVideo() != null) {
                    C878690YSi.LIZIZ(r0.s.getVideo().getHeight() / c1hih.s.getVideo().getWidth(), i, i2, c1hih.i);
                }
                EventBusWrapper.register(c1hih);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceTextureSizeChanged(i, i2);
            }
        });
        s2();
    }
}
