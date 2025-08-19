package X;

import Y.ACallableS128S0200000_35;
import android.os.ConditionVariable;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.audio.TEDubWriter;
import com.ss.android.vesdk.VEAudioCapture;
import com.ss.android.vesdk.VEAudioCaptureSettings;
import com.ss.android.vesdk.audio.VEAudioCaptureListener;
import com.ss.android.vesdk.audio.VEAudioSample;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.Callable;

/* renamed from: X.0vvH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1765040vvH implements VEAudioCaptureListener {
    public InterfaceC1765090vvM a;
    public VEAudioCapture b;
    public final ConditionVariable c = new ConditionVariable();
    public InterfaceC1765060vvJ d = null;
    public int e = 44100;
    public Cert f;
    public String g;
    public double h;
    public int i;
    public int j;

    public final synchronized int LIZ() {
        if (this.b != null) {
            return 0;
        }
        VEAudioCaptureSettings.Builder builder = new VEAudioCaptureSettings.Builder();
        builder.setSampleRate(44100);
        builder.setChannel(2);
        builder.setAudioCaptureLowLatency(false);
        VEAudioCaptureSettings vEAudioCaptureSettingsBuild = builder.build();
        VEAudioCapture vEAudioCapture = new VEAudioCapture();
        this.b = vEAudioCapture;
        vEAudioCapture.addCaptureListener(this);
        int iLIZIZ = LIZIZ("init()", new ACallableS128S0200000_35(vEAudioCaptureSettingsBuild, this, 11));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call init, sourceId:");
        sb.append(1);
        sb.append(" retValue:");
        sb.append(iLIZIZ);
        C1765120vvP.LJI("TEBufferedAudioCaptureRecorder", StringBuilderCache.release(sb));
        return iLIZIZ;
    }

    public C1765040vvH(TEDubWriter tEDubWriter) {
        this.a = tEDubWriter;
    }

    public final synchronized void LIZJ(Cert cert) {
        VEAudioCapture vEAudioCapture = this.b;
        if (vEAudioCapture != null) {
            vEAudioCapture.release(cert);
            this.b = null;
        }
        InterfaceC1765090vvM interfaceC1765090vvM = this.a;
        if (interfaceC1765090vvM != null) {
            TEDubWriter tEDubWriter = (TEDubWriter) interfaceC1765090vvM;
            long j = tEDubWriter.LIZ;
            if (j != 0) {
                tEDubWriter.nativeDestroy(j);
            }
            this.a = null;
        }
        C1765120vvP.LJI("TEBufferedAudioCaptureRecorder", "call unInit() finished!");
    }

    @Override // com.ss.android.vesdk.audio.VEAudioCaptureListener
    public final void onReceive(VEAudioSample vEAudioSample) {
        byte[] bArrArray;
        if (this.a != null) {
            if (vEAudioSample.getSampleBuffer() instanceof VEAudioSample.ByteBufferSampleBuffer) {
                bArrArray = ((VEAudioSample.ByteBufferSampleBuffer) vEAudioSample.getSampleBuffer()).getBuffer().array();
            } else {
                if (vEAudioSample.getSampleBuffer() instanceof C1763770vtE) {
                    bArrArray = ((C1763770vtE) vEAudioSample.getSampleBuffer()).LIZ;
                }
                C1765120vvP.LIZJ("TEBufferedAudioCaptureRecorder", "sample buffer is empty!");
            }
            if (bArrArray != null) {
                InterfaceC1765090vvM interfaceC1765090vvM = this.a;
                int byteSize = vEAudioSample.getByteSize();
                TEDubWriter tEDubWriter = (TEDubWriter) interfaceC1765090vvM;
                long j = tEDubWriter.LIZ;
                if (j != 0) {
                    tEDubWriter.nativeAddPCMData(j, bArrArray, byteSize);
                    tEDubWriter.LIZIZ = tEDubWriter.nativeGetCurrentTime(tEDubWriter.LIZ);
                }
                InterfaceC1765060vvJ interfaceC1765060vvJ = this.d;
                if (interfaceC1765060vvJ != null) {
                    vEAudioSample.getByteSize();
                    interfaceC1765060vvJ.LIZ(bArrArray);
                    return;
                }
                return;
            }
            C1765120vvP.LIZJ("TEBufferedAudioCaptureRecorder", "sample buffer is empty!");
        }
    }

    public final int LIZIZ(String str, Callable callable) {
        Integer numValueOf;
        int i;
        this.c.close();
        try {
            numValueOf = (Integer) callable.call();
            if (numValueOf.intValue() == 0) {
                if (this.c.block(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL)) {
                    i = 0;
                } else {
                    i = -1;
                }
                numValueOf = Integer.valueOf(i);
                if (numValueOf.intValue() == -1) {
                    C1765120vvP.LIZJ("TEBufferedAudioCaptureRecorder", str.concat(" timeout ! timeoutMs:2000"));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.au.TEBufferedAudioCaptureRecorder", "runSyncTask", "java/lang/Exception", ProfileManager.VERSION);
            numValueOf = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return numValueOf.intValue();
    }

    @Override // com.ss.android.vesdk.audio.VEAudioCaptureListener, X.InterfaceC1763680vt5
    public final void onError(int i, int i2, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorType:");
        sb.append(i);
        sb.append(" ret:");
        sb.append(i2);
        sb.append(" msg:");
        sb.append(str);
        C1765120vvP.LIZJ("TEBufferedAudioCaptureRecorder", StringBuilderCache.release(sb));
        InterfaceC1765060vvJ interfaceC1765060vvJ = this.d;
        if (interfaceC1765060vvJ != null) {
            interfaceC1765060vvJ.onError();
        }
        this.c.open();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    @Override // com.ss.android.vesdk.audio.VEAudioCaptureListener, X.InterfaceC1763680vt5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onInfo(int r20, int r21, double r22, java.lang.Object r24) {
        /*
            r19 = this;
            int r0 = com.ss.android.vesdk.VEInfo.TE_INFO_RECORD_AUDIO_CAPTURE_INIT
            java.lang.String r2 = "TEBufferedAudioCaptureRecorder"
            r4 = r20
            r6 = r24
            r3 = r19
            if (r4 != r0) goto L3e
            java.lang.String r0 = "oninfo TE_INFO_RECORD_AUDIO_CAPTURE_INIT"
            X.C1765120vvP.LJI(r2, r0)
            if (r6 == 0) goto L31
            r0 = r6
            com.ss.android.vesdk.VEAudioCaptureSettings r0 = (com.ss.android.vesdk.VEAudioCaptureSettings) r0
            int r0 = r0.getSampleRate()
            r3.e = r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "oninfo TE_INFO_RECORD_AUDIO_CAPTURE_INIT samplerate:"
            r1.append(r0)
            int r0 = r3.e
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1765120vvP.LJI(r2, r0)
        L31:
            X.0vvJ r0 = r3.d
            if (r0 == 0) goto L38
            r0.LIZIZ(r4, r6)
        L38:
            android.os.ConditionVariable r0 = r3.c
            r0.open()
            return
        L3e:
            int r0 = com.ss.android.vesdk.VEInfo.TE_INFO_RECORD_AUDIO_CAPTURE_START
            r7 = 0
            if (r4 != r0) goto L8e
            java.lang.String r0 = "oninfo TE_INFO_RECORD_AUDIO_CAPTURE_START"
            X.C1765120vvP.LJI(r2, r0)
            X.0vvM r9 = r3.a
            if (r9 == 0) goto L88
            java.lang.String r12 = r3.g
            int r13 = r3.e
            double r15 = r3.h
            int r5 = r3.i
            int r1 = r3.j
            com.ss.android.ttve.audio.TEDubWriter r9 = (com.ss.android.ttve.audio.TEDubWriter) r9
            long r10 = r9.LIZ
            int r0 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r0 != 0) goto L7c
            r5 = -112(0xffffffffffffff90, float:NaN)
        L61:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "init wav file failed, ret = "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1765120vvP.LIZJ(r2, r0)
        L74:
            X.0vvJ r0 = r3.d
            if (r0 == 0) goto L38
            r0.LIZIZ(r4, r6)
            goto L38
        L7c:
            r14 = 2
            r17 = r5
            r18 = r1
            int r5 = r9.nativeInitWavFile(r10, r12, r13, r14, r15, r17, r18)
            if (r5 == 0) goto L74
            goto L61
        L88:
            java.lang.String r0 = "oninfo TE_INFO_RECORD_AUDIO_CAPTURE_START, audioWritter is null !"
            X.C1765120vvP.LJI(r2, r0)
            goto L38
        L8e:
            int r0 = com.ss.android.vesdk.VEInfo.TE_INFO_RECORD_AUDIO_CAPTURE_STOP
            if (r4 != r0) goto Lae
            java.lang.String r0 = "oninfo TE_INFO_RECORD_AUDIO_CAPTURE_STOP"
            X.C1765120vvP.LJI(r2, r0)
            X.0vvM r5 = r3.a
            if (r5 == 0) goto L38
            com.ss.android.ttve.audio.TEDubWriter r5 = (com.ss.android.ttve.audio.TEDubWriter) r5
            long r1 = r5.LIZ
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 == 0) goto La6
            r5.nativeCloseWavFile(r1)
        La6:
            X.0vvJ r0 = r3.d
            if (r0 == 0) goto L38
            r0.LIZIZ(r4, r6)
            goto L38
        Lae:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "oninfo other type : "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1765120vvP.LJI(r2, r0)
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1765040vvH.onInfo(int, int, double, java.lang.Object):void");
    }
}
