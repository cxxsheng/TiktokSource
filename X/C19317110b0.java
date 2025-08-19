package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("contact_related_optimize_config")
/* renamed from: X.10b0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19317110b0 {
    public static final C19317110b0 LIZ = new C19317110b0();

    @Group(isDefault = true, value = "默认")
    public static final C19317210b1 LIZIZ = new C19317210b1(false, false, false, false);

    public static C19317210b1 LIZ() {
        ABManager aBManager = ABManager.getInstance();
        C19317210b1 c19317210b1 = LIZIZ;
        C19317210b1 c19317210b12 = (C19317210b1) aBManager.getValueSafely(true, "contact_related_optimize_config", 31744, C19317210b1.class, c19317210b1);
        if (c19317210b12 != null) {
            return c19317210b12;
        }
        return c19317210b1;
    }
}
