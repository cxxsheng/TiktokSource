package X;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.view.SurfaceHolder;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.14JC, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14JC implements InterfaceC2307741FEr {
    public final TTVideoEngine LIZ;
    public final AudioManager LIZIZ;
    public final C1828810xa8 LIZJ;
    public final AudioFocusRequest LIZLLL;
    public String LJ;
    public String LJFF;

    @Override // X.InterfaceC2307741FEr
    public final void play() {
        LJI();
    }

    @Override // X.InterfaceC2307741FEr
    public final void resume() {
        LJI();
    }

    public final boolean LIZJ() {
        if (this.LIZ.getPlaybackState() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2307741FEr
    public final void pause() {
        LIZIZ();
        this.LIZ.pause();
    }

    @Override // X.InterfaceC2307741FEr
    public final void release() {
        LIZIZ();
        this.LIZ.release();
    }

    public final void LIZIZ() {
        AudioFocusRequest audioFocusRequest;
        if (Build.VERSION.SDK_INT >= 26 && (audioFocusRequest = this.LIZLLL) != null) {
            AudioManager audioManager = this.LIZIZ;
            if (audioManager != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocusRequest(audioManager, audioFocusRequest);
                return;
            }
            return;
        }
        AudioManager audioManager2 = this.LIZIZ;
        if (audioManager2 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager2, this.LIZJ);
    }

    public final void LJI() {
        Integer numValueOf;
        AudioFocusRequest audioFocusRequest;
        try {
            if (Build.VERSION.SDK_INT >= 26 && (audioFocusRequest = this.LIZLLL) != null) {
                AudioManager audioManager = this.LIZIZ;
                if (audioManager != null) {
                    numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager, audioFocusRequest));
                } else {
                    return;
                }
            } else {
                AudioManager audioManager2 = this.LIZIZ;
                if (audioManager2 != null) {
                    numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager2, this.LIZJ, 3, 1));
                } else {
                    return;
                }
            }
            if (numValueOf != null && numValueOf.intValue() == 1) {
                this.LIZ.play();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.vid29", "st", "java/lang/Exception", ProfileManager.VERSION);
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(e, (String) null);
        }
    }

    public final void LJ(C1795710wik c1795710wik) {
        this.LIZ.setListener(c1795710wik);
    }

    @Override // X.InterfaceC2307741FEr
    public final boolean LIZ(Video video) {
        String str;
        Intrinsics.checkNotNullParameter(video, "video");
        if (!(!C0G0D.LIZIZ(video.getPlayAddr().getUrlList()).isEmpty())) {
            return false;
        }
        List<String> urlList = video.getPlayAddr().getUrlList();
        if (urlList == null || (str = urlList.get(0)) == null) {
            str = "";
        }
        return LJFF(str);
    }

    public final boolean LIZLLL(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if ((!StringsKt__StringsKt.isBlank(filePath)) && !Intrinsics.areEqual(this.LJFF, filePath)) {
            C14JD.LIZIZ.LIZ().LIZ(filePath);
            this.LIZ.setLocalURL(filePath);
            this.LJFF = filePath;
            return true;
        }
        return false;
    }

    public final boolean LJFF(String videoUrl) {
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        if ((!StringsKt__StringsKt.isBlank(videoUrl)) && !Intrinsics.areEqual(this.LJ, videoUrl)) {
            C14JD.LIZIZ.LIZ().LIZ(videoUrl);
            this.LIZ.setDirectUrlUseDataLoader(videoUrl, String.valueOf(videoUrl.hashCode()));
            this.LJ = videoUrl;
            return true;
        }
        return false;
    }

    public C14JC(Context context, SurfaceHolder surfaceHolder) {
        AudioManager audioManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(surfaceHolder, "surfaceHolder");
        C14JD c14jdLIZ = C14JD.LIZIZ.LIZ();
        synchronized (c14jdLIZ) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.vid201", "stdloa1", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (!c14jdLIZ.LIZ) {
                TTVideoEngine.setIntValue(3, 10);
                TTVideoEngine.setIntValue(2, 10);
                TTVideoEngine.setIntValue(1, 104857600);
                TTVideoEngine.setStringValue(0, C639490Ovw.LIZ(context));
                TTVideoEngine.startDataLoader(context.getApplicationContext());
                c14jdLIZ.LIZ = true;
            }
        }
        TTVideoEngine tTVideoEngine = new TTVideoEngine(context.getApplicationContext(), 0);
        tTVideoEngine.setIntOption(BalanceExecutionNormalLow.ID, 1);
        tTVideoEngine.setSurfaceHolder(surfaceHolder);
        tTVideoEngine.setLooping(true);
        this.LIZ = tTVideoEngine;
        Object systemService = context.getSystemService("audio");
        AudioFocusRequest audioFocusRequestBuild = null;
        if (systemService instanceof AudioManager) {
            audioManager = (AudioManager) systemService;
        } else {
            audioManager = null;
        }
        this.LIZIZ = audioManager;
        C1828810xa8 c1828810xa8 = C1828810xa8.a;
        this.LIZJ = c1828810xa8;
        if (Build.VERSION.SDK_INT >= 26) {
            AudioFocusRequest.Builder willPauseWhenDucked = new AudioFocusRequest.Builder(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(3).build()).setWillPauseWhenDucked(false);
            CallbackContextCarrier.captureAndSet(c1828810xa8);
            audioFocusRequestBuild = willPauseWhenDucked.setOnAudioFocusChangeListener(c1828810xa8).build();
        }
        this.LIZLLL = audioFocusRequestBuild;
        this.LJ = "";
        this.LJFF = "";
    }
}
