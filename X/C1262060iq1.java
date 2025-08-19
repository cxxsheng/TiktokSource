package X;

import android.app.Application;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.clientreport.data.Config;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.LinkedList;

/* renamed from: X.0iq1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262060iq1 {
    public static volatile C1262060iq1 LIZLLL;
    public int LIZ = 4;
    public final LinkedList<File> LIZIZ = new LinkedList<>();
    public String LIZJ = null;

    public static C1262060iq1 LIZIZ() {
        if (LIZLLL == null) {
            synchronized (C1262060iq1.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C1262060iq1();
                }
            }
        }
        return LIZLLL;
    }

    public static File LIZJ() {
        Application application = ApplicationHolder.getApplication();
        if (application == null) {
            return null;
        }
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application), "java_alloc");
        if (!file.exists()) {
            try {
                file.mkdirs();
                return file;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem.jav", "gpar4dir", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return file;
    }

    public final void LJFF() {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("java_alloc_");
            sb.append(System.currentTimeMillis());
            sb.append(".bb.tmp");
            LJI(StringBuilderCache.release(sb));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem.jav", "safi", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final File LIZLLL() {
        synchronized (this) {
            if (this.LIZJ == null) {
                this.LIZJ = "" + System.currentTimeMillis();
            }
        }
        File fileLIZJ = LIZJ();
        if (fileLIZJ == null) {
            return null;
        }
        File file = new File(fileLIZJ, this.LIZJ);
        if (!file.exists()) {
            try {
                file.mkdirs();
                return file;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem.jav", "gsadir", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return file;
    }

    public final void LIZ(long j) {
        try {
            File fileLIZJ = LIZJ();
            if (fileLIZJ != null && fileLIZJ.exists()) {
                File fileLIZLLL = LIZLLL();
                File[] fileArrListFiles = fileLIZJ.listFiles();
                if (fileArrListFiles != null && fileLIZLLL != null) {
                    for (File file : fileArrListFiles) {
                        if (file.isDirectory() && !TextUtils.equals(file.getName(), fileLIZLLL.getName())) {
                            if (file.getName().endsWith("reported")) {
                                FileUtils.deleteFile(file);
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(file.getName());
                                sb.append(".reported");
                                File file2 = new File(fileLIZJ, StringBuilderCache.release(sb));
                                if (file.renameTo(file2)) {
                                    File[] fileArrListFiles2 = file2.listFiles();
                                    if (fileArrListFiles2 != null) {
                                        for (File file3 : fileArrListFiles2) {
                                            if (file3.isFile() && file3.getName().endsWith(".bb")) {
                                                LJ(file3, j);
                                            }
                                        }
                                    }
                                    FileUtils.deleteFile(file2);
                                } else {
                                    FileUtils.deleteFile(file);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem.jav", "chandr", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(java.lang.String r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1262060iq1.LJI(java.lang.String):boolean");
    }

    public static void LJ(File file, long j) throws IOException {
        if (!file.exists() || !file.isFile() || !file.canRead() || file.length() > Config.DEFAULT_MAX_FILE_LENGTH || file.length() < 0) {
            return;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect((int) file.length());
        try {
            FileChannel channel = new FileInputStream(file).getChannel();
            try {
                channel.read(byteBufferAllocateDirect);
                channel.close();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem.jav", "rfi", "java/lang/Throwable", ProfileManager.VERSION);
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mem.jav", "rfi", "java/lang/Throwable", ProfileManager.VERSION);
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem.jav", "rfi", "java/io/FileNotFoundException", ProfileManager.VERSION);
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mem.jav", "rfi", "java/io/IOException", ProfileManager.VERSION);
        }
        C1262120iq7 c1262120iq7 = new C1262120iq7();
        c1262120iq7.LJFF = j;
        C1262180iqD.LJIIJJI(byteBufferAllocateDirect, c1262120iq7);
    }
}
