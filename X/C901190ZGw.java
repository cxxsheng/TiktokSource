package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_ai_general_ui_config")
/* renamed from: X.0ZGw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901190ZGw {
    public static final C901200ZGx LIZ;

    static {
        C901200ZGx c901200ZGx = new C901200ZGx();
        C901200ZGx c901200ZGx2 = (C901200ZGx) ABManager.getInstance().getValueSafely(true, "search_ai_general_ui_config", 31744, C901200ZGx.class, c901200ZGx);
        if (c901200ZGx2 != null) {
            c901200ZGx = c901200ZGx2;
        }
        LIZ = c901200ZGx;
    }
}
