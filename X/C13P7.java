package X;

import android.text.TextUtils;
import com.ss.android.ugc.playerkit.session.Session;
import com.ss.android.ugc.playerkit.session.SessionManager;

/* renamed from: X.13P7, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13P7 {
    public static final C13P7 LIZJ = new C13P7();
    public C13PA LIZ;
    public final C13P8 LIZIZ = new C13P9() { // from class: X.13P8
    };

    public final C13OS LIZ(String str) {
        Session sessionLIZJ;
        C13OS c13os = null;
        if (TextUtils.isEmpty(str) || (sessionLIZJ = SessionManager.LJJIIZ.LIZJ(str)) == null) {
            return null;
        }
        C13OS c13os2 = sessionLIZJ.state;
        if (c13os2 == null) {
            synchronized (this) {
                if (sessionLIZJ.state == null) {
                    c13os = new C13OS();
                    sessionLIZJ.state = c13os;
                }
            }
            return c13os;
        }
        return c13os2;
    }
}
