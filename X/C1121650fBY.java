package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("low_back_task_experiment")
/* renamed from: X.0fBY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121650fBY {

    @Group(isDefault = true, value = "默认")
    public static final C1121710fBe LIZ = new C1121710fBe();

    @JvmStatic
    public static final C1121710fBe LIZ() {
        ABManager aBManager = ABManager.getInstance();
        C1121710fBe c1121710fBe = LIZ;
        C1121710fBe c1121710fBe2 = (C1121710fBe) aBManager.getValueSafely(true, "low_back_task_experiment", 31744, C1121710fBe.class, c1121710fBe);
        if (c1121710fBe2 != null) {
            return c1121710fBe2;
        }
        return c1121710fBe;
    }
}
