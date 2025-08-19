package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.file.transfer.WebGLUserDirTransferManager;
import com.tt.miniapp.base.path.PathUtil;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.io.FilesKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Iqq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483450Iqq {
    public final String LIZ;
    public final File LIZIZ;
    public final AtomicInteger LIZJ;
    public final CountDownLatch LIZLLL;

    public final boolean LIZJ(Context context) {
        WebGLUserDirTransferManager webGLUserDirTransferManager = WebGLUserDirTransferManager.LIZ;
        String str = this.LIZ;
        webGLUserDirTransferManager.getClass();
        try {
            return LIZIZ(this.LIZIZ, new File(PathUtil.getUserDir(context), str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.tra.WebGLUserDirTransferManager$TransferTask", "transferWebGLUserToBdpUser", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("WebGLUserDirTransferManager", "rename fail, catch exception", e);
            return false;
        }
    }

    public final synchronized void LIZ(Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this.LIZJ.compareAndSet(0, 1)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("task of appId:");
            sb.append(this.LIZ);
            sb.append(" has executed, return");
            BdpLogger.i("WebGLUserDirTransferManager", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("execute task of appId:");
        sb2.append(this.LIZ);
        sb2.append(" begin");
        BdpLogger.i("WebGLUserDirTransferManager", StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zLIZJ = LIZJ(context);
        this.LIZLLL.countDown();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        AtomicInteger atomicInteger = this.LIZJ;
        if (zLIZJ) {
            i = 2;
        } else {
            i = 3;
        }
        if (atomicInteger.compareAndSet(1, i)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("execute task of appId:");
            sb3.append(this.LIZ);
            sb3.append(" finish, result=");
            sb3.append(zLIZJ);
            sb3.append(", cost=");
            sb3.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
            sb3.append("ms");
            BdpLogger.i("WebGLUserDirTransferManager", StringBuilderCache.release(sb3));
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("set result of appId:");
        sb4.append(this.LIZ);
        sb4.append(" more than once!");
        throw new IllegalStateException(StringBuilderCache.release(sb4));
    }

    public C483450Iqq(String appId, File originDir) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(originDir, "originDir");
        this.LIZ = appId;
        this.LIZIZ = originDir;
        this.LIZJ = new AtomicInteger(0);
        this.LIZLLL = new CountDownLatch(1);
    }

    public static boolean LIZIZ(File file, File file2) throws IOException {
        boolean z;
        if (!file.exists() || !file.isDirectory()) {
            return false;
        }
        if (!file2.exists() && !file2.mkdirs()) {
            return false;
        }
        String[] list = file2.list();
        if ((list == null || list.length == 0) && file.renameTo(file2)) {
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            z = true;
            for (File file3 : fileArrListFiles) {
                File file4 = new File(file2, file3.getName());
                try {
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.tra.WebGLUserDirTransferManager$TransferTask", "moveAllFiles", "java/io/IOException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Error moving ");
                    sb.append(file3.getAbsolutePath());
                    sb.append(": ");
                    sb.append(e.getMessage());
                    BdpLogger.e("WebGLUserDirTransferManager", StringBuilderCache.release(sb));
                }
                if (file3.isFile()) {
                    if (file3.renameTo(file4)) {
                        continue;
                    } else {
                        FilesKt.copyTo$default(file3, file4, true, 0, 4, null);
                        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Failed to delete file: ");
                            sb2.append(file3.getAbsolutePath());
                            throw new IOException(StringBuilderCache.release(sb2));
                        }
                        continue;
                    }
                } else if (file3.isDirectory() && !LIZIZ(file3, file4)) {
                    z = false;
                }
            }
        } else {
            z = true;
        }
        if (!FilesKt__UtilsKt.deleteRecursively(file) && file.exists()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Failed to delete source directory: ");
            sb3.append(file.getAbsolutePath());
            BdpLogger.w("WebGLUserDirTransferManager", StringBuilderCache.release(sb3));
            return false;
        }
        return z;
    }
}
