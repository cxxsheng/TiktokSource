package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("fetch_search_recom_word_vm_fix")
/* renamed from: X.00mz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C224200mz {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("fetch_search_recom_word_vm_fix", 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
