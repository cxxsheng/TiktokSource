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
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.push.BuildConfig;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IIQ, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IIQ implements MediaRecorder.OnErrorListener {
    public static final /* synthetic */ int LJIIJ = 0;
    public final C1IIV LIZ;
    public File LIZIZ;
    public MediaRecorder LIZJ;
    public volatile boolean LIZLLL;
    public long LJ;
    public File LJFF;
    public PthreadHandlerThreadV2 LJI;
    public TransmitHandler LJII;
    public final ArrayList<Integer> LJIIIIZZ;
    public int LJIIIZ;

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
        extraInfo.setHashTokenValue(-1339397959);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100500, "android/media/MediaRecorder", "prepare", mediaRecorder, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100500, "android/media/MediaRecorder", "prepare", mediaRecorder, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            mediaRecorder.prepare();
            heliosApiHook.postInvoke(100500, "android/media/MediaRecorder", "prepare", mediaRecorder, objArr, null, extraInfo, true);
        }
    }

    public final void LIZIZ() throws IllegalStateException, IOException {
        C0MRZ.LIZJ("RedPacketAudioRecordManager", "prepare");
        try {
            if (this.LIZJ == null) {
                this.LIZJ = new MediaRecorder();
            }
            MediaRecorder mediaRecorder = this.LIZJ;
            if (mediaRecorder != null) {
                mediaRecorder.setAudioSource(1);
                mediaRecorder.setOutputFormat(2);
                mediaRecorder.setAudioSamplingRate(44100);
                mediaRecorder.setAudioEncoder(3);
                mediaRecorder.setAudioEncodingBitRate(128000);
                mediaRecorder.setOnErrorListener(this);
            }
            if (this.LIZIZ == null) {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext);
                this.LIZIZ = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null) {
                    this.LIZIZ = FileHelper.LJIIL(applicationContext);
                }
                if (this.LIZIZ == null) {
                    this.LIZIZ = FileHelper.getCacheDir(applicationContext);
                }
            }
            File file = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/im/audio");
            sb.append(System.currentTimeMillis());
            sb.append(".m4a");
            File file2 = new File(file, StringBuilderCache.release(sb));
            this.LJFF = file2;
            File parentFile = file2.getParentFile();
            if (parentFile != null) {
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                parentFile.createNewFile();
            }
            MediaRecorder mediaRecorder2 = this.LIZJ;
            if (mediaRecorder2 != null) {
                File file3 = this.LJFF;
                Intrinsics.checkNotNull(file3);
                mediaRecorder2.setOutputFile(file3.getPath());
            }
            MediaRecorder mediaRecorder3 = this.LIZJ;
            if (mediaRecorder3 != null) {
                LIZ(mediaRecorder3);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.spr.w.red3", "pre2", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("prepare exception = ");
            sb2.append(StackTraceUtils.getStackTraceString(e));
            C0MRZ.LIZIZ("RedPacketAudioRecordManager", StringBuilderCache.release(sb2));
            C0MRZ.LIZJ("RedPacketAudioRecordManager", BuildConfig.BUILD_TYPE);
            try {
                MediaRecorder mediaRecorder4 = this.LIZJ;
                if (mediaRecorder4 != null) {
                    mediaRecorder4.reset();
                }
                MediaRecorder mediaRecorder5 = this.LIZJ;
                if (mediaRecorder5 != null) {
                    MediaRecorderEntry.Companion.release(mediaRecorder5, TokenCert.Companion.with("bpea-im_audio_record_release"));
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fun.red.spr.w.red3", "rel", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e2, false, false, 14);
            }
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.LJI;
            if (pthreadHandlerThreadV2 != null) {
                pthreadHandlerThreadV2.quitSafely();
            }
            this.LIZJ = null;
            this.LJI = null;
            this.LJII = null;
        }
    }

    public C1IIQ(C1751850va0 mListener) {
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.LIZ = mListener;
        this.LJIIIIZZ = new ArrayList<>();
        int i = 0;
        do {
            this.LJIIIIZZ.add(0);
            i++;
        } while (i < 40);
    }

    @Override // android.media.MediaRecorder.OnErrorListener
    public final void onError(MediaRecorder mediaRecorder, int i, int i2) {
        this.LIZ.LIZ(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError what = ");
        sb.append(i);
        sb.append(", extra = ");
        sb.append(i2);
        C0MRZ.LIZIZ("RedPacketAudioRecordManager", StringBuilderCache.release(sb));
        try {
            MediaRecorder mediaRecorder2 = this.LIZJ;
            if (mediaRecorder2 != null) {
                mediaRecorder2.reset();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.spr.w.red3", "oer", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        File file = this.LJFF;
        if (file != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        this.LIZLLL = false;
        C1IIV c1iiv = this.LIZ;
        AudioRecordStatus audioRecordStatus = AudioRecordStatus.RRCORD_ERROR;
        C1IIU c1iiu = new C1IIU();
        c1iiu.LIZ.getClass();
        Integer numValueOf = Integer.valueOf(i);
        C1751630vZe c1751630vZe = c1iiu.LIZ;
        c1751630vZe.LIZLLL = numValueOf;
        c1iiv.LIZIZ(audioRecordStatus, c1751630vZe);
    }
}
