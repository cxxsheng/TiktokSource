package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.0MAk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568270MAk {
    public final Map<String, C568290MAm> LIZ = new HashMap();
    public final C568280MAl LIZIZ = new C568280MAl();

    public final void LIZ(String str) {
        C568290MAm c568290MAm;
        synchronized (this) {
            c568290MAm = (C568290MAm) ((HashMap) this.LIZ).get(str);
            int i = c568290MAm.LIZIZ;
            if (i >= 1) {
                int i2 = i - 1;
                c568290MAm.LIZIZ = i2;
                if (i2 == 0) {
                    C568290MAm c568290MAm2 = (C568290MAm) ((HashMap) this.LIZ).remove(str);
                    if (c568290MAm2.equals(c568290MAm)) {
                        this.LIZIZ.LIZIZ(c568290MAm2);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Removed the wrong lock, expected to remove: ");
                        sb.append(c568290MAm);
                        sb.append(", but actually removed: ");
                        sb.append(c568290MAm2);
                        sb.append(", safeKey: ");
                        sb.append(str);
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Cannot release a lock that is not held, safeKey: ");
                sb2.append(str);
                sb2.append(", interestedThreads: ");
                sb2.append(c568290MAm.LIZIZ);
                throw new IllegalStateException(StringBuilderCache.release(sb2));
            }
        }
        ((ReentrantLock) c568290MAm.LIZ).unlock();
    }
}
