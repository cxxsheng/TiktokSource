package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("photos_detail_widget_frequency")
/* renamed from: X.14P3, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14P3 {

    @Group(isDefault = true, value = "默认")
    public static final C14P4 LIZ = new C14P4();

    public static C14P4 LIZ() {
        ABManager aBManager = ABManager.getInstance();
        C14P4 c14p4 = LIZ;
        C14P4 c14p42 = (C14P4) aBManager.getValueSafely(true, "photos_detail_widget_frequency", 31744, C14P4.class, c14p4);
        if (c14p42 != null) {
            return c14p42;
        }
        return c14p4;
    }
}
