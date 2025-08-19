package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.13LN, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C13LN extends C13LJ {
    @Override // X.C13LJ
    public boolean LJIIIIZZ(Object obj) {
        return obj instanceof Integer;
    }

    @Override // X.C13LJ
    public final String LJFF(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return Integer.toString(((Integer) obj).intValue());
        }
        return "invalid_args";
    }

    @Override // X.C13LJ
    public int LIZLLL(Object obj, Object obj2) {
        try {
            return Integer.compare(((Integer) obj).intValue(), ((Integer) obj2).intValue());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.deg.deg6", "com13", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }
}
