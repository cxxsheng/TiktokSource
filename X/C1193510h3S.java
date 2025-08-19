package X;

import Y.AObjectS164S0100000_26;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;

/* renamed from: X.0h3S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193510h3S {
    public static final /* synthetic */ int LJFF = 0;
    public final C0ZHL LIZ;
    public C964370b5s LIZIZ;
    public InterfaceC1193530h3U LIZJ;
    public boolean LIZLLL = true;
    public final AObjectS164S0100000_26 LJ = new AObjectS164S0100000_26(this, 11);

    public final String LIZ() {
        Context applicationContext;
        C964360b5r c964360b5rLIZ;
        C964350b5q c964350b5qLIZIZ;
        C964360b5r c964360b5rLIZ2;
        C964350b5q c964350b5qLIZ;
        C0ZHL c0zhl = this.LIZ;
        if (c0zhl == null || (applicationContext = c0zhl.LIZ) == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (C0Z8X.LIZ(applicationContext)) {
            C964370b5s c964370b5s = this.LIZIZ;
            if (c964370b5s != null && (c964360b5rLIZ2 = c964370b5s.LIZ()) != null && (c964350b5qLIZ = c964360b5rLIZ2.LIZ()) != null) {
                return c964350b5qLIZ.LIZ();
            }
            return null;
        }
        C964370b5s c964370b5s2 = this.LIZIZ;
        if (c964370b5s2 != null && (c964360b5rLIZ = c964370b5s2.LIZ()) != null && (c964350b5qLIZIZ = c964360b5rLIZ.LIZIZ()) != null) {
            return c964350b5qLIZIZ.LIZ();
        }
        return null;
    }

    public C1193510h3S(C0ZHL c0zhl) {
        this.LIZ = c0zhl;
    }
}
