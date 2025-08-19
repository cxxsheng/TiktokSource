package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fresco.sharp.SharpPostProcessor;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0z65, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1887060z65 {
    public static final C1887060z65 LIZIZ = new C1887060z65();
    public SharpPostProcessor LIZ;

    public final SharpPostProcessor LIZ(C1664500tJ7 c1664500tJ7) {
        int i;
        C1887070z66 c1887070z66 = null;
        if (c1664500tJ7 == null || (i = c1664500tJ7.LIZ) <= 0) {
            return null;
        }
        if (this.LIZ == null) {
            try {
                c1887070z66 = Lighten.LIZIZ().LJJLJLI;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lig21.sharp.SharpPostProcessorUtil", "getSharpConfig", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (i == 10 && c1887070z66 != null) {
                this.LIZ = new SharpPostProcessor(c1887070z66.LIZ, c1887070z66.LIZIZ, c1887070z66.LIZJ, c1887070z66.LIZLLL, c1887070z66.LJ, c1887070z66.LJFF, c1887070z66.LJI);
            } else {
                this.LIZ = new SharpPostProcessor(c1664500tJ7.LIZ);
            }
        } else {
            try {
                c1887070z66 = Lighten.LIZIZ().LJJLJLI;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.lig21.sharp.SharpPostProcessorUtil", "getSharpConfig", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (i == 10 && c1887070z66 != null) {
                this.LIZ.updateSharpParams(c1887070z66.LIZ, c1887070z66.LIZIZ, c1887070z66.LIZJ, c1887070z66.LIZLLL, c1887070z66.LJ, c1887070z66.LJFF, c1887070z66.LJI);
            } else {
                this.LIZ.updateSharpTemplate(c1664500tJ7.LIZ);
            }
        }
        return this.LIZ;
    }
}
