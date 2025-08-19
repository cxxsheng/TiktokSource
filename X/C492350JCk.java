package X;

import android.app.Application;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.report.TMDataCollector;
import com.bytedance.timonbase.scene.lifecycle.ForegroundState;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JCk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492350JCk {
    public static MappedByteBuffer LIZ;
    public static FileChannel LIZIZ;
    public static final Object LIZJ = new Object();
    public static boolean LIZLLL;

    public static ForegroundState LIZ() {
        if (LIZ != null && !LIZLLL) {
            try {
                ForegroundState foregroundStateLIZJ = LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("/proc/");
                sb.append(foregroundStateLIZJ.a);
                if (!new File(StringBuilderCache.release(sb)).exists()) {
                    return new ForegroundState(foregroundStateLIZJ.a, false, foregroundStateLIZJ.c);
                }
                return foregroundStateLIZJ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.timonbase.sce.lif.ForegroundHolder", "getForegroundState", "java/lang/Exception", ProfileManager.VERSION);
                TMDataCollector.INSTANCE.reportException("ForegroundHolder_error", e, "getForegroundState failed ", MapsKt__MapsKt.emptyMap(), false);
                return new ForegroundState(Process.myPid(), LIZLLL, System.currentTimeMillis());
            }
        }
        return new ForegroundState(Process.myPid(), LIZLLL, System.currentTimeMillis());
    }

    public static ForegroundState LIZJ() {
        ForegroundState foregroundState;
        synchronized (LIZJ) {
            FileLock fileLockLock = null;
            try {
                try {
                    MappedByteBuffer mappedByteBuffer = LIZ;
                    if (mappedByteBuffer == null) {
                        Intrinsics.throwNpe();
                    }
                    FileChannel fileChannel = LIZIZ;
                    if (fileChannel == null) {
                        Intrinsics.throwNpe();
                    }
                    fileLockLock = fileChannel.lock();
                    boolean z = false;
                    mappedByteBuffer.position(0);
                    int i = mappedByteBuffer.getInt();
                    byte b = mappedByteBuffer.get();
                    long j = mappedByteBuffer.getLong();
                    if (b == 1) {
                        z = true;
                    }
                    foregroundState = new ForegroundState(i, z, j);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.timonbase.sce.lif.ForegroundHolder", "readForegroundState", "java/lang/Exception", ProfileManager.VERSION);
                    TMDataCollector.INSTANCE.reportException("ForegroundHolder_error", e, "readForegroundState failed ", MapsKt__MapsKt.emptyMap(), false);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    return new ForegroundState(Process.myPid(), LIZLLL, System.currentTimeMillis());
                }
            } catch (Throwable th) {
                if (fileLockLock != null) {
                    fileLockLock.release();
                }
                throw th;
            }
        }
        return foregroundState;
    }

    public static void LIZLLL(boolean z) {
        FileChannel fileChannel;
        LIZLLL = z;
        MappedByteBuffer mappedByteBuffer = LIZ;
        if (mappedByteBuffer != null) {
            synchronized (LIZJ) {
                FileLock fileLockLock = null;
                try {
                    try {
                        fileChannel = LIZIZ;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.timonbase.sce.lif.ForegroundHolder", "setForeground$timonbase_release", "java/lang/Exception", ProfileManager.VERSION);
                        TMDataCollector tMDataCollector = TMDataCollector.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setForeground failed ");
                        sb.append(z);
                        tMDataCollector.reportException("ForegroundHolder_error", e, StringBuilderCache.release(sb), MapsKt__MapsKt.emptyMap(), false);
                        if (0 != 0) {
                        }
                    }
                    if (fileChannel != null) {
                        fileLockLock = fileChannel.lock();
                        if (z) {
                            mappedByteBuffer.position(0);
                            int iMyPid = Process.myPid();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            mappedByteBuffer.putInt(iMyPid);
                            mappedByteBuffer.put((byte) 1);
                            mappedByteBuffer.putLong(jCurrentTimeMillis);
                        } else {
                            mappedByteBuffer.position(0);
                            int i = mappedByteBuffer.getInt();
                            if (Process.myPid() == i) {
                                mappedByteBuffer.position(0);
                                mappedByteBuffer.putInt(i);
                                mappedByteBuffer.put((byte) 0);
                                mappedByteBuffer.putLong(System.currentTimeMillis());
                            }
                        }
                        if (fileLockLock != null) {
                            fileLockLock.release();
                        }
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        fileLockLock.release();
                    }
                    throw th;
                }
            }
        }
    }

    public static void LIZIZ(Application application, boolean z) {
        LIZLLL = z;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application), "timon.foreground.status"), "rw");
            LIZIZ = randomAccessFile.getChannel();
            LIZ = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_WRITE, 0L, 13L);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.timonbase.sce.lif.ForegroundHolder", "in", "java/lang/Exception", ProfileManager.VERSION);
            TMDataCollector.INSTANCE.reportException("ForegroundHolder_error", e, "ForegroundHolder init failed ", MapsKt__MapsKt.emptyMap(), false);
        }
    }
}
