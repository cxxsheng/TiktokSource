package X;

import com.aweme.im.platform.host.basic.performance.log.IMTaskLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;

/* renamed from: X.14uZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public abstract class AbstractC20457614uZ implements InterfaceC1114010ezE {
    public volatile boolean LIZ;

    public int LIZJ() {
        return 4;
    }

    public final boolean LIZIZ() {
        if ((LIZJ() & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1114010ezE
    public final int targetProcess() {
        PlatformAbility.LIZIZ.getLego().LIZJ();
        return 233832311;
    }

    @Override // X.InterfaceC1114010ezE
    public final void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (IMTaskLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C11HF.LIZ(LIZ()));
            sb.append(" begin hasDone=");
            sb.append(this.LIZ);
            IMTaskLog.LIZ(StringBuilderCache.release(sb));
        }
        if (!this.LIZ) {
            synchronized (this) {
                if (!this.LIZ) {
                    try {
                        doWork();
                    } finally {
                        try {
                            this.LIZ = true;
                        } catch (Throwable th) {
                        }
                    }
                    this.LIZ = true;
                }
            }
        }
        if (IMTaskLog.LIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C11HF.LIZ(LIZ()));
            sb2.append(" over cost=");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            IMTaskLog.LIZ(StringBuilderCache.release(sb2));
        }
    }
}
