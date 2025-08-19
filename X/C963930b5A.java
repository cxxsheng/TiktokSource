package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("anr_bomb_disposal")
/* renamed from: X.0b5A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963930b5A {

    @Group(isDefault = true, value = "默认")
    public static final C963940b5B LIZ = new C963940b5B();
    public static C963940b5B LIZIZ = null;

    public static C963940b5B LIZ() {
        C963940b5B c963940b5B = LIZIZ;
        if (c963940b5B != null) {
            return c963940b5B;
        }
        ABManager aBManager = ABManager.getInstance();
        C963940b5B c963940b5B2 = LIZ;
        C963940b5B c963940b5B3 = (C963940b5B) aBManager.getValueSafely(true, "anr_bomb_disposal", 31744, C963940b5B.class, c963940b5B2);
        LIZIZ = c963940b5B3;
        if (c963940b5B3 == null) {
            LIZIZ = c963940b5B2;
        }
        return LIZIZ;
    }
}
