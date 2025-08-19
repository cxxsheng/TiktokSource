package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;

@ABKey("abmock_v1_uninstall")
/* renamed from: X.01GV, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01GV {
    public static void LIZ() {
        Keva repo = Keva.getRepo("ab_repo_cold_boot");
        if (repo.contains("v1_uninstall_enable")) {
            repo.erase("v1_uninstall_enable");
        }
        repo.storeInt("new_v1_uninstall_enable", ABManager.getInstance().getIntValue(true, "abmock_v1_uninstall", 31744, 0));
    }
}
