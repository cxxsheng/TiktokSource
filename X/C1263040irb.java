package X;

import com.bytedance.sysmonitor.raphael.Raphael;

/* renamed from: X.0irb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263040irb extends AbstractC1263610isW {
    public static volatile C1263040irb LIZ;

    @Override // X.AbstractC1263610isW
    public final void stop() {
        super.stop();
        if (AbstractC1263610isW.loadLibrary()) {
            Raphael.stop();
        }
    }

    public static synchronized C1263040irb LIZ() {
        if (LIZ == null) {
            synchronized (C1263040irb.class) {
                LIZ = new C1263040irb();
            }
        }
        return LIZ;
    }

    @Override // X.AbstractC1263610isW
    public final void print(String str) {
        super.print(str);
        if (AbstractC1263610isW.loadLibrary()) {
            Raphael.print(str);
        }
    }

    @Override // X.AbstractC1263610isW
    public final void start(int i, String str) {
        LIZIZ(i, str, null, 0L);
    }

    public final void LIZIZ(int i, String str, String str2, long j) {
        super.start(i, str);
        if (AbstractC1263610isW.loadLibrary()) {
            Raphael.start(i, str, str2, j);
        }
    }
}
