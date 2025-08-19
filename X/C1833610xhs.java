package X;

import Y.AUListenerS218S0100000_34;
import android.animation.ValueAnimator;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.PowerManager;
import android.view.animation.LinearInterpolator;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMAudioPlayScreenOnSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAudioFixSensorSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImNearByEarPlayAudioOpt;
import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xhs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1833610xhs implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener, SensorEventListener {
    public final InterfaceC1751530vZU a;
    public MediaPlayer b;
    public C1751290vZ6 c;
    public ValueAnimator d;
    public AudioManager e;
    public C1833600xhr f;
    public boolean g;
    public SensorManager h;
    public Sensor i;
    public PowerManager.WakeLock j;
    public PowerManager.WakeLock k;
    public final long l;

    /* renamed from: m, reason: collision with root package name */
    public SensorEventListener f3800m;
    public volatile boolean n;
    public boolean o;
    public volatile boolean p;

    public final boolean LIZLLL() {
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            return false;
        }
        return true;
    }

    public final void LJIIL() {
        AudioManager audioManager;
        if (this.g && (audioManager = this.e) != null) {
            if (this.f == null) {
                this.f = new C1833600xhr(this);
            }
            Intrinsics.checkNotNull(audioManager);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager, this.f);
            this.g = false;
        }
    }

    public final boolean LJ() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        boolean zLJ = platformAbility.getPermission().LJ(C1740710vI2.LIZJ(), "android.permission.BLUETOOTH_CONNECT");
        if (ImNearByEarPlayAudioOpt.LIZ() && zLJ) {
            return platformAbility.getPerfOpt().LJJJJZ(C1740710vI2.LIZJ());
        }
        AudioManager audioManager = this.e;
        if (audioManager != null) {
            return audioManager.isWiredHeadsetOn();
        }
        return false;
    }

    public final void LIZIZ() {
        if (this.e == null) {
            this.e = (AudioManager) ContextCompat.getSystemService(C1740710vI2.LIZJ(), AudioManager.class);
        }
        if (this.h == null) {
            this.h = (SensorManager) ContextCompat.getSystemService(C1740710vI2.LIZJ(), SensorManager.class);
        }
        SensorManager sensorManager = this.h;
        if (sensorManager != null && this.i == null) {
            this.i = SensorEntry.Companion.getDefaultSensor(sensorManager, 8, TokenCert.Companion.with("bpea-im_audio_message_proximity_sensor"));
        }
        PowerManager powerManager = (PowerManager) ContextCompat.getSystemService(C1740710vI2.LIZJ(), PowerManager.class);
        if (powerManager != null) {
            if (this.j == null) {
                this.j = powerManager.newWakeLock(32, "Aweme-IM:audio_player_lock");
            }
            if (((Boolean) IMAudioPlayScreenOnSetting.LIZ.getValue()).booleanValue() && this.k == null) {
                this.k = powerManager.newWakeLock(6, "Aweme-IM:audio_player_dim_lock");
            }
        }
        if (this.f == null) {
            this.f = new C1833600xhr(this);
        }
    }

    public final boolean LIZJ() throws IllegalArgumentException {
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer == null) {
            this.b = new MediaPlayer();
        } else {
            mediaPlayer.reset();
        }
        MediaPlayer mediaPlayer2 = this.b;
        if (mediaPlayer2 != null) {
            mediaPlayer2.setVolume(1.0f, 1.0f);
        }
        MediaPlayer mediaPlayer3 = this.b;
        if (mediaPlayer3 != null) {
            mediaPlayer3.setLooping(false);
        }
        MediaPlayer mediaPlayer4 = this.b;
        if (mediaPlayer4 != null) {
            mediaPlayer4.setOnErrorListener(this);
        }
        MediaPlayer mediaPlayer5 = this.b;
        if (mediaPlayer5 != null) {
            mediaPlayer5.setOnCompletionListener(this);
        }
        MediaPlayer mediaPlayer6 = this.b;
        if (mediaPlayer6 != null) {
            mediaPlayer6.setOnPreparedListener(this);
        }
        try {
            if (this.p) {
                MediaPlayer mediaPlayer7 = this.b;
                if (mediaPlayer7 != null) {
                    mediaPlayer7.setAudioAttributes(new AudioAttributes.Builder().setLegacyStreamType(3).build());
                }
                AudioManager audioManager = this.e;
                if (audioManager != null) {
                    audioManager.setSpeakerphoneOn(true);
                }
                AudioManager audioManager2 = this.e;
                if (audioManager2 != null) {
                    audioManager2.setMode(0);
                    return true;
                }
            } else {
                MediaPlayer mediaPlayer8 = this.b;
                if (mediaPlayer8 != null) {
                    mediaPlayer8.setAudioAttributes(new AudioAttributes.Builder().setLegacyStreamType(0).build());
                }
                AudioManager audioManager3 = this.e;
                if (audioManager3 != null) {
                    audioManager3.setSpeakerphoneOn(false);
                }
                AudioManager audioManager4 = this.e;
                if (audioManager4 != null) {
                    audioManager4.setMode(2);
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.inp.au.aud8", "inpla", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ("initPlayer error");
            CrashlyticsWrapper.logException(e);
            LJIIJ(false);
            InterfaceC1751530vZU interfaceC1751530vZU = this.a;
            C1751290vZ6 c1751290vZ6 = this.c;
            if (c1751290vZ6 != null) {
                c1751290vZ6.LIZ(AudioPlayStatus.PLAY_ON_ERROR);
            } else {
                c1751290vZ6 = null;
            }
            interfaceC1751530vZU.LIZ(c1751290vZ6);
            return false;
        }
    }

    public final void LJIILLIIL() {
        AudioManager audioManager;
        if (this.e == null) {
            this.e = (AudioManager) ContextCompat.getSystemService(C1740710vI2.LIZJ(), AudioManager.class);
        }
        boolean z = true;
        if (!this.g && (audioManager = this.e) != null) {
            if (this.f == null) {
                this.f = new C1833600xhr(this);
            }
            Intrinsics.checkNotNull(audioManager);
            C1833600xhr c1833600xhr = this.f;
            PlatformAbility.LIZIZ.getHostEnv().LIZJ();
            int iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager, c1833600xhr, 3, 2);
            if (iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus == 1) {
                this.g = true;
            } else {
                C1833620xht.LIZ(null, null, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestResult: ");
            sb.append(iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus);
            IMLog.i(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("audioFocus: ");
        sb2.append(this.g);
        sb2.append(", audioManager: ");
        if (this.e != null) {
            z = false;
        }
        sb2.append(z);
        IMLog.i(StringBuilderCache.release(sb2));
        C1833620xht.LIZ(Boolean.valueOf(this.g), this.e, null);
    }

    public final void LJIIIIZZ(C1751290vZ6 c1751290vZ6) {
        String str;
        this.c = c1751290vZ6;
        if (c1751290vZ6 != null) {
            str = c1751290vZ6.LIZLLL;
        } else {
            str = null;
        }
        LJIILIIL(str);
    }

    public final void LJIIZILJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" unregisterSensor ");
        IMLog.i(StringBuilderCache.release(sb));
        this.n = false;
        SensorManager sensorManager = this.h;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }

    public final void LJFF(boolean z) {
        PowerManager.WakeLock wakeLock;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("operateScreen: ");
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
        if (z) {
            PowerManager.WakeLock wakeLock2 = this.j;
            if (wakeLock2 != null) {
                wakeLock2.setReferenceCounted(false);
            }
            PowerManager.WakeLock wakeLock3 = this.j;
            if (wakeLock3 != null) {
                wakeLock3.release();
                return;
            }
            return;
        }
        PowerManager.WakeLock wakeLock4 = this.j;
        if (wakeLock4 == null || wakeLock4.isHeld() || (wakeLock = this.j) == null) {
            return;
        }
        wakeLock.acquire(this.l);
    }

    public final void LJIIJJI(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reset from = ");
        sb.append(from);
        IMLog.i(StringBuilderCache.release(sb));
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.o = false;
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
        }
        if (!this.p) {
            this.p = true;
            IMLog.i("wakeup screen");
            LJFF(true);
        }
        LJIIL();
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        Intrinsics.checkNotNullParameter(mediaPlayer, "mediaPlayer");
        MediaPlayer mediaPlayer2 = this.b;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
        }
        C1751290vZ6 c1751290vZ6 = null;
        this.b = null;
        IMLog.i("onCompletion");
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        InterfaceC1751530vZU interfaceC1751530vZU = this.a;
        C1751290vZ6 c1751290vZ62 = this.c;
        if (c1751290vZ62 != null) {
            c1751290vZ62.LIZ(AudioPlayStatus.PLAY_ON_COMPLETE);
            c1751290vZ6 = c1751290vZ62;
        }
        interfaceC1751530vZU.LIZ(c1751290vZ6);
        LJI(false);
    }

    public final void LIZ(boolean z) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        C1751420vZJ c1751420vZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeModel, isCloseFace: ");
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
        if (this.p == z) {
            this.p = !z;
            C1751290vZ6 c1751290vZ6 = this.c;
            if (c1751290vZ6 != null && (c1751420vZJ = c1751290vZ6.LJ) != null) {
                c1751420vZJ.LIZJ = 0;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("changeModel, isNormalModel: ");
            sb2.append(this.p);
            IMLog.i(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("isNormalModel = ");
            sb3.append(this.p);
            LJIILIIL(StringBuilderCache.release(sb3));
        }
        IMLog.i("changeModel, operateScreen");
        LJFF(!z);
    }

    public final void LJI(boolean z) {
        PowerManager.WakeLock wakeLock;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("operateScreenOn: ");
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
        if (!((Boolean) IMAudioPlayScreenOnSetting.LIZ.getValue()).booleanValue()) {
            return;
        }
        try {
            if (z) {
                PowerManager.WakeLock wakeLock2 = this.k;
                if (wakeLock2 != null) {
                    wakeLock2.acquire(this.l);
                    return;
                }
                return;
            }
            PowerManager.WakeLock wakeLock3 = this.k;
            if (wakeLock3 != null && wakeLock3.isHeld() && (wakeLock = this.k) != null) {
                wakeLock.release();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.inp.au.aud8", "opescro", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
        }
    }

    public final float LJII(String from) {
        Object animatedValue;
        C1751420vZJ c1751420vZJ;
        Intrinsics.checkNotNullParameter(from, "from");
        float fFloatValue = 0.0f;
        if (LIZLLL()) {
            MediaPlayer mediaPlayer = this.b;
            if (mediaPlayer != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(mediaPlayer);
            }
            this.o = false;
            ValueAnimator valueAnimator = this.d;
            if (valueAnimator != null) {
                valueAnimator.pause();
            }
            ValueAnimator valueAnimator2 = this.d;
            C1751290vZ6 c1751290vZ6 = null;
            if (valueAnimator2 != null) {
                animatedValue = valueAnimator2.getAnimatedValue();
            } else {
                animatedValue = null;
            }
            Float f = (Float) animatedValue;
            if (f != null) {
                fFloatValue = f.floatValue();
            }
            C1751290vZ6 c1751290vZ62 = this.c;
            if (c1751290vZ62 != null && (c1751420vZJ = c1751290vZ62.LJ) != null) {
                c1751420vZJ.LIZLLL = fFloatValue;
            }
            InterfaceC1751530vZU interfaceC1751530vZU = this.a;
            if (c1751290vZ62 != null) {
                c1751290vZ62.LIZ(AudioPlayStatus.PLAY_PAUSE);
                c1751290vZ6 = c1751290vZ62;
            }
            interfaceC1751530vZU.LIZ(c1751290vZ6);
        }
        return fFloatValue;
    }

    public final void LJIIIZ(String str) {
        if (this.n) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hasRegisterSensorListener：");
            sb.append(this.n);
            sb.append(' ');
            IMLog.i(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(" registerSensor ");
        IMLog.i(StringBuilderCache.release(sb2));
        this.n = true;
        ImThreadManager.LIZ().execute(new Runnable() { // from class: X.0oy3
            public CallbackRunnable _d_p;

            public static void LIZ(SensorManager sensorManager, C1833610xhs c1833610xhs, Sensor sensor) {
                if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
                    sensorManager.registerListener(c1833610xhs, sensor, 3);
                    return;
                }
                Object[] objArr = {c1833610xhs, sensor, 3};
                if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
                    sensorManager.registerListener(c1833610xhs, sensor, 3);
                    return;
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
                extraInfo.setHashTokenValue(-978301508);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                } else {
                    sensorManager.registerListener(c1833610xhs, sensor, 3);
                }
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.n) {
                    IMLog.i("return@execute");
                    return;
                }
                try {
                    IMLog.i("registerListener");
                    C1833610xhs c1833610xhs = this.a;
                    SensorManager sensorManager = c1833610xhs.h;
                    if (sensorManager != null) {
                        LIZ(sensorManager, c1833610xhs, c1833610xhs.i);
                    }
                    if (!this.a.n && C01G3.LIZ(5)) {
                        this.a.LJIIZILJ("antiLeak");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.inp.au.AudioPlayerManager$registerSensor$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    IMLog.LIZJ("registerListener error");
                    CrashlyticsWrapper.logException(e);
                }
            }
        });
    }

    public final void LJIIJ(boolean z) {
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            MediaPlayer mediaPlayer2 = this.b;
            if (mediaPlayer2 != null) {
                mediaPlayer2.release();
            }
            this.b = null;
            this.f = null;
        }
        if (z) {
            LJIIZILJ("releasePlayer");
            PowerManager.WakeLock wakeLock = this.j;
            if (wakeLock != null && wakeLock.isHeld()) {
                PowerManager.WakeLock wakeLock2 = this.j;
                if (wakeLock2 != null) {
                    wakeLock2.release();
                }
                this.j = null;
            }
            PowerManager.WakeLock wakeLock3 = this.k;
            if (wakeLock3 != null && wakeLock3.isHeld()) {
                PowerManager.WakeLock wakeLock4 = this.k;
                if (wakeLock4 != null) {
                    wakeLock4.setReferenceCounted(false);
                }
                PowerManager.WakeLock wakeLock5 = this.k;
                if (wakeLock5 != null) {
                    wakeLock5.release();
                }
                this.k = null;
            }
        }
    }

    public final void LJIILJJIL(int i) {
        C1751420vZJ c1751420vZJ;
        Long l;
        C1751290vZ6 c1751290vZ6 = this.c;
        if (c1751290vZ6 != null && (c1751420vZJ = c1751290vZ6.LJ) != null && (l = c1751420vZJ.LIZIZ) != null) {
            long jLongValue = l.longValue();
            if (this.d == null) {
                this.d = ValueAnimator.ofFloat(0.0f, 1.0f);
            }
            ValueAnimator valueAnimator = this.d;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.setInterpolator(new LinearInterpolator());
            }
            ValueAnimator valueAnimator3 = this.d;
            if (valueAnimator3 != null) {
                valueAnimator3.removeAllUpdateListeners();
            }
            ValueAnimator valueAnimator4 = this.d;
            if (valueAnimator4 != null) {
                valueAnimator4.addUpdateListener(new AUListenerS218S0100000_34(this, 14));
            }
            ValueAnimator valueAnimator5 = this.d;
            if (valueAnimator5 != null) {
                valueAnimator5.setDuration(jLongValue);
            }
            ValueAnimator valueAnimator6 = this.d;
            if (valueAnimator6 != null) {
                valueAnimator6.setCurrentPlayTime(i);
            }
            ValueAnimator valueAnimator7 = this.d;
            if (valueAnimator7 != null) {
                valueAnimator7.start();
            }
        }
    }

    public final void LJIILIIL(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        C1751420vZJ c1751420vZJ;
        File file;
        C1751420vZJ c1751420vZJ2;
        File file2;
        Integer numValueOf;
        String absolutePath;
        C1751420vZJ c1751420vZJ3;
        File file3;
        C1751420vZJ c1751420vZJ4;
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        C1751290vZ6 c1751290vZ6 = this.c;
        if (c1751290vZ6 != null) {
            c1751290vZ6.LIZLLL = str;
        }
        C1751290vZ6 c1751290vZ62 = null;
        if (c1751290vZ6 != null && (c1751420vZJ = c1751290vZ6.LJ) != null && c1751420vZJ.LIZ != null && c1751420vZJ != null && (file = c1751420vZJ.LIZ) != null && file.exists() && (c1751420vZJ2 = c1751290vZ6.LJ) != null && (file2 = c1751420vZJ2.LIZ) != null && file2.isFile()) {
            StringBuilder sb = new StringBuilder("startPlay from = ");
            sb.append(str);
            sb.append(" mRetryCount = ");
            C1751290vZ6 c1751290vZ63 = this.c;
            if (c1751290vZ63 != null && (c1751420vZJ4 = c1751290vZ63.LJ) != null) {
                numValueOf = Integer.valueOf(c1751420vZJ4.LIZJ);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            IMLog.i(sb.toString());
            try {
                if (LIZJ()) {
                    MediaPlayer mediaPlayer = this.b;
                    if (mediaPlayer != null) {
                        C1751290vZ6 c1751290vZ64 = this.c;
                        if (c1751290vZ64 != null && (c1751420vZJ3 = c1751290vZ64.LJ) != null && (file3 = c1751420vZJ3.LIZ) != null) {
                            absolutePath = file3.getAbsolutePath();
                        } else {
                            absolutePath = null;
                        }
                        mediaPlayer.setDataSource(absolutePath);
                    }
                    MediaPlayer mediaPlayer2 = this.b;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.prepareAsync();
                    }
                    this.o = true;
                    InterfaceC1751530vZU interfaceC1751530vZU = this.a;
                    C1751290vZ6 c1751290vZ65 = this.c;
                    if (c1751290vZ65 != null) {
                        c1751290vZ65.LIZ(AudioPlayStatus.PLAY_PREPARE_START);
                    } else {
                        c1751290vZ65 = null;
                    }
                    interfaceC1751530vZU.LIZ(c1751290vZ65);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.inp.au.aud8", "stpl", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.LIZJ("startPlay error = " + StackTraceUtils.getStackTraceString(e));
                LJIIJ(false);
                InterfaceC1751530vZU interfaceC1751530vZU2 = this.a;
                C1751290vZ6 c1751290vZ66 = this.c;
                if (c1751290vZ66 != null) {
                    c1751290vZ66.LIZ(AudioPlayStatus.PLAY_ON_ERROR);
                    c1751290vZ62 = c1751290vZ66;
                }
                interfaceC1751530vZU2.LIZ(c1751290vZ62);
                return;
            }
        }
        IMLog.LIZJ("error file from = " + str);
        InterfaceC1751530vZU interfaceC1751530vZU3 = this.a;
        C1751290vZ6 c1751290vZ67 = this.c;
        if (c1751290vZ67 != null) {
            c1751290vZ67.LIZ(AudioPlayStatus.PLAY_ON_ERROR);
            c1751290vZ62 = c1751290vZ67;
        }
        interfaceC1751530vZU3.LIZ(c1751290vZ62);
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
        long jLongValue;
        float f;
        C1751420vZJ c1751420vZJ;
        C1751420vZJ c1751420vZJ2;
        Long l;
        InterfaceC1751530vZU interfaceC1751530vZU = this.a;
        C1751290vZ6 c1751290vZ6 = this.c;
        C1751290vZ6 c1751290vZ62 = null;
        if (c1751290vZ6 != null) {
            c1751290vZ6.LIZ(AudioPlayStatus.PLAY_PREPARE_SUCCESS);
        } else {
            c1751290vZ6 = null;
        }
        interfaceC1751530vZU.LIZ(c1751290vZ6);
        LJIILLIIL();
        IMLog.i("play setOnPreparedListener onPrepared");
        try {
            if (ImAudioFixSensorSetting.LIZ()) {
                LJIIIZ("onPrepared");
            }
            C1751290vZ6 c1751290vZ63 = this.c;
            if (c1751290vZ63 != null && (c1751420vZJ2 = c1751290vZ63.LJ) != null && (l = c1751420vZJ2.LIZIZ) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            float f2 = jLongValue;
            C1751290vZ6 c1751290vZ64 = this.c;
            if (c1751290vZ64 != null && (c1751420vZJ = c1751290vZ64.LJ) != null) {
                f = c1751420vZJ.LIZLLL;
            } else {
                f = 0.0f;
            }
            int i = (int) (f2 * f);
            if (i > 0) {
                if (mediaPlayer != null) {
                    mediaPlayer.seekTo(i);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer);
                }
            } else if (mediaPlayer != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer);
            }
            LJIILJJIL(i);
            InterfaceC1751530vZU interfaceC1751530vZU2 = this.a;
            C1751290vZ6 c1751290vZ65 = this.c;
            if (c1751290vZ65 != null) {
                c1751290vZ65.LIZ(AudioPlayStatus.PLAY_START);
            } else {
                c1751290vZ65 = null;
            }
            interfaceC1751530vZU2.LIZ(c1751290vZ65);
            LJI(true);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.inp.au.aud8", "opre8", "java/lang/IllegalStateException", ProfileManager.VERSION);
            IMLog.LIZJ("player start error");
            CrashlyticsWrapper.logException(e);
            InterfaceC1751530vZU interfaceC1751530vZU3 = this.a;
            C1751290vZ6 c1751290vZ66 = this.c;
            if (c1751290vZ66 != null) {
                c1751290vZ66.LIZ(AudioPlayStatus.PLAY_ON_ERROR);
                c1751290vZ62 = c1751290vZ66;
            }
            interfaceC1751530vZU3.LIZ(c1751290vZ62);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent event) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(event, "event");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getLive().isLiveTalkRoomFloatWindowShowing() && !platformAbility.getXrtcAwemeService().LIZ() && !platformAbility.getXrtcAwemeService().LJIIJJI()) {
            if (!LIZLLL()) {
                IMLog.i("!isPlay, return");
                if (ImNearByEarPlayAudioOpt.LIZ()) {
                    if (0.0f == event.values[0]) {
                        if (this.e != null && LJ()) {
                            IMLog.i("checkNormalModel, wiredHeadsetOn, ignore near ear");
                        } else {
                            IMLog.i("checkNormalModel, isNormalModel = false");
                            this.p = false;
                        }
                    } else {
                        IMLog.i("checkNormalModel, isNormalModel = true");
                        this.p = true;
                    }
                    SensorEventListener sensorEventListener = this.f3800m;
                    if (sensorEventListener != null) {
                        sensorEventListener.onSensorChanged(event);
                        return;
                    }
                    return;
                }
                return;
            }
            if (0.0f == event.values[0]) {
                if (this.e != null && LJ()) {
                    IMLog.i("wiredHeadsetOn, ignore near ear");
                    return;
                } else {
                    IMLog.i("isCloseFace: true");
                    LIZ(true);
                    return;
                }
            }
            IMLog.i("isCloseFace: false");
            LIZ(false);
            return;
        }
        IMLog.i("blockAudioPlay, ignore sensorChanged");
    }

    public C1833610xhs(InterfaceC1751530vZU listener, boolean z) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        this.l = 60000L;
        this.p = true;
        if (!z) {
            LIZIZ();
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
        SensorEventListener sensorEventListener;
        Intrinsics.checkNotNullParameter(sensor, "sensor");
        if (!LIZLLL() && ImNearByEarPlayAudioOpt.LIZ() && (sensorEventListener = this.f3800m) != null) {
            sensorEventListener.onAccuracyChanged(sensor, i);
        }
    }

    public final void LJIILL(String from, boolean z) {
        C1751420vZJ c1751420vZJ;
        Object animatedValue;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(from, "from");
        if (z) {
            if (!this.p) {
                IMLog.i("stop isStop = true mSpeakerOn = false");
                return;
            } else if (this.p) {
                LJIIZILJ("isOnStop");
            }
        }
        if (!LIZLLL()) {
            LJIIJJI("stop " + from);
            return;
        }
        IMLog.i("stop from " + from + " isOnStop = " + z);
        C1751290vZ6 c1751290vZ6 = null;
        try {
            if (ImAudioFixSensorSetting.LIZ() && !ImNearByEarPlayAudioOpt.LIZ()) {
                LJIIZILJ("stopPlay from = " + from);
            }
            C1751290vZ6 c1751290vZ62 = this.c;
            if (c1751290vZ62 != null && (c1751420vZJ = c1751290vZ62.LJ) != null) {
                ValueAnimator valueAnimator = this.d;
                if (valueAnimator != null) {
                    valueAnimator.pause();
                }
                ValueAnimator valueAnimator2 = this.d;
                if (valueAnimator2 != null) {
                    animatedValue = valueAnimator2.getAnimatedValue();
                } else {
                    animatedValue = null;
                }
                Float f = (Float) animatedValue;
                if (f != null) {
                    fFloatValue = f.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                c1751420vZJ.LIZLLL = fFloatValue;
            }
            ValueAnimator valueAnimator3 = this.d;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
            }
            MediaPlayer mediaPlayer = this.b;
            if (mediaPlayer != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(mediaPlayer);
            }
            LJIIJJI("stopPlay from = " + from);
            InterfaceC1751530vZU interfaceC1751530vZU = this.a;
            C1751290vZ6 c1751290vZ63 = this.c;
            if (c1751290vZ63 != null) {
                c1751290vZ63.LIZ(AudioPlayStatus.PLAY_STOP);
            } else {
                c1751290vZ63 = null;
            }
            interfaceC1751530vZU.LIZ(c1751290vZ63);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.inp.au.aud8", "sto", "java/lang/IllegalStateException", ProfileManager.VERSION);
            IMLog.LIZJ("stopPlay error");
            CrashlyticsWrapper.logException(e);
            InterfaceC1751530vZU interfaceC1751530vZU2 = this.a;
            C1751290vZ6 c1751290vZ64 = this.c;
            if (c1751290vZ64 != null) {
                c1751290vZ64.LIZ(AudioPlayStatus.PLAY_ON_ERROR);
                c1751290vZ6 = c1751290vZ64;
            }
            interfaceC1751530vZU2.LIZ(c1751290vZ6);
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        Integer numValueOf;
        Integer num;
        Integer numValueOf2;
        C1751420vZJ c1751420vZJ;
        C1751420vZJ c1751420vZJ2;
        Intrinsics.checkNotNullParameter(mediaPlayer, "mediaPlayer");
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        C1751290vZ6 c1751290vZ6 = this.c;
        if (c1751290vZ6 != null && (c1751420vZJ2 = c1751290vZ6.LJ) != null) {
            c1751420vZJ2.LIZJ++;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError what = ");
        sb.append(i);
        sb.append(", extra = ");
        sb.append(i2);
        sb.append(", retryCount = ");
        C1751290vZ6 c1751290vZ62 = this.c;
        C1751290vZ6 c1751290vZ63 = null;
        if (c1751290vZ62 != null && (c1751420vZJ = c1751290vZ62.LJ) != null) {
            numValueOf = Integer.valueOf(c1751420vZJ.LIZJ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        C1751290vZ6 c1751290vZ64 = this.c;
        if (c1751290vZ64 != null) {
            if (c1751290vZ64.LJ != null) {
                num = 5;
            } else {
                num = null;
            }
            C1751420vZJ c1751420vZJ3 = c1751290vZ64.LJ;
            if (c1751420vZJ3 != null) {
                numValueOf2 = Integer.valueOf(c1751420vZJ3.LIZJ);
            } else {
                numValueOf2 = null;
            }
            if (num != null && numValueOf2 != null && num.intValue() >= numValueOf2.intValue()) {
                LJIILIIL("onError");
                return true;
            }
        }
        InterfaceC1751530vZU interfaceC1751530vZU = this.a;
        C1751290vZ6 c1751290vZ65 = this.c;
        if (c1751290vZ65 != null) {
            c1751290vZ65.LIZ(AudioPlayStatus.PLAY_ON_ERROR);
            c1751290vZ63 = c1751290vZ65;
        }
        interfaceC1751530vZU.LIZ(c1751290vZ63);
        return true;
    }
}
