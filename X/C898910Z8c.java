package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("brand_ecommerce_immersive")
/* renamed from: X.0Z8c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898910Z8c {
    public static final C899000Z8l LIZ;

    static {
        C899000Z8l c899000Z8l = new C899000Z8l();
        C899000Z8l c899000Z8l2 = (C899000Z8l) SettingsManager.getInstance().getValueSafely("brand_ecommerce_immersive", C899000Z8l.class, c899000Z8l);
        if (c899000Z8l2 != null) {
            c899000Z8l = c899000Z8l2;
        }
        LIZ = c899000Z8l;
    }
}
