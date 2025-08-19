package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.13LM, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C13LM extends C13LJ {
    @Override // X.C13LJ
    public boolean LJIIIIZZ(Object obj) {
        if (!(obj instanceof Integer) && !(obj instanceof Double)) {
            return false;
        }
        return true;
    }

    public static Object LJIIIZ(Object obj) {
        if (obj != null && (obj instanceof Integer)) {
            return Double.valueOf(((Integer) obj).doubleValue());
        }
        return obj;
    }

    @Override // X.C13LJ
    public final String LJFF(Object obj) {
        if (obj == null) {
            return null;
        }
        Object objLJIIIZ = LJIIIZ(obj);
        if (objLJIIIZ instanceof Double) {
            return Double.toString(((Double) objLJIIIZ).doubleValue());
        }
        return "invalid_args";
    }

    @Override // X.C13LJ
    public final int LIZLLL(Object obj, Object obj2) {
        try {
            return Double.compare(((Double) LJIIIZ(obj)).doubleValue(), ((Double) LJIIIZ(obj2)).doubleValue());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.deg.deg3", "com13", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }
}
