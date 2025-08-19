package X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer;
import com.byted.mgl.merge.service.api.liveplayer.listener.TTGameLivePlayerListenerAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.media.MediaService;
import com.bytedance.minigame.merge.appbase.service.protocol.media.entity.BDPAudioFocusRequest;
import com.minigame.merge.miniapp.component.nativeview.liveplayer.LivePlayer;
import com.tt.miniapp.manager.NetStateManager;
import com.tt.miniapphost.AppBrandLogger;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0x7A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1810850x7A implements BDPAudioFocusRequest.OnAudioFocusChangedListener, NetStateManager.NetStateChangeListener {
    public final C2230111CAc a;
    public final LivePlayer b;
    public final IGameTTLivePlayer c;
    public final TextureViewSurfaceTextureListenerC1796000wjD d;
    public C1782450wNM e;
    public String f;
    public TextureView g;
    public boolean h;
    public C1CB3 i;
    public IGameTTLivePlayer.DisplayMode j;
    public final MediaService k;
    public BDPAudioFocusRequest l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3757m;
    public boolean n;
    public boolean o;

    public final void LJII() {
        MediaService mediaService = this.k;
        if (mediaService != null) {
            mediaService.abandonAudioFocus(this.l);
        }
        this.c.stop();
    }

    public final void LIZJ() {
        BDPAudioFocusRequest.Result resultAcquireAudioFocus;
        if (this.l == null) {
            this.l = new BDPAudioFocusRequest(BDPAudioFocusRequest.FocusType.GAIN_TRANSIENT, BDPAudioFocusRequest.Usage.USAGE_MEDIA, BDPAudioFocusRequest.ShareMode.SHARE, this);
        }
        MediaService mediaService = this.k;
        if (mediaService != null) {
            resultAcquireAudioFocus = mediaService.acquireAudioFocus(this.l);
        } else {
            resultAcquireAudioFocus = null;
        }
        if (resultAcquireAudioFocus != BDPAudioFocusRequest.Result.FOCUS_REQUEST_GRANTED) {
            AppBrandLogger.e("LiveComponentContext", "acquireAudioFocus fail", resultAcquireAudioFocus);
        }
        this.c.play();
    }

    public final void LJFF(boolean z) {
        this.c.muted(z);
    }

    public final void LIZ(C1810840x79 textureView) {
        Intrinsics.checkNotNullParameter(textureView, "textureView");
        this.g = textureView;
        Intrinsics.checkNotNull(textureView);
        textureView.setSurfaceTextureListener(this.d);
        LJ(new IGameTTLivePlayer.DisplayMode(IGameTTLivePlayer.ObjectFit.CONTAIN, IGameTTLivePlayer.Orientation.VERTICAL));
    }

    @Override // com.tt.miniapp.manager.NetStateManager.NetStateChangeListener
    public final void onNetStateChange(NetStateManager.NetworkType newNetworkType) {
        boolean zIsPlaying;
        Intrinsics.checkNotNullParameter(newNetworkType, "newNetworkType");
        if (newNetworkType.isAvailable() && this.n) {
            LIZJ();
            zIsPlaying = false;
        } else {
            zIsPlaying = this.c.isPlaying();
        }
        this.n = zIsPlaying;
    }

    public final void LIZIZ(View targetView) throws JSONException {
        C1CB3 c1cb3;
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        if (!this.h) {
            return;
        }
        MediaService mediaService = this.k;
        if (mediaService != null) {
            mediaService.exitFullScreen(targetView);
        }
        if ((this.b.getParent() instanceof C1CCA) && (c1cb3 = this.i) != null) {
            LivePlayer livePlayer = this.b;
            Intrinsics.checkNotNull(c1cb3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(livePlayer, c1cb3);
        }
        this.h = false;
        this.b.LIZIZ(false, MediaService.ScreenOrientation.PORTRAIT);
    }

    public final void LJ(IGameTTLivePlayer.DisplayMode displayMode) {
        Intrinsics.checkNotNullParameter(displayMode, "displayMode");
        IGameTTLivePlayer.DisplayMode displayMode2 = this.j;
        if (displayMode2 != null) {
            Intrinsics.checkNotNull(displayMode2);
            if (displayMode2.getObjectFit() == displayMode.getObjectFit()) {
                IGameTTLivePlayer.DisplayMode displayMode3 = this.j;
                Intrinsics.checkNotNull(displayMode3);
                if (displayMode3.getDisplayOrientation() == displayMode.getDisplayOrientation()) {
                    return;
                }
            }
        }
        TextureView textureView = this.g;
        if (textureView instanceof C1810840x79) {
            Intrinsics.checkNotNull(textureView, "null cannot be cast to non-null type com.minigame.merge.miniapp.component.nativeview.liveplayer.view.LivePlayerTextureView");
            C1810840x79 c1810840x79 = (C1810840x79) textureView;
            c1810840x79.getClass();
            c1810840x79.d = displayMode;
            c1810840x79.requestLayout();
        }
        this.j = displayMode;
    }

    public final void LJI(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!TextUtils.equals(this.f, url)) {
            if (!TextUtils.isEmpty(this.f)) {
                this.c.reset();
            }
            this.f = url;
            this.c.setDataSource(url, new LinkedHashMap(), null);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.entity.BDPAudioFocusRequest.OnAudioFocusChangedListener
    public final void onAudioFocusChanged(BDPAudioFocusRequest.FocusType state) {
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C1795990wjC.LIZ[state.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i != 4 && i != 5) {
                    AppBrandLogger.i("LiveComponentContext", "onAudioFocusChanged  unexpected state", state);
                    return;
                }
                synchronized (this) {
                    this.f3757m = this.c.isPlaying();
                }
                this.c.stop();
                return;
            }
            synchronized (this) {
                this.f3757m = false;
            }
            MediaService mediaService = this.k;
            if (mediaService != null) {
                mediaService.abandonAudioFocus(this.l);
            }
            this.c.stop();
            return;
        }
        if (!this.f3757m) {
            return;
        }
        synchronized (this) {
            this.f3757m = false;
        }
        this.c.play();
    }

    public final void LIZLLL(View targetView, MediaService.ScreenOrientation direction, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(direction, "direction");
        if (this.h) {
            return;
        }
        if (this.b.getParent() instanceof C1CCA) {
            ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.minigame.merge.miniapp.view.webcore.AbsoluteLayout.LayoutParams");
            this.i = (C1CB3) layoutParams;
        }
        int iOptInt = jSONObject.optInt("zIndex");
        C1CB3 c1cb3 = new C1CB3(new ViewGroup.LayoutParams(-1, -1));
        c1cb3.LIZ = 0;
        c1cb3.LIZIZ = 0;
        c1cb3.LIZJ = iOptInt;
        c1cb3.LIZLLL = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, c1cb3);
        MediaService mediaService = this.k;
        if (mediaService != null) {
            mediaService.enterFullScreen(targetView, direction);
        }
        this.h = true;
        this.b.LIZIZ(true, direction);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wjD] */
    public C1810850x7A(Context application, C2230111CAc livePlayerComponent, LivePlayer component, IGameTTLivePlayer livePlayer) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(livePlayerComponent, "livePlayerComponent");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(livePlayer, "livePlayer");
        this.a = livePlayerComponent;
        this.b = component;
        this.c = livePlayer;
        this.d = new TextureView.SurfaceTextureListener() { // from class: X.0wjD
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                AppBrandLogger.d("LiveComponentContext", "onSurfaceTextureDestroyed");
                TextureView textureView = this.a.g;
                if (textureView != null) {
                    textureView.setKeepScreenOn(false);
                }
                C1782450wNM c1782450wNM = this.a.e;
                if (c1782450wNM == null) {
                    return true;
                }
                Intrinsics.checkNotNull(c1782450wNM);
                if (c1782450wNM.LIZ()) {
                    return true;
                }
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSurfaceTextureSizeChanged width:");
                sb.append(i);
                sb.append(" height:");
                sb.append(i2);
                AppBrandLogger.d("LiveComponentContext", StringBuilderCache.release(sb));
                this.a.c.setSurface(new Surface(surface));
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSurfaceTextureAvailable width:");
                sb.append(i);
                sb.append(" height:");
                sb.append(i2);
                AppBrandLogger.d("LiveComponentContext", StringBuilderCache.release(sb));
                C1782450wNM c1782450wNM = this.a.e;
                if (c1782450wNM != null) {
                    Intrinsics.checkNotNull(c1782450wNM);
                    if (c1782450wNM.LIZIZ.isValid() && c1782450wNM.LIZLLL) {
                        TextureView textureView = this.a.g;
                        if (textureView != null) {
                            textureView.setSurfaceTexture(surfaceTexture);
                            return;
                        }
                        return;
                    }
                }
                C1782450wNM c1782450wNM2 = this.a.e;
                if (c1782450wNM2 != null) {
                    c1782450wNM2.LIZ();
                }
                C1810850x7A c1810850x7A = this.a;
                C1782450wNM c1782450wNM3 = new C1782450wNM(new Surface(surfaceTexture), surfaceTexture);
                c1810850x7A.e = c1782450wNM3;
                IGameTTLivePlayer iGameTTLivePlayer = c1810850x7A.c;
                Intrinsics.checkNotNull(c1782450wNM3);
                iGameTTLivePlayer.setSurface(c1782450wNM3.LIZIZ);
            }
        };
        this.f = "";
        livePlayer.setListener(new TTGameLivePlayerListenerAdapter() { // from class: X.0x78
            @Override // com.byted.mgl.merge.service.api.liveplayer.listener.TTGameLivePlayerListenerAdapter, com.byted.mgl.merge.service.api.liveplayer.listener.IGameTTLivePlayerListener
            public final void onMonitorLog(JSONObject jSONObject) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMonitorLog data:");
                sb.append(jSONObject);
                AppBrandLogger.i("LiveComponentContext", StringBuilderCache.release(sb));
            }

            @Override // com.byted.mgl.merge.service.api.liveplayer.listener.TTGameLivePlayerListenerAdapter, com.byted.mgl.merge.service.api.liveplayer.listener.IGameTTLivePlayerListener
            public final void onError(IGameTTLivePlayer.LiveError errorType) throws JSONException {
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                AppBrandLogger.i("LiveComponentContext", "onError");
                C484670Iso c484670Iso = this.LIZ.a.a;
                int code = errorType.getCode();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", this.LIZ.f);
                jSONObject.put("errorMsg", errorType.getMessage());
                jSONObject.put("networkStatus", (Object) null);
                C486640Ivz.LIZJ(c484670Iso, null, null, "mp_live_player_error", code, jSONObject);
                LivePlayer livePlayer2 = this.LIZ.b;
                livePlayer2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("livePlayerId", livePlayer2.b.getComponentId());
                jSONObject2.put("data", livePlayer2.e.opt("data"));
                C2230111CAc c2230111CAc = livePlayer2.b;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "data.toString()");
                c2230111CAc.publishEventToJsc("onLivePlayerError", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }

            @Override // com.byted.mgl.merge.service.api.liveplayer.listener.TTGameLivePlayerListenerAdapter, com.byted.mgl.merge.service.api.liveplayer.listener.IGameTTLivePlayerListener
            public final void onPlayStateChanged(IGameTTLivePlayer.PlayerState state) throws JSONException {
                Intrinsics.checkNotNullParameter(state, "state");
                int i = C1810750x70.LIZ[state.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                AppBrandLogger.i("LiveComponentContext", "onPlayStateChanged:", state);
                                return;
                            } else {
                                this.LIZ.b.LIZJ(2006);
                                return;
                            }
                        }
                        this.LIZ.b.LIZJ(2007);
                        return;
                    }
                    this.LIZ.b.LIZJ(2007);
                    return;
                }
                this.LIZ.b.LIZJ(2004);
            }

            @Override // com.byted.mgl.merge.service.api.liveplayer.listener.TTGameLivePlayerListenerAdapter, com.byted.mgl.merge.service.api.liveplayer.listener.IGameTTLivePlayerListener
            public final void onVideoSizeChanged(int i, int i2) throws JSONException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVideoSizeChanged videoWidth:");
                sb.append(i);
                sb.append(" videoHeight:");
                sb.append(i2);
                AppBrandLogger.i("LiveComponentContext", StringBuilderCache.release(sb));
                TextureView textureView = this.LIZ.g;
                if (textureView instanceof C1810840x79) {
                    Intrinsics.checkNotNull(textureView, "null cannot be cast to non-null type com.minigame.merge.miniapp.component.nativeview.liveplayer.view.LivePlayerTextureView");
                    C1810840x79 c1810840x79 = (C1810840x79) textureView;
                    c1810840x79.b = i;
                    c1810840x79.c = i2;
                    c1810840x79.requestLayout();
                }
                this.LIZ.b.LIZJ(2009);
            }
        });
        this.k = (MediaService) livePlayerComponent.a.getService(MediaService.class);
        NetStateManager.getInst().registerNetStateChangeReceiver(this);
    }
}
