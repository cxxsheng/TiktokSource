package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("recommend_reason_check_without_follow_settings")
/* renamed from: X.00Dt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C085800Dt {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("recommend_reason_check_without_follow_settings", false);
}
