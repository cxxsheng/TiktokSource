package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("feed_tab_badge_config_large_font")
/* renamed from: X.1FK4, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FK4 {
    public static final C1FK4 LIZ = new C1FK4();

    @Group("红点样式配置")
    public static C1FK1[] LIZIZ;

    public final synchronized C1FK1[] LIZ() {
        C1FK1[] c1fk1Arr = LIZIZ;
        if (c1fk1Arr != null) {
            return c1fk1Arr;
        }
        Object valueSafely = ABManager.getInstance().getValueSafely(true, "feed_tab_badge_config_large_font", 31744, C1FK1[].class, LIZIZ);
        LIZIZ = (C1FK1[]) valueSafely;
        return (C1FK1[]) valueSafely;
    }
}
