package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.19Me, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21568119Me {
    public Runnable LIZ;
    public final Function1<? super Long, Unit> LIZIZ;
    public final boolean LIZJ;
    public int LIZLLL;
    public final int LJ;
    public final boolean LJFF;

    public C21568119Me() {
        throw null;
    }

    public final void LIZ(long j) {
        try {
            if (this.LJFF) {
                Function1<? super Long, Unit> function1 = this.LIZIZ;
                if (function1 != null) {
                    function1.invoke(Long.valueOf(j));
                    return;
                }
                return;
            }
            Runnable runnable = this.LIZ;
            if (runnable != null) {
                runnable.run();
            }
            if (!this.LIZJ) {
                this.LIZ = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ba.ta.vid259", "safrucal1", "java/lang/Exception", ProfileManager.VERSION);
            Logger.getLogger("inside").info(e.getMessage());
        }
    }

    public C21568119Me(long j, int i, Runnable runnable, Function1 function1, boolean z) {
        boolean z2;
        this.LIZ = runnable;
        this.LIZIZ = function1;
        this.LIZJ = z;
        long j2 = i;
        this.LIZLLL = (int) (j2 / j);
        this.LJ = (int) (j2 % j);
        if (function1 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJFF = z2;
    }
}
