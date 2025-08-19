package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.effect.EffectWrapper;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.IInputAudioStream;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TimeUtils;
import com.ss.bytertc.engine.live.IClientMixedStreamObserver;
import com.ss.bytertc.engine.live.MixedStreamTaskErrorCode;
import com.ss.bytertc.engine.live.MixedStreamTaskEvent;
import com.ss.bytertc.engine.live.MixedStreamTaskInfo;
import com.ss.bytertc.engine.live.MixedStreamType;
import com.ss.bytertc.engine.video.IVideoFrame;
import java.nio.ByteBuffer;
import org.json.JSONObject;

/* renamed from: X.0Oxe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C640550Oxe implements IClientMixedStreamObserver {
    public final /* synthetic */ C640560Oxf LIZ;

    @Override // com.ss.bytertc.engine.live.IClientMixedStreamObserver
    public final void onMixedFirstAudioFrame(String str) {
    }

    @Override // com.ss.bytertc.engine.live.IClientMixedStreamObserver
    public final void onMixedFirstVideoFrame(String str) {
    }

    public C640550Oxe(C640560Oxf c640560Oxf) {
        this.LIZ = c640560Oxf;
    }

    @Override // com.ss.bytertc.engine.live.IClientMixedStreamObserver
    public final void onMixedVideoFrame(String str, final IVideoFrame iVideoFrame) {
        C640560Oxf c640560Oxf = this.LIZ;
        long j = c640560Oxf.LJJ;
        if (j <= c640560Oxf.LJJI && c640560Oxf.LIZ) {
            c640560Oxf.LJJ = j + 1;
            final long jNanoTime = TimeUtils.nanoTime();
            TransmitHandler transmitHandler = C640560Oxf.LJJIJIIJIL;
            if (transmitHandler != null && transmitHandler.getLooper() != null) {
                iVideoFrame.addRef();
                C640560Oxf.LJJIJIIJIL.post(new Runnable() { // from class: X.0Ox4
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:16:0x006d  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instructions count: 599
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC640190Ox4.run():void");
                    }
                });
            }
        }
    }

    @Override // com.ss.bytertc.engine.live.IClientMixedStreamObserver
    public final void onMixedDataFrame(String str, final byte[] bArr, long j) {
        if (this.LIZ.LJI.LJJJIL != Config.ChorusCharacter.NO_USE && bArr.length > 0) {
            TimeUtils.currentTimeMs();
            TransmitHandler transmitHandler = C640560Oxf.LJJIJIIJIL;
            if (transmitHandler != null && transmitHandler.getLooper() != null) {
                C640560Oxf.LJJIJIIJIL.post(new Runnable() { // from class: X.0Oxd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TimeUtils.nanoTime();
                        if (this.b.LIZ.LJFF.LIZ() == null) {
                            return;
                        }
                        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
                        byteBufferAllocateDirect.put(bArr);
                        byteBufferAllocateDirect.rewind();
                        String stringFromByteBuffer = EffectWrapper.AlgorithmResult.parseStringFromByteBuffer(0, byteBufferAllocateDirect);
                        if (stringFromByteBuffer != null) {
                            try {
                                if (new JSONObject(stringFromByteBuffer).has("ktv_sei")) {
                                    ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(stringFromByteBuffer.getBytes().length);
                                    byteBufferAllocateDirect2.put(stringFromByteBuffer.getBytes());
                                    byteBufferAllocateDirect2.rewind();
                                    C640560Oxf c640560Oxf = this.b.LIZ;
                                    c640560Oxf.LJIJJLI.LJI(9999, c640560Oxf.LJ.LJIIIIZZ.LJFF, byteBufferAllocateDirect2);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.liv6.mix5.RtcClientStreamMixer$1$4", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    }
                });
            }
        }
    }

    @Override // com.ss.bytertc.engine.live.IClientMixedStreamObserver
    public final void onMixedAudioFrame(String str, final byte[] bArr, final int i, final long j) {
        TransmitHandler transmitHandler;
        C640560Oxf c640560Oxf = this.LIZ;
        if (c640560Oxf.LJJIFFI) {
            C641020OyP c641020OyP = c640560Oxf.LJI;
            if (c641020OyP.LJJJIL != Config.ChorusCharacter.NO_USE && !c641020OyP.LJJJJ) {
                TransmitHandler transmitHandler2 = C640560Oxf.LJJIJIIJIL;
                if (transmitHandler2 != null && transmitHandler2.getLooper() != null) {
                    C640560Oxf.LJJIJIIJIL.post(new Runnable() { // from class: X.0OxC
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C640560Oxf c640560Oxf2 = this.c.LIZ;
                            if (!c640560Oxf2.LJJIFFI) {
                                return;
                            }
                            long j2 = c640560Oxf2.LJJIII;
                            if (j2 == 0) {
                                c640560Oxf2.LJJIII = TimeUtils.nanoTime() / 1000000;
                                C640560Oxf c640560Oxf3 = this.c.LIZ;
                                c640560Oxf3.LJJIIJ = c640560Oxf3.LJJIII;
                                c640560Oxf3.LJJIIJZLJL = j;
                            } else {
                                c640560Oxf2.LJJIII = j2 + 10;
                            }
                            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
                            byteBufferAllocateDirect.put(bArr);
                            C640560Oxf c640560Oxf4 = this.c.LIZ;
                            AudioDeviceModule.AudioRenderSink audioRenderSink = c640560Oxf4.LJJII;
                            if (audioRenderSink != null) {
                                int i2 = c640560Oxf4.LJIIZILJ;
                                audioRenderSink.onData(byteBufferAllocateDirect, i2 / 100, i2, c640560Oxf4.LJIJ, (c640560Oxf4.LJJIIJ + j) - c640560Oxf4.LJJIIJZLJL);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            if (c640560Oxf.LJI.LJJJIL == Config.ChorusCharacter.NO_USE) {
                return;
            }
        }
        if (!c640560Oxf.LJFF.LJII && (transmitHandler = C640560Oxf.LJJIJIIJIL) != null && transmitHandler.getLooper() != null) {
            C640560Oxf.LJJIJIIJIL.post(new Runnable() { // from class: X.0Ox6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C640560Oxf c640560Oxf2 = this.c.LIZ;
                    if (!c640560Oxf2.LIZ) {
                        return;
                    }
                    if (!c640560Oxf2.LJIILLIIL) {
                        c640560Oxf2.LJIILLIIL = true;
                        if (c640560Oxf2.LJIIJJI == null) {
                            c640560Oxf2.LJIIJJI = c640560Oxf2.LJII.createInputAudioStream();
                        }
                        C640560Oxf c640560Oxf3 = this.c.LIZ;
                        if (c640560Oxf3.LJIIL == null) {
                            c640560Oxf3.LJIIL = c640560Oxf3.LJII.getOriginInputAudioStream();
                            C640560Oxf c640560Oxf4 = this.c.LIZ;
                            c640560Oxf4.LJIILJJIL = c640560Oxf4.LJIIL.name();
                        }
                        this.c.LIZ.LJIIL.release();
                        this.c.LIZ.LJIIJJI.start();
                        if (this.c.LIZ.LJIIJJI != null) {
                            AVLog.iow("RtcClientStreamMixer", "Set LiveCore Origin AudioTrack to RtcMix");
                            C640560Oxf c640560Oxf5 = this.c.LIZ;
                            c640560Oxf5.LJII.setOriginAudioTrack(c640560Oxf5.LJIIJJI.name());
                            return;
                        }
                        return;
                    }
                    IInputAudioStream iInputAudioStream = c640560Oxf2.LJIIJJI;
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                    C640560Oxf c640560Oxf6 = this.c.LIZ;
                    iInputAudioStream.pushAudioFrame(byteBufferWrap, c640560Oxf6.LJIIZILJ, c640560Oxf6.LJIJ, 16, i, TimeUtils.nanoTime() / 1000);
                }
            });
        }
    }

    @Override // com.ss.bytertc.engine.live.IClientMixedStreamObserver
    public void onClientMixedStreamEvent(MixedStreamTaskInfo mixedStreamTaskInfo, MixedStreamType mixedStreamType, MixedStreamTaskEvent mixedStreamTaskEvent, MixedStreamTaskErrorCode mixedStreamTaskErrorCode) {
        if (mixedStreamTaskEvent != null && mixedStreamType != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Received onStreamMixingEvent, eventType: ");
            sb.append(mixedStreamTaskEvent.toString());
            sb.append(" taskId: ");
            sb.append(this.LIZ.LJIL);
            sb.append(" error: ");
            sb.append(mixedStreamTaskErrorCode);
            sb.append(" mixType: ");
            sb.append(mixedStreamType.toString());
            AVLog.iod("RtcClientStreamMixer", StringBuilderCache.release(sb));
            AVLog.debugTrace(mixedStreamTaskEvent, this.LIZ.LJIL, mixedStreamTaskErrorCode, mixedStreamType);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mix event: ");
            sb2.append(mixedStreamTaskEvent.toString());
            sb2.append(", taskId: ");
            sb2.append(this.LIZ.LJIL);
            sb2.append(", error: ");
            sb2.append(mixedStreamTaskErrorCode.toString());
            sb2.append(", mixType: ");
            sb2.append(mixedStreamType.toString());
            String strRelease = StringBuilderCache.release(sb2);
            if (mixedStreamTaskEvent != MixedStreamTaskEvent.UPDATE_SUCCESS) {
                C640560Oxf c640560Oxf = this.LIZ;
                c640560Oxf.LJ.onStreamMixEvent(c640560Oxf.LJIL, mixedStreamTaskEvent, strRelease, mixedStreamTaskErrorCode, mixedStreamType.value());
            }
        }
    }

    @Override // com.ss.bytertc.engine.live.IClientMixedStreamObserver
    public final void onCacheSyncVideoFrames(String str, String[] strArr, IVideoFrame[] iVideoFrameArr, byte[][] bArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            iVideoFrameArr[i2].releaseRef();
        }
    }
}
