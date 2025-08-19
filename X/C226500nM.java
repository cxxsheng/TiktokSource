package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_fold_group_request_version")
/* renamed from: X.00nM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C226500nM {
    public static final int LIZ;

    static {
        new C226500nM();
        LIZ = SettingsManager.getInstance().getIntValue("im_fold_group_request_version", 0);
    }
}
