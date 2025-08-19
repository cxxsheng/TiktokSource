package X;

import Y.AObserverS263S0100000_33;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tKL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1665260tKL implements InterfaceC20181013r3 {
    public final C1025120cfr a;
    public final ICommonHorizonView b;
    public final String c;
    public Map<String, Integer> d;
    public int e;
    public int f;
    public int g;
    public final AdFeedPlayerVM h;
    public final C1673740tY1 i;
    public final AObserverS263S0100000_33 j;

    @Override // X.InterfaceC20181013r3
    public final void LLILZIL() {
    }

    @Override // X.InterfaceC20181013r3
    public final void onBufferedPercent(String str, long j, int i) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onBufferedTimeMs(String str, long j) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onBuffering(String str, boolean z) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onCompleteLoaded(String str, boolean z) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onDecoderBuffering(String str, boolean z) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPausePlay(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayCompleted(String str, int i) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayCompletedFirstTime(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayFailed(String str, MediaError mediaError) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayPause(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayPrepare(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayRelease(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayStop(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayStop(String str, JSONObject jSONObject) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlaying(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPreRenderReady(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPreparePlay(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onResumePlay(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onRetryOnError(String str, MediaError mediaError) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onSeekEnd(String str, boolean z) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onSeekStart(String str, int i, float f) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onVideoSizeChanged(String str, int i, int i2) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayCompleted(String str) {
        int iIntValue;
        C1673830tYA<Integer> c1673830tYA;
        SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
        String str2 = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayCompleted:");
        sb.append(this.d.get(str));
        splashAdLogger.d(str2, StringBuilderCache.release(sb));
        Integer num = this.d.get(str);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        String str3 = this.c;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkPlayCompleted:");
        sb2.append(iIntValue);
        sb2.append(" : ");
        sb2.append(this.f);
        splashAdLogger.d(str3, StringBuilderCache.release(sb2));
        if (iIntValue != this.f) {
            this.f = iIntValue;
            this.e = -1;
            AdFeedPlayerVM adFeedPlayerVM = this.h;
            if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.u) != null) {
                c1673830tYA.setValue(Integer.valueOf(iIntValue));
            }
        }
    }

    public C1665260tKL(C1025120cfr c1025120cfr, CommonHorizonView commonHorizonView) {
        AdFeedPlayerVM adFeedPlayerVM;
        Intrinsics.checkNotNullParameter(commonHorizonView, "commonHorizonView");
        this.a = c1025120cfr;
        this.b = commonHorizonView;
        this.c = "AdSlidesPlayerListener";
        this.d = MapsKt__MapsKt.emptyMap();
        this.e = -1;
        this.f = -1;
        this.g = -1;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(c1025120cfr, null, true);
        if (viewModelProviderLIZ != null) {
            adFeedPlayerVM = (AdFeedPlayerVM) viewModelProviderLIZ.get(AdFeedPlayerVM.class);
        } else {
            adFeedPlayerVM = null;
        }
        this.h = adFeedPlayerVM;
        ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(c1025120cfr, null, true);
        this.i = viewModelProviderLIZ2 != null ? (C1673740tY1) viewModelProviderLIZ2.get(C1673740tY1.class) : null;
        this.j = new AObserverS263S0100000_33(this, 31);
    }

    @Override // X.InterfaceC20181013r3
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        int iIntValue;
        C1673830tYA<Integer> c1673830tYA;
        C1673830tYA<String> c1673830tYA2;
        AdFeedPlayerVM adFeedPlayerVM = this.h;
        if (adFeedPlayerVM != null && (c1673830tYA2 = adFeedPlayerVM.s) != null) {
            c1673830tYA2.setValue(str);
        }
        SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
        String str2 = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRenderFirstFrame:");
        sb.append(this.d.get(str));
        splashAdLogger.d(str2, StringBuilderCache.release(sb));
        Integer num = this.d.get(str);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        this.g = iIntValue;
        String str3 = this.c;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkPlayStart:");
        sb2.append(iIntValue);
        sb2.append(" : ");
        sb2.append(this.e);
        splashAdLogger.d(str3, StringBuilderCache.release(sb2));
        if (iIntValue != this.e) {
            this.e = iIntValue;
            this.f = -1;
            AdFeedPlayerVM adFeedPlayerVM2 = this.h;
            if (adFeedPlayerVM2 != null && (c1673830tYA = adFeedPlayerVM2.f8461t) != null) {
                c1673830tYA.setValue(Integer.valueOf(iIntValue));
            }
        }
    }

    @Override // X.InterfaceC20181013r3
    public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        C1036660cyT.onPlayerInternalEvent(this, str, i, jSONObject);
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayProgressChange(String str, long j, long j2) {
        int iIntValue;
        C1673830tYA<Pair<Integer, Long>> c1673830tYA;
        Integer num = this.d.get(str);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (this.g != iIntValue) {
            onRenderFirstFrame(str, null);
        }
        AdFeedPlayerVM adFeedPlayerVM = this.h;
        if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.w) != null) {
            c1673830tYA.setValue(new Pair<>(Integer.valueOf(iIntValue), Long.valueOf(j)));
        }
    }
}
