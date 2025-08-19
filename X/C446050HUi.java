package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.0HUi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446050HUi {
    public static final Map<String, Lock> LJ = new HashMap();
    public final File LIZ;
    public final Lock LIZIZ;
    public final boolean LIZJ;
    public FileChannel LIZLLL;

    public final void LIZ() throws IOException {
        FileChannel fileChannel = this.LIZLLL;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (IOException unused) {
            }
        }
        this.LIZIZ.unlock();
    }

    public C446050HUi(File file, String str, boolean z) {
        Lock reentrantLock;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".lck");
        File file2 = new File(file, StringBuilderCache.release(sb));
        this.LIZ = file2;
        String absolutePath = file2.getAbsolutePath();
        Map<String, Lock> map = LJ;
        synchronized (map) {
            reentrantLock = (Lock) ((HashMap) map).get(absolutePath);
            if (reentrantLock == null) {
                reentrantLock = new ReentrantLock();
                ((HashMap) map).put(absolutePath, reentrantLock);
            }
        }
        this.LIZIZ = reentrantLock;
        this.LIZJ = z;
    }
}
