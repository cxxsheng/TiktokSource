package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_paragraph_component_xigua_text")
/* renamed from: X.00ms, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C223500ms {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_paragraph_component_xigua_text", 31744, 1) == 0) {
            z = false;
        }
        LIZ = z;
    }
}
