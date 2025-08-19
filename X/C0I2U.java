package X;

import com.bytedance.sysoptimizer.anr.AnrListener;
import com.bytedance.sysoptimizer.anr.AnrManager;

/* renamed from: X.0I2U, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I2U {
    public boolean LIZ;
    public final C0I2T LIZIZ = new AnrListener() { // from class: X.0I2T
        @Override // com.bytedance.sysoptimizer.anr.AnrListener
        public final void onAnrChange(boolean z, int i, AnrManager.AnrReason anrReason) {
            if (z) {
                this.a.LIZ = true;
            }
        }
    };
}
