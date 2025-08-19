package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey(preciseExperiment = true, value = "bdp_homepage_miniapp_preload")
/* renamed from: X.019e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3287019e {
    public static boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "bdp_homepage_miniapp_preload", 31744, false);
    }
}
