package X;

import com.ss.android.ugc.aweme.experiment.ObjCachePoolSizeAB;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import kotlin.Lazy;

/* renamed from: X.0jEW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277250jEW {
    public static final Queue<StringBuilder> LIZ;
    public static final long LIZIZ;

    public static StringBuilder LIZ() {
        StringBuilder sb = (StringBuilder) ((ArrayBlockingQueue) LIZ).poll();
        if (sb != null) {
            return sb;
        }
        return new StringBuilder(((Number) ObjCachePoolSizeAB.LIZLLL.getValue()).intValue());
    }

    static {
        Lazy lazy = ObjCachePoolSizeAB.LIZ;
        LIZ = new ArrayBlockingQueue(((Number) ObjCachePoolSizeAB.LIZIZ.getValue()).intValue());
        LIZIZ = (((Number) ObjCachePoolSizeAB.LIZJ.getValue()).intValue() * 1024) / 2;
    }

    public static void LIZIZ(StringBuilder sb) {
        if (sb.length() >= LIZIZ) {
            return;
        }
        sb.setLength(0);
        ((ArrayBlockingQueue) LIZ).offer(sb);
    }
}
