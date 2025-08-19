package X;

import android.media.AudioRecord;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.push.BuildConfig;

/* renamed from: X.0OsW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C637370OsW {
    public int LIZ;
    public byte[] LIZIZ;
    public AudioRecord LIZJ;
    public InterfaceC637390OsY LIZLLL;
    public final TransmitHandler LJ;
    public volatile int LJFF;
    public final RunnableC637380OsX LJI = new Runnable() { // from class: X.0OsX
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            int i;
            InterfaceC637390OsY interfaceC637390OsY;
            C637370OsW c637370OsW = this.a;
            byte[] bArr = c637370OsW.LIZIZ;
            if (bArr != null) {
                while (c637370OsW.LJFF == 2) {
                    AudioRecord audioRecord = c637370OsW.LIZJ;
                    if (audioRecord != null) {
                        i = audioRecord.read(bArr, 0, c637370OsW.LIZ);
                    } else {
                        i = -10086;
                    }
                    if (i == bArr.length && (interfaceC637390OsY = c637370OsW.LIZLLL) != null) {
                        interfaceC637390OsY.LIZ(bArr);
                    }
                }
            }
        }
    };

    public static void LIZ(AudioRecord audioRecord) {
        if (HeliosOptimize.shouldSkip(100403, audioRecord)) {
            audioRecord.release();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100403, audioRecord, objArr)) {
            audioRecord.release();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-1296237621);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            audioRecord.release();
            heliosApiHook.postInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, null, extraInfo, true);
        }
    }

    public static void LIZIZ(AudioRecord audioRecord) {
        if (HeliosOptimize.shouldSkip(100400, audioRecord)) {
            audioRecord.startRecording();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100400, audioRecord, objArr)) {
            audioRecord.startRecording();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-942313);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            audioRecord.startRecording();
            heliosApiHook.postInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, null, extraInfo, true);
        }
    }

    public static void LIZJ(AudioRecord audioRecord) {
        if (HeliosOptimize.shouldSkip(100401, audioRecord)) {
            audioRecord.stop();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100401, audioRecord, objArr)) {
            audioRecord.stop();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(516139703);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            audioRecord.stop();
            heliosApiHook.postInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, null, extraInfo, true);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0OsX] */
    public C637370OsW() {
        int minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
        this.LIZ = minBufferSize;
        if (minBufferSize > 0) {
            this.LIZIZ = new byte[minBufferSize];
            this.LIZJ = new AudioRecord(1, 16000, 16, 2, this.LIZ);
            this.LJFF = 1;
        } else {
            this.LJFF = 0;
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("Audio_Recorder");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "AudioRecorder_<init>_recordHandler");
        this.LJ = transmitHandler;
    }
}
