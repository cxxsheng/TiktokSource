package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0isJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263480isJ implements InterfaceC1263500isL {
    public static C1263480isJ LIZLLL;
    public volatile boolean LIZ = true;
    public final ConcurrentLinkedQueue<String> LIZIZ = new ConcurrentLinkedQueue<>();
    public final AtomicInteger LIZJ = new AtomicInteger(0);

    public final C1263380is9 LIZ() {
        return new C1263380is9(this.LIZIZ);
    }

    public static C1263480isJ LIZIZ() {
        if (LIZLLL == null) {
            synchronized (C1263480isJ.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C1263480isJ();
                }
            }
        }
        return LIZLLL;
    }

    public final synchronized void LIZLLL() {
        if (this.LIZJ.get() > 524288) {
            int i = 0;
            this.LIZ = false;
            while (!this.LIZIZ.isEmpty()) {
                try {
                    String strPoll = this.LIZIZ.poll();
                    if (strPoll != null) {
                        int length = strPoll.length();
                        i += length;
                        this.LIZJ.getAndAdd(-length);
                        if (i < 104857) {
                        }
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lib.bu.ScalpelServerUploaderLogger", "trimBuffer", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
        }
    }

    public final void LIZJ(int i, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        if (i != 4) {
            if (i == 6) {
                sb.append("E");
            }
        } else {
            sb.append("I");
        }
        sb.append("(^)");
        sb.append(jCurrentTimeMillis);
        sb.append("(^)");
        sb.append(str);
        sb.append("(^#)");
        this.LIZIZ.add(sb.toString());
        if (this.LIZJ.addAndGet(sb.length()) > 524288 && this.LIZ) {
            LIZLLL();
            this.LIZ = true;
        }
    }
}
