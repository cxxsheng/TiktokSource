package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("gd_comprehensive_lynx_load_config")
/* renamed from: X.16OT, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16OT {
    public static final C16OT LIZ = new C16OT();
    public static final C16P6 LIZIZ;

    static {
        C16P6 c16p6 = new C16P6(Boolean.FALSE, Boolean.FALSE, null, Boolean.FALSE, Boolean.FALSE);
        C16P6 c16p62 = (C16P6) ABManager.getInstance().getValueSafely(true, "gd_comprehensive_lynx_load_config", 31744, C16P6.class, c16p6);
        if (c16p62 != null) {
            c16p6 = c16p62;
        }
        LIZIZ = c16p6;
    }
}
