package X;

import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.audio.IMediaPlayer;
import com.ss.bytertc.engine.data.AudioChannel;
import com.ss.bytertc.engine.data.AudioMixingType;
import com.ss.bytertc.engine.data.AudioSampleRate;
import com.ss.bytertc.engine.utils.AudioFrame;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I5H, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I5H implements IXrtcHostFeedShareComponent.XrVoiceTraitListener, InterfaceC1824200xSh {
    public final String LIZ;
    public final WeakReference<C0P0B> LIZIZ;
    public C2301071EvO LIZJ;
    public ByteBuffer LIZLLL;
    public AudioSampleRate LJ;
    public AudioChannel LJFF;
    public volatile boolean LJI;
    public volatile boolean LJII;
    public IMediaPlayer LJIIIIZZ;

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.XrVoiceTraitListener
    public final void audioFlush() {
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.XrVoiceTraitListener
    public final int getLatency() {
        return 0;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.XrVoiceTraitListener
    public final void audioPause() {
        XrRtcLogger.LIZ.LJI(this.LIZ, "audioPause");
        WeakReference<C0P0B> weakReference = this.LIZIZ;
        if (weakReference != null) {
            weakReference.get();
        }
        IMediaPlayer iMediaPlayer = this.LJIIIIZZ;
        if (iMediaPlayer != null) {
            iMediaPlayer.pause();
        }
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.XrVoiceTraitListener
    public final void audioResume() {
        XrRtcLogger.LIZ.LJI(this.LIZ, "audioResume");
        WeakReference<C0P0B> weakReference = this.LIZIZ;
        if (weakReference != null) {
            weakReference.get();
        }
        IMediaPlayer iMediaPlayer = this.LJIIIIZZ;
        if (iMediaPlayer != null) {
            iMediaPlayer.resume();
        }
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.XrVoiceTraitListener
    public final void audioClose() {
        XrRtcLogger.LIZ.LJI(this.LIZ, "audioClose");
        this.LJII = false;
        this.LJI = false;
        this.LIZJ = null;
        this.LIZLLL = null;
        WeakReference<C0P0B> weakReference = this.LIZIZ;
        if (weakReference != null) {
            weakReference.get();
        }
        IMediaPlayer iMediaPlayer = this.LJIIIIZZ;
        if (iMediaPlayer != null) {
            iMediaPlayer.stop();
        }
        this.LJIIIIZZ = null;
        XRLiveCoreController.a.getClass();
        IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
        if (iXRLiveCore != null) {
            iXRLiveCore.unregisterBackgroundMusicVolumeListener(this);
        }
    }

    public C1I5H(C0P0B engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.LIZ = "XrVoiceTrait";
        this.LJ = AudioSampleRate.AUDIO_SAMPLE_RATE_44100;
        this.LJFF = AudioChannel.AUDIO_CHANNEL_STEREO;
        this.LIZIZ = new WeakReference<>(engine);
    }

    @Override // X.InterfaceC1824200xSh
    public final void LIZ(float f) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("backgroundMusicVolumeChange volume: ");
        sb.append(f);
        xrRtcLogger.LJI(str, StringBuilderCache.release(sb));
        WeakReference<C0P0B> weakReference = this.LIZIZ;
        if (weakReference != null) {
            weakReference.get();
        }
        IMediaPlayer iMediaPlayer = this.LJIIIIZZ;
        if (iMediaPlayer != null) {
            iMediaPlayer.setVolume((int) (f * 100), AudioMixingType.AUDIO_MIXING_TYPE_PLAYOUT);
        }
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.XrVoiceTraitListener
    public final int audioOpen(C2301071EvO info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (this.LJIIIIZZ == null) {
            audioStart(info);
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("audioOpen, info: ");
        sb.append(info);
        xrRtcLogger.LJI(str, StringBuilderCache.release(sb));
        this.LIZJ = info;
        AudioSampleRate audioSampleRateFromId = AudioSampleRate.fromId(info.LIZ);
        if (audioSampleRateFromId != null) {
            this.LJ = audioSampleRateFromId;
        }
        AudioChannel audioChannelFromId = AudioChannel.fromId(info.LIZLLL);
        if (audioChannelFromId != null) {
            this.LJFF = audioChannelFromId;
        }
        XRLiveCoreController.a.getClass();
        IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
        if (iXRLiveCore != null) {
            iXRLiveCore.registerBackgroundMusicVolumeListener(this);
        }
        this.LJII = true;
        this.LJI = true;
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.XrVoiceTraitListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer audioStart(X.C2301071EvO r8) {
        /*
            r7 = this;
            java.lang.String r0 = "info"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.ref.WeakReference<X.0P0B> r0 = r7.LIZIZ
            r6 = 0
            if (r0 == 0) goto L71
            java.lang.Object r5 = r0.get()
            X.0xY0 r5 = (X.C1827490xY0) r5
        L10:
            com.ss.bytertc.engine.data.MediaPlayerCustomSource r4 = new com.ss.bytertc.engine.data.MediaPlayerCustomSource
            r4.<init>()
            com.ss.bytertc.engine.data.MediaPlayerConfig r3 = new com.ss.bytertc.engine.data.MediaPlayerConfig
            r3.<init>()
            com.ss.bytertc.engine.data.AudioMixingType r0 = com.ss.bytertc.engine.data.AudioMixingType.AUDIO_MIXING_TYPE_PLAYOUT
            r3.type = r0
            com.bytedance.android.xr.log.XrRtcLogger r2 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            java.lang.String r1 = r7.LIZ
            java.lang.String r0 = "openWithCustomSource"
            r2.LJI(r1, r0)
            r2 = 0
            if (r5 == 0) goto L34
            com.ss.bytertc.engine.RTCEngine r0 = r5.LIZ
            if (r0 == 0) goto L34
            com.ss.bytertc.engine.RTCEngine r0 = r5.LIZ
            com.ss.bytertc.engine.audio.IMediaPlayer r6 = r0.getMediaPlayer(r2)
        L34:
            r7.LJIIIIZZ = r6
            if (r6 == 0) goto L3b
            r6.openWithCustomSource(r4, r3)
        L3b:
            com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.a
            r0.getClass()
            com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.g
            if (r0 == 0) goto L64
            int r0 = r0.LJIILIIL
            if (r0 < 0) goto L64
            com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.g
            if (r0 == 0) goto L6f
            int r0 = r0.LJIILIIL
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L52:
            if (r0 == 0) goto L6f
            int r0 = r0.intValue()
        L58:
            float r1 = (float) r0
            r0 = 1128792064(0x43480000, float:200.0)
            float r1 = r1 / r0
            r7.LIZ(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            return r0
        L64:
            com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.g
            if (r0 == 0) goto L6f
            int r0 = r0.LJIIL
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L52
        L6f:
            r0 = 0
            goto L58
        L71:
            r5 = r6
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1I5H.audioStart(X.1EvO):java.lang.Integer");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
    @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.XrVoiceTraitListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int audioWrite(X.C1I5J r9) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1I5H.audioWrite(X.1I5J):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0013 A[PHI: r1
      0x0013: PHI (r1v1 float) = (r1v0 float), (r1v2 float) binds: [B:3:0x000b, B:5:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.nio.ByteBuffer r2, java.nio.ByteBuffer r3) {
        /*
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            float r2 = r2.getFloat()
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 < 0) goto L13
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto L14
        L13:
            r2 = r1
        L14:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            r0 = 32767(0x7fff, float:4.5916E-41)
            float r0 = (float) r0
            float r2 = r2 * r0
            int r0 = (int) r2
            short r0 = (short) r0
            r3.putShort(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1I5H.LIZIZ(java.nio.ByteBuffer, java.nio.ByteBuffer):void");
    }

    public final void LIZJ(int i, byte[] bArr) throws InterruptedException {
        Integer numValueOf;
        WeakReference<C0P0B> weakReference = this.LIZIZ;
        C0P0B c0p0b = null;
        if (weakReference != null) {
            c0p0b = weakReference.get();
        }
        if (this.LJII && c0p0b != null) {
            int i2 = 0;
            if (this.LJI) {
                WeakReference<C0P0B> weakReference2 = this.LIZIZ;
                if (weakReference2 != null && weakReference2.get() != null) {
                    int i3 = 0;
                    do {
                        AudioFrame audioFrame = new AudioFrame(new byte[23040], 5760, this.LJ, this.LJFF);
                        IMediaPlayer iMediaPlayer = this.LJIIIIZZ;
                        if (iMediaPlayer != null) {
                            iMediaPlayer.pushExternalAudioFrame(audioFrame);
                        }
                        i3++;
                    } while (i3 < 2);
                }
                this.LJI = false;
            }
            XrFeedShareSceneManager.a.getClass();
            XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
            if (xrFeedShareLocalInfo != null && xrFeedShareLocalInfo.LJIIL == 0) {
                int length = bArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    bArr[i4] = 0;
                }
            }
            do {
                IMediaPlayer iMediaPlayer2 = this.LJIIIIZZ;
                if (iMediaPlayer2 != null && (numValueOf = Integer.valueOf(iMediaPlayer2.pushExternalAudioFrame(new AudioFrame(bArr, i, this.LJ, this.LJFF)))) != null && numValueOf.intValue() == 0) {
                    return;
                }
                Thread.sleep(10L);
                i2++;
            } while (i2 < 10);
        }
    }
}
