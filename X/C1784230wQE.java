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
import com.ss.android.ugc.aweme.comment.audiocomment.recorder.AudioRecordStatus;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wQE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784230wQE implements MediaRecorder.OnErrorListener {
    public static final /* synthetic */ int LJIILIIL = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final InterfaceC1069670dpi LIZLLL;
    public File LJ;
    public MediaRecorder LJFF;
    public volatile boolean LJI;
    public long LJII;
    public File LJIIIIZZ;
    public PthreadHandlerThreadV2 LJIIIZ;
    public TransmitHandler LJIIJ;
    public final List<Integer> LJIIJJI;
    public int LJIIL;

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
        extraInfo.setHashTokenValue(369236167);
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
        String path;
        File file;
        File parentFile;
        try {
            MediaRecorder mediaRecorder = this.LJFF;
            if (mediaRecorder != null) {
                mediaRecorder.setAudioSource(1);
            }
            MediaRecorder mediaRecorder2 = this.LJFF;
            if (mediaRecorder2 != null) {
                mediaRecorder2.setOutputFormat(2);
            }
            MediaRecorder mediaRecorder3 = this.LJFF;
            if (mediaRecorder3 != null) {
                mediaRecorder3.setAudioSamplingRate(44100);
            }
            MediaRecorder mediaRecorder4 = this.LJFF;
            if (mediaRecorder4 != null) {
                mediaRecorder4.setAudioEncoder(3);
            }
            MediaRecorder mediaRecorder5 = this.LJFF;
            if (mediaRecorder5 != null) {
                mediaRecorder5.setAudioEncodingBitRate(128000);
            }
            MediaRecorder mediaRecorder6 = this.LJFF;
            if (mediaRecorder6 != null) {
                mediaRecorder6.setOnErrorListener(this);
            }
            if (this.LJ == null) {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext);
                this.LJ = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null) {
                    this.LJ = FileHelper.LJIIL(applicationContext);
                }
                if (this.LJ == null) {
                    this.LJ = FileHelper.getCacheDir(applicationContext);
                }
            }
            File file2 = this.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/comment/audio/");
            sb.append(System.currentTimeMillis());
            sb.append(".m4a");
            File file3 = new File(file2, StringBuilderCache.release(sb));
            this.LJIIIIZZ = file3;
            File parentFile2 = file3.getParentFile();
            if (parentFile2 != null && !parentFile2.exists() && (file = this.LJIIIIZZ) != null && (parentFile = file.getParentFile()) != null) {
                parentFile.mkdirs();
            }
            File file4 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(file4);
            file4.createNewFile();
            MediaRecorder mediaRecorder7 = this.LJFF;
            if (mediaRecorder7 != null) {
                File file5 = this.LJIIIIZZ;
                if (file5 != null) {
                    path = file5.getPath();
                } else {
                    path = null;
                }
                mediaRecorder7.setOutputFile(path);
            }
            MediaRecorder mediaRecorder8 = this.LJFF;
            if (mediaRecorder8 != null) {
                LIZ(mediaRecorder8);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.aud5.rec1.com43", "pre2", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MediaRecorder prepare fail - ");
            sb2.append(e);
            CrashlyticsWrapper.log(6, "CommentAudioRecord", StringBuilderCache.release(sb2));
            try {
                MediaRecorder mediaRecorder9 = this.LJFF;
                if (mediaRecorder9 != null) {
                    mediaRecorder9.reset();
                    MediaRecorder mediaRecorder10 = this.LJFF;
                    if (mediaRecorder10 != null) {
                        MediaRecorderEntry.Companion.release(mediaRecorder10, TokenCert.Companion.with(this.LIZJ));
                    }
                    this.LJFF = null;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com4.aud5.rec1.com43", "rel", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "CommentAudioRecord", "MediaRecorder release fail - " + e2);
            }
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.LJIIIZ;
            if (pthreadHandlerThreadV2 != null) {
                Intrinsics.checkNotNull(pthreadHandlerThreadV2);
                pthreadHandlerThreadV2.quitSafely();
                this.LJIIIZ = null;
                this.LJIIJ = null;
            }
        }
    }

    public C1784230wQE(C1064110dgk listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = "bpea-comment_audio_record_start";
        this.LIZIZ = "bpea-comment_audio_record_stop";
        this.LIZJ = "bpea-comment_audio_record_release";
        this.LIZLLL = listener;
        this.LJIIJJI = new ArrayList();
        int i = 0;
        do {
            ((ArrayList) this.LJIIJJI).add(0);
            i++;
        } while (i < 40);
    }

    @Override // android.media.MediaRecorder.OnErrorListener
    public final void onError(MediaRecorder mediaRecorder, int i, int i2) {
        this.LIZLLL.LIZ(false);
        MediaRecorder mediaRecorder2 = this.LJFF;
        if (mediaRecorder2 != null) {
            try {
                mediaRecorder2.reset();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.aud5.rec1.com43", "oer", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MediaRecorder reset fail - ");
                sb.append(e);
                CrashlyticsWrapper.log(6, "CommentAudioRecord", StringBuilderCache.release(sb));
            }
        }
        File file = this.LJIIIIZZ;
        if (file != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        this.LJI = false;
        this.LIZLLL.LIZIZ(AudioRecordStatus.RRCORD_ERROR, new C1064120dgl("onError", null, null, Integer.valueOf(i), 14));
    }
}
