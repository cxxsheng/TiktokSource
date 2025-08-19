package X;

import com.bytedance.ies.abmock.SettingsManager;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Ui1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783740Ui1 {
    @JvmStatic
    public final synchronized C1821140xNl LIZ() {
        C1821140xNl c1821140xNl;
        try {
            c1821140xNl = (C1821140xNl) SettingsManager.getInstance().getValue("xrtc_config", C1821140xNl.class);
            if (c1821140xNl == null) {
                c1821140xNl = new C1821140xNl();
            }
        } finally {
            return c1821140xNl;
        }
        return c1821140xNl;
    }
}
