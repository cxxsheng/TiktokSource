package X;

import android.content.Context;
import android.os.Handler;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.ThreadUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OgE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C629750OgE {
    public final Context LIZ;
    public final Handler LIZIZ;
    public boolean LIZJ;
    public volatile AudioDeviceModule LIZLLL;
    public AudioDeviceModule.AudioRenderSink LJ;

    public final AudioDeviceModule.AudioRenderSink LIZ() {
        AudioDeviceModule.AudioRenderSink audioRenderSinkCreateRenderSink = null;
        if (this.LIZJ) {
            return null;
        }
        if (this.LJ == null) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call getAudioRenderSink, t = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "AudioDeviceModuleHelper", StringBuilderCache.release(sb), 1);
            AudioDeviceModule audioDeviceModule = this.LIZLLL;
            if (audioDeviceModule != null) {
                audioRenderSinkCreateRenderSink = audioDeviceModule.createRenderSink();
            }
            this.LJ = audioRenderSinkCreateRenderSink;
        }
        return this.LJ;
    }

    public C629750OgE(Context mContext, TransmitHandler mWorkThreadHandler) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mWorkThreadHandler, "mWorkThreadHandler");
        this.LIZ = mContext;
        this.LIZIZ = mWorkThreadHandler;
    }

    public final void LIZIZ(final int i, final int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("t = ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AudioDeviceModuleHelper", StringBuilderCache.release(sb), 1);
        ThreadUtils.invokeAtFrontUninterruptibly(this.LIZIZ, new Runnable() { // from class: X.0Obu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C629750OgE c629750OgE = this.a;
                int i3 = i;
                int i4 = i2;
                if (c629750OgE.LIZLLL == null) {
                    AudioDeviceModule audioDeviceModule = new AudioDeviceModule(new AudioDeviceModule.Observer() { // from class: X.0OcT
                        @Override // com.ss.avframework.engine.AudioDeviceModule.Observer
                        public final void onADMInfo(int i5, int i6, long j) {
                        }
                    }, c629750OgE.LIZ, c629750OgE.LIZIZ, 1);
                    audioDeviceModule.enableEchoMode(false);
                    audioDeviceModule.getRenderMixer().setEnable(true);
                    TEBundle parameter = audioDeviceModule.getParameter();
                    if (parameter != null) {
                        parameter.setInt("audio_sample", i4);
                        parameter.setInt("audio_channels", i3);
                        parameter.setInt("adm_audio_cap_sample_voip_mode", i4);
                        parameter.setInt("adm_audio_cap_channel_voip_mode", i3);
                        parameter.setInt("adm_audio_player_sample", i4);
                        parameter.setInt("adm_audio_player_channel", i3);
                        parameter.setDouble("adm_aec_volume_coeff", 2.0d);
                        parameter.setBool("VoIPMode", true);
                        parameter.setBool("enable_auto_volume", true);
                        parameter.setInt("audio_bit_width", 16);
                        parameter.setInt("audio_aec_auto_switch", 0);
                        audioDeviceModule.setParameter(parameter);
                        parameter.release();
                    }
                    c629750OgE.LIZLLL = audioDeviceModule;
                }
            }
        });
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("origin, t = ");
        sb2.append(ThreadMethodProxy.currentThread().getName());
        sb2.append(", cost time = ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AudioDeviceModuleHelper", StringBuilderCache.release(sb2), 1);
    }
}
