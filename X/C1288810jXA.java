package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("do_frame_live_preview")
/* renamed from: X.0jXA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288810jXA {

    @Group(isDefault = true, value = "default")
    public static final C1288780jX7 LIZ = new C1288780jX7();
    public static C1288780jX7 LIZIZ;

    @JvmStatic
    public static final C1288780jX7 LIZ() {
        C1288780jX7 c1288780jX7 = LIZIZ;
        if (c1288780jX7 == null) {
            return LIZ;
        }
        return c1288780jX7;
    }
}
