package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.jvm.JvmStatic;

/* renamed from: X.110Z, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C110Z {
    @JvmStatic
    public static final String LIZIZ(int i) {
        if (i == 0) {
            return "fans";
        }
        if (i == 1) {
            return "like";
        }
        if (i == 2) {
            return "at";
        }
        if (i != 3) {
            return null;
        }
        return UGCMonitor.EVENT_COMMENT;
    }

    @JvmStatic
    public static final void LIZ(int i, int i2, boolean z) {
        int i3;
        String strLIZIZ = LIZIZ(i);
        if (strLIZIZ != null) {
            if (z) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            C1289380jY5.LJIIJJI(i3, i2, "message", strLIZIZ);
        }
    }
}
