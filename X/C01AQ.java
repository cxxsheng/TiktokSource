package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("nearby_diamond_fold_setting")
/* renamed from: X.01AQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01AQ {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("nearby_diamond_fold_setting", true);
}
