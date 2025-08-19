package X;

import android.content.Context;
import android.os.Environment;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JCK, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JCK {
    public final Context LIZ;
    public final List<String> LIZIZ;
    public BufferedWriter LIZJ;
    public final TransmitHandler LIZLLL;
    public String LJ;
    public boolean LJFF;
    public String LJI;

    public final void LIZ() throws IOException {
        try {
            BufferedWriter bufferedWriter = this.LIZJ;
            if (bufferedWriter != null) {
                bufferedWriter.flush();
            }
            BufferedWriter bufferedWriter2 = this.LIZJ;
            if (bufferedWriter2 != null) {
                bufferedWriter2.close();
            }
            this.LIZJ = null;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.deb2.v8", "clo", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("V8HeapSnapshotWriter", "close", e);
            this.LIZJ = null;
        }
    }

    public C0JCK(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new ArrayList();
        TransmitHandler transmitHandler = new TransmitHandler(HandlerThreadUtil.getNewHandlerThread("mgl_heap_snapshot_thread").getLooper());
        QmiHandler.setName2(transmitHandler, "V8HeapSnapshotWriter_<init>_handler");
        this.LIZLLL = transmitHandler;
        this.LJ = "takeHeapSnapshot";
        this.LJI = "";
    }

    public final void LIZLLL(String str) throws IOException {
        if (this.LIZJ != null) {
            return;
        }
        try {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(this.LIZ, Environment.DIRECTORY_DOWNLOADS);
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null && fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.canWrite()) {
                File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, str);
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
                this.LJI = absolutePath;
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
                file.createNewFile();
                this.LIZJ = new BufferedWriter(new FileWriter(file));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.deb2.v8", "inifnee", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("V8HeapSnapshotWriter", "initFile", e);
        }
    }

    public static String LIZJ(boolean z, boolean z2) {
        if (z) {
            if (z2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dy_game_hprof_");
                sb.append(System.currentTimeMillis());
                sb.append(".heapsnapshot");
                return StringBuilderCache.release(sb);
            }
            return "dy_game_hprof.heapsnapshot";
        }
        if (z2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dy_game_hprof_time_line_");
            sb2.append(System.currentTimeMillis());
            sb2.append(".heaptimeline");
            return StringBuilderCache.release(sb2);
        }
        return "dy_game_hprof_time_line.heaptimeline";
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00d6 A[Catch: IOException -> 0x00da, TRY_LEAVE, TryCatch #2 {IOException -> 0x00da, blocks: (B:48:0x00d1, B:50:0x00d6), top: B:58:0x00d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r13, java.lang.String r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0JCK.LIZIZ(java.lang.String, java.lang.String):void");
    }
}
