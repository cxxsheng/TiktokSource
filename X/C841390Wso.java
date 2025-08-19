package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("dislike_panel_edittext")
/* renamed from: X.0Wso, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C841390Wso {
    public static final C841400Wsp LIZ;

    static {
        C841400Wsp c841400Wsp = new C841400Wsp();
        C841400Wsp c841400Wsp2 = (C841400Wsp) ABManager.getInstance().getValueSafely(true, "dislike_panel_edittext", 31744, C841400Wsp.class, c841400Wsp);
        if (c841400Wsp2 != null) {
            c841400Wsp = c841400Wsp2;
        }
        LIZ = c841400Wsp;
    }
}
