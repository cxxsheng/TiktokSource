package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("preload_boot_class_v2")
/* renamed from: X.0iDs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238410iDs {

    @Group(isDefault = true, value = "默认")
    public static final C1238420iDt LIZ = new C1238420iDt();

    public static C1238420iDt LIZ() {
        ABManager aBManager = ABManager.getInstance();
        C1238420iDt c1238420iDt = LIZ;
        C1238420iDt c1238420iDt2 = (C1238420iDt) aBManager.getValueSafely(true, "preload_boot_class_v2", 31744, C1238420iDt.class, c1238420iDt);
        if (c1238420iDt2 != null) {
            return c1238420iDt2;
        }
        return c1238420iDt;
    }
}
