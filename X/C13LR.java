package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.13LR, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C13LR extends C13LJ {
    @Override // X.C13LJ
    public final boolean LJIIIIZZ(Object obj) {
        if ((obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // X.C13LJ
    public final String LJFF(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Boolean) {
            return Boolean.toString(((Boolean) obj).booleanValue());
        }
        return "invalid_args";
    }

    @Override // X.C13LJ
    public final int LIZLLL(Object obj, Object obj2) {
        try {
            return Boolean.compare(((Boolean) obj2).booleanValue(), ((Boolean) obj).booleanValue());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.deg.deg10", "com13", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }
}
