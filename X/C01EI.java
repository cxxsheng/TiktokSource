package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;

/* renamed from: X.01EI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01EI {
    public static void LIZ() {
        Keva.getRepo("ab_repo_cold_boot").storeInt("fast_any_to_jsonobject_opt_key1", ABManager.getInstance().getIntValue(true, "fast_any_to_jsonobject_opt_key1", 31744, 0));
        Keva.getRepo("ab_repo_cold_boot").storeInt("jsonobject_parse_opt_key", ABManager.getInstance().getIntValue(true, "jsonobject_parse_opt_key", 31744, 0));
    }
}
