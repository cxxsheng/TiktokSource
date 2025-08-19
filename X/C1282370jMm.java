package X;

import android.content.Context;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* renamed from: X.0jMm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282370jMm {
    public static volatile C1282370jMm LJIIIIZZ;
    public final long LIZ;
    public HandlerC1282360jMl LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public int LJI = -1;
    public long LJII = -1;
    public final Context LIZIZ = AppContextManager.INSTANCE.getApplicationContext();

    public static C1282370jMm LIZ() {
        if (LJIIIIZZ == null) {
            synchronized (C1282370jMm.class) {
                if (LJIIIIZZ == null) {
                    LJIIIIZZ = new C1282370jMm();
                }
            }
        }
        return LJIIIIZZ;
    }

    public C1282370jMm() {
        this.LIZ = -1L;
        this.LIZ = ABManager.getInstance().getIntValue(true, "power_alog_enable", 31744, -1);
    }

    public final void LIZIZ(String str) {
        if (this.LIZ > 0) {
            CrashlyticsWrapper.log(4, "PowerALog", str);
        }
    }
}
