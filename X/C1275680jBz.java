package X;

import com.GlobalProxyLancet;
import com.bytedance.mt.memorydegradation.NativeMemoryManagerImpl;
import com.xiaomi.clientreport.data.Config;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* renamed from: X.0jBz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275680jBz {
    public static final ExecutorService LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    public static final C1275690jC0 LIZIZ = new AbstractC1275720jC3() { // from class: X.0jC0
        public final List<byte[]> LIZ = new ArrayList();

        @Override // X.AbstractC1275720jC3
        public final synchronized void LIZ(long j) {
            if (!((ArrayList) this.LIZ).isEmpty()) {
                return;
            }
            int i = (int) (j / Config.DEFAULT_MAX_FILE_LENGTH);
            if (i <= 0) {
                return;
            }
            int i2 = 0;
            do {
                ((ArrayList) this.LIZ).add(new byte[1048576]);
                i2++;
            } while (i2 < i);
        }
    };
    public static final AbstractC1275720jC3 LIZJ = new NativeMemoryManagerImpl();
    public static final C1275700jC1 LIZLLL = new AbstractC1275720jC3() { // from class: X.0jC1
        public C1276140jCj LIZ;

        @Override // X.AbstractC1275720jC3
        public final synchronized void LIZ(long j) {
            if (this.LIZ != null) {
                return;
            }
            int i = (int) (j / Config.DEFAULT_MAX_FILE_LENGTH);
            if (i <= 0) {
                return;
            }
            C1276140jCj c1276140jCj = new C1276140jCj();
            this.LIZ = c1276140jCj;
            c1276140jCj.LIZ(i);
        }
    };
    public static final C1275710jC2 LJ = new AbstractC1275720jC3() { // from class: X.0jC2
        @Override // X.AbstractC1275720jC3
        public final synchronized void LIZ(long j) {
            throw null;
        }
    };
}
