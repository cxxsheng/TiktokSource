package X;

import com.bytedance.ies.abmock.SettingsManager;

/* renamed from: X.02hq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C701902hq {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("feed_find_bug_setting", 1);

    public static boolean LIZ() {
        if (LIZ >= 3) {
            return true;
        }
        return false;
    }
}
