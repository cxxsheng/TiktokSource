package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.viewmodel.PreviewVideoPlayVM;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kKJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319280kKJ extends AbstractC1314280kCF implements InterfaceC20091213cZ, IPlayListener {
    public final String b;
    public final C1314260kCD c;
    public FrameLayout d;
    public CoverImageView e;
    public CoverImageView f;
    public View g;
    public InterfaceC1662260tFV h;
    public Aweme i;
    public PreviewVideoPlayVM j;
    public C1314310kCI k;
    public boolean l;

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ Surface getSurface() {
        return null;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ boolean isUseTextureViewDirectly() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
        IPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
        IPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onBuffering(boolean z) {
        IPlayListener.CC.$default$onBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
        IPlayListener.CC.$default$onCompleteLoaded(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
        IPlayListener.CC.$default$onDecoderBuffering(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onDecoderBuffering(boolean z) {
        IPlayListener.CC.$default$onDecoderBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPausePlay(String str) {
        IPlayListener.CC.$default$onPausePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayCompleted(String str) {
        IPlayListener.CC.$default$onPlayCompleted(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        IPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
        IPlayListener.CC.$default$onPlayFailed(this, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayPause(String str) {
        IPlayListener.CC.$default$onPlayPause(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayPrepare(String str) {
        IPlayListener.CC.$default$onPlayPrepare(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayProgressChange(float f) {
        IPlayListener.CC.$default$onPlayProgressChange(this, f);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
        IPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayRelease(String str) {
        IPlayListener.CC.$default$onPlayRelease(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayStop(String str) {
        IPlayListener.CC.$default$onPlayStop(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
        IPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        IPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlaying(String str) {
        IPlayListener.CC.$default$onPlaying(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
    public final /* synthetic */ void onPreRenderReady(String str) {
        OnPreRenderListener.CC.$default$onPreRenderReady(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPreparePlay(String str) {
        IPlayListener.CC.$default$onPreparePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        IPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
        IPlayListener.CC.$default$onRenderReady(this, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onResumePlay(String str) {
        IPlayListener.CC.$default$onResumePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
        IPlayListener.CC.$default$onRetryOnError(this, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
        IPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onSeekEnd(String str, boolean z) {
        IPlayListener.CC.$default$onSeekEnd(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onSeekStart(String str, int i, float f) {
        IPlayListener.CC.$default$onSeekStart(this, str, i, f);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        IPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        IPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ boolean useForSharePlayer() {
        return false;
    }

    @Override // X.InterfaceC20091213cZ
    public final FrameLayout getPlayViewContainer() {
        return this.d;
    }

    @Override // X.AbstractC1314280kCF
    public final void LIZJ() {
        InterfaceC1662260tFV interfaceC1662260tFV = this.h;
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.LJIIIZ(null);
            interfaceC1662260tFV.stop();
            interfaceC1662260tFV.release();
        }
    }

    @Override // X.AbstractC1314280kCF
    public final void LIZLLL() {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try pause ");
        Aweme aweme = this.i;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        CrashlyticsWrapper.log(4, "TAGVideoPlayModule", StringBuilderCache.release(sb));
        InterfaceC1662260tFV interfaceC1662260tFV = this.h;
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.pause();
        }
    }

    @Override // X.AbstractC1314280kCF
    public final void LJ() {
        MutableLiveData<Boolean> mutableLiveData;
        String aid;
        PreviewVideoPlayVM previewVideoPlayVM = this.j;
        if (previewVideoPlayVM != null && (mutableLiveData = previewVideoPlayVM.f) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try resume ");
            Aweme aweme = this.i;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            CrashlyticsWrapper.log(4, "TAGVideoPlayModule", StringBuilderCache.release(sb));
            InterfaceC1662260tFV interfaceC1662260tFV = this.h;
            if (interfaceC1662260tFV != null) {
                interfaceC1662260tFV.resume();
            }
        }
    }

    public final void LJI() {
        UrlModel originCover;
        Video video;
        MutableLiveData<Boolean> mutableLiveData;
        CoverImageView coverImageView = this.e;
        if (coverImageView != null) {
            coverImageView.setVisibility(8);
        }
        this.l = true;
        C1314310kCI c1314310kCI = this.k;
        if (c1314310kCI != null && (mutableLiveData = c1314310kCI.a) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        CoverImageView coverImageView2 = this.f;
        if (coverImageView2 != null && !coverImageView2.isDrawableReady()) {
            Aweme aweme = this.i;
            if (aweme != null && (video = aweme.getVideo()) != null) {
                originCover = video.getOriginCover();
            } else {
                originCover = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(originCover));
            lightenImageRequestBuilderLoad.callerId("PreviewVideoPlayFragment_IMAGE");
            lightenImageRequestBuilderLoad.into(this.f);
            lightenImageRequestBuilderLoad.display();
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        MutableLiveData<Boolean> mutableLiveData;
        PreviewVideoPlayVM previewVideoPlayVM = this.j;
        if (previewVideoPlayVM != null && (mutableLiveData = previewVideoPlayVM.f) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onRenderFirstFrameFromResume(String str) {
        MutableLiveData<String> mutableLiveData;
        PreviewVideoPlayVM previewVideoPlayVM = this.j;
        if (previewVideoPlayVM != null && (mutableLiveData = previewVideoPlayVM.c) != null) {
            if (str == null) {
                str = "";
            }
            mutableLiveData.setValue(str);
        }
    }

    @Override // X.AbstractC1314280kCF
    public final void LJFF(View view) {
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        this.j = (PreviewVideoPlayVM) ViewModelProviders.of(this.c).get(PreviewVideoPlayVM.class);
        C1314310kCI c1314310kCI = (C1314310kCI) ViewModelProviders.of(this.c).get(C1314310kCI.class);
        this.k = c1314310kCI;
        PreviewVideoPlayVM previewVideoPlayVM = this.j;
        if (previewVideoPlayVM != null) {
            if (c1314310kCI != null && (mutableLiveData = c1314310kCI.a) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
            }
            previewVideoPlayVM.Yk1(this.b);
            previewVideoPlayVM.a.observe(this.c, new C509090Jr6(new ALambdaS912S0100000_28(this, 80)));
            previewVideoPlayVM.c.observe(this.c, new C509090Jr6(new ALambdaS912S0100000_28(this, 81)));
            previewVideoPlayVM.b.observe(this.c, new C509090Jr6(new ALambdaS912S0100000_28(this, 82)));
            previewVideoPlayVM.d.observe(this.c, new C509090Jr6(new ALambdaS912S0100000_28(this, 83)));
            previewVideoPlayVM.e.observe(this.c, new C509090Jr6(new ALambdaS912S0100000_28(this, 84)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1319280kKJ(String str, C1314260kCD fragment) {
        super(R.id.ulj);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = str;
        this.c = fragment;
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onBuffering(String str, boolean z) {
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        PreviewVideoPlayVM previewVideoPlayVM = this.j;
        if (previewVideoPlayVM != null && (mutableLiveData = previewVideoPlayVM.e) != null) {
            if (str == null) {
                str = "";
            }
            mutableLiveData.setValue(new Pair<>(str, Boolean.valueOf(z)));
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayFailed(String str, MediaError mediaError) {
        MutableLiveData<Pair<String, MediaError>> mutableLiveData;
        PreviewVideoPlayVM previewVideoPlayVM = this.j;
        if (previewVideoPlayVM != null && (mutableLiveData = previewVideoPlayVM.d) != null) {
            if (str == null) {
                str = "";
            }
            mutableLiveData.setValue(new Pair<>(str, mediaError));
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        MutableLiveData<Pair<String, PlayerFirstFrameEvent>> mutableLiveData;
        PreviewVideoPlayVM previewVideoPlayVM = this.j;
        if (previewVideoPlayVM != null && (mutableLiveData = previewVideoPlayVM.b) != null) {
            if (str == null) {
                str = "";
            }
            mutableLiveData.setValue(new Pair<>(str, playerFirstFrameEvent));
        }
    }

    @Override // X.AbstractC1314280kCF
    public final void LIZIZ(Context context, LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a40, parent, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uj1);
        this.e = (CoverImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uhv);
        this.f = (CoverImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uhw);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ull);
        InterfaceC1662260tFV interfaceC1662260tFVCreatePlayer = C01VX.LIZ().createPlayer();
        interfaceC1662260tFVCreatePlayer.LIZLLL(this);
        interfaceC1662260tFVCreatePlayer.LJIIIZ(this);
        this.h = interfaceC1662260tFVCreatePlayer;
    }
}
