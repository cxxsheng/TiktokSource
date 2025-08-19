package X;

import android.content.Context;
import android.media.MediaRecorder;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.mediarecorder.MediaRecorderEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.push.BuildConfig;
import java.io.File;
import java.io.IOException;

/* renamed from: X.1IIR, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IIR implements MediaRecorder.OnErrorListener {
    public File LIZ;
    public MediaRecorder LIZIZ;
    public volatile boolean LIZJ;
    public final C1IIV LIZLLL;
    public long LJ;
    public File LJFF;
    public PthreadHandlerThreadV2 LJI;
    public TransmitHandler LJII;

    public static void LIZ(MediaRecorder mediaRecorder) throws IllegalStateException, IOException {
        if (HeliosOptimize.shouldSkip(100500, mediaRecorder)) {
            mediaRecorder.prepare();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100500, mediaRecorder, objArr)) {
            mediaRecorder.prepare();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-912109946);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100500, "android/media/MediaRecorder", "prepare", mediaRecorder, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100500, "android/media/MediaRecorder", "prepare", mediaRecorder, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            mediaRecorder.prepare();
            heliosApiHook.postInvoke(100500, "android/media/MediaRecorder", "prepare", mediaRecorder, objArr, null, extraInfo, true);
        }
    }

    public final void LIZJ() {
        IMLog.i("CreatorAudioRecordManager", BuildConfig.BUILD_TYPE);
        try {
            MediaRecorder mediaRecorder = this.LIZIZ;
            if (mediaRecorder != null) {
                mediaRecorder.reset();
                MediaRecorderEntry.release(this.LIZIZ, TokenCert.with("bpea-creator_feedback_audio_release"));
                this.LIZIZ = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.cre3.cre4", "rel", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.LJI;
        if (pthreadHandlerThreadV2 != null) {
            pthreadHandlerThreadV2.quitSafely();
            this.LJI = null;
            this.LJII = null;
        }
    }

    public final void LIZIZ() throws IllegalStateException, IOException {
        IMLog.i("CreatorAudioRecordManager", "prepare");
        try {
            if (this.LIZIZ == null) {
                this.LIZIZ = new MediaRecorder();
            }
            this.LIZIZ.setAudioSource(1);
            this.LIZIZ.setOutputFormat(2);
            this.LIZIZ.setAudioSamplingRate(44100);
            this.LIZIZ.setAudioEncoder(3);
            this.LIZIZ.setAudioEncodingBitRate(128000);
            this.LIZIZ.setOnErrorListener(this);
            if (this.LIZ == null) {
                Context contextLIZJ = C1740710vI2.LIZJ();
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(contextLIZJ);
                this.LIZ = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null) {
                    this.LIZ = FileHelper.LJIIL(contextLIZJ);
                }
                if (this.LIZ == null) {
                    this.LIZ = FileHelper.getCacheDir(contextLIZJ);
                }
            }
            File file = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/im/audio");
            sb.append(System.currentTimeMillis());
            sb.append(".m4a");
            File file2 = new File(file, StringBuilderCache.release(sb));
            this.LJFF = file2;
            if (!file2.getParentFile().exists()) {
                this.LJFF.getParentFile().mkdirs();
            }
            this.LJFF.createNewFile();
            this.LIZIZ.setOutputFile(this.LJFF.getPath());
            LIZ(this.LIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.cre3.cre4", "pre2", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("prepare exception = ");
            sb2.append(StackTraceUtils.getStackTraceString(e));
            IMLog.e("CreatorAudioRecordManager", StringBuilderCache.release(sb2));
            LIZJ();
        }
    }

    public C1IIR(C20602015cl c20602015cl) {
        this.LIZLLL = c20602015cl;
    }

    @Override // android.media.MediaRecorder.OnErrorListener
    public final void onError(MediaRecorder mediaRecorder, int i, int i2) {
        this.LIZLLL.LIZ(false);
        IMLog.e("CreatorAudioRecordManager", "onError what = " + i + ", extra = " + i2);
        MediaRecorder mediaRecorder2 = this.LIZIZ;
        if (mediaRecorder2 != null) {
            try {
                mediaRecorder2.reset();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.cre3.cre4", "oer", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJ(e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        File file = this.LJFF;
        if (file != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        this.LIZJ = false;
        C1IIV c1iiv = this.LIZLLL;
        AudioRecordStatus audioRecordStatus = AudioRecordStatus.RRCORD_ERROR;
        C1IIU c1iiu = new C1IIU();
        c1iiu.LIZ.getClass();
        Integer numValueOf = Integer.valueOf(i);
        C1751630vZe c1751630vZe = c1iiu.LIZ;
        c1751630vZe.LIZLLL = numValueOf;
        c1iiv.LIZIZ(audioRecordStatus, c1751630vZe);
    }
}
