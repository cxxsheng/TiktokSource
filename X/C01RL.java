package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.jvm.JvmStatic;

@ABKey("plugin_anr_opt")
/* renamed from: X.01RL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01RL {
    @JvmStatic
    public static final boolean LIZ() {
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZ("plugin_anr_opt", "com/ss/android/ugc/aweme/plugin/experiment/PluginANROpt", "ExpMira", true) || AppContextManager.INSTANCE.isPreinstall()) {
            return true;
        }
        return false;
    }
}
