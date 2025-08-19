package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey(preciseExperiment = true, value = "app_list_permission_v2")
/* renamed from: X.13sY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20190313sY {
    public static final C19905912nm[] LIZ = {new C19905912nm(-1, -1, 99999, 0), new C19905912nm(2, -1, 99999, 1), new C19905912nm(4, -1, 99999, 1), new C19905912nm(2, 2, 5, 3), new C19905912nm(4, 4, 5, 3)};

    public static C19905912nm LIZ() {
        C19905912nm c19905912nm = (C19905912nm) ABManager.getInstance().getValueSafely(true, "app_list_permission_config", 31744, C19905912nm.class, C20190413sZ.LIZ);
        if (c19905912nm == null) {
            return LIZ[0];
        }
        return c19905912nm;
    }
}
