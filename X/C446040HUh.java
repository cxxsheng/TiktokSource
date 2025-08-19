package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.0HUh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446040HUh {
    public static final Map<String, Lock> LIZLLL = new HashMap();
    public final File LIZ;
    public FileChannel LIZIZ;
    public final Lock LIZJ;

    public final void LIZJ() throws IOException {
        FileChannel fileChannel = this.LIZIZ;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.sy.v4.ut.ProcessLock", "unProcessLock", "java/io/IOException", ProfileManager.VERSION);
            }
        }
        this.LIZJ.unlock();
    }

    public final void LIZ() throws IOException {
        try {
            File parentFile = this.LIZ.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(new FileOutputStream(this.LIZ));
            this.LIZIZ = fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel;
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.lock();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.sy.v4.ut.ProcessLock", "processLock", "java/io/IOException", ProfileManager.VERSION);
            throw new IllegalStateException("Unable to grab file lock.", e);
        }
    }

    public final boolean LIZIZ() {
        this.LIZJ.lock();
        try {
            File parentFile = this.LIZ.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(new FileOutputStream(this.LIZ));
            this.LIZIZ = fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel;
            if (fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.tryLock() != null) {
                return true;
            }
            return false;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.sy.v4.ut.ProcessLock", "tryProcessLock", "java/io/IOException", ProfileManager.VERSION);
            throw new IllegalStateException("Unable to grab file lock.", e);
        }
    }

    public C446040HUh(File file) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sync_sdk");
        sb.append(".lck");
        File file2 = new File(file, StringBuilderCache.release(sb));
        this.LIZ = file2;
        if (!file2.exists()) {
            try {
                file2.createNewFile();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sy.v4.ut.ProcessLock", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (this.LIZ.exists()) {
            Map<String, Lock> map = LIZLLL;
            synchronized (map) {
                String absolutePath = this.LIZ.getAbsolutePath();
                Lock reentrantLock = (Lock) ((HashMap) map).get(absolutePath);
                if (reentrantLock == null) {
                    reentrantLock = new ReentrantLock();
                    ((HashMap) map).put(absolutePath, reentrantLock);
                }
                this.LIZJ = reentrantLock;
            }
            return;
        }
        this.LIZJ = null;
    }
}
