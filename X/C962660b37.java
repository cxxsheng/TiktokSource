package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("ad_feed_boost")
/* renamed from: X.0b37, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962660b37 {

    @Group(isDefault = true)
    public static final C961730b1c LIZ = new C961730b1c(0, 0, false);

    public static C961730b1c LIZ() {
        ABManager aBManager = ABManager.getInstance();
        C961730b1c c961730b1c = LIZ;
        C961730b1c c961730b1c2 = (C961730b1c) aBManager.getValueSafely(true, "ad_feed_boost", 31744, C961730b1c.class, c961730b1c);
        if (c961730b1c2 != null) {
            return c961730b1c2;
        }
        return c961730b1c;
    }
}
