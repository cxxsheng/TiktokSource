package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;

/* renamed from: X.01ES, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01ES {
    public static void LIZ() {
        Keva.getRepo("ab_repo_cold_boot").storeInt("modify_render_pipeline_ab_exp_key", ABManager.getInstance().getIntValue(true, "vulkan_render_pipeline_xab", 31744, -1));
    }
}
