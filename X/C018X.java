package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("enable_aweme_relation_label_cache")
/* renamed from: X.018X, reason: invalid class name */
/* loaded from: classes.dex */
public final class C018X {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("enable_aweme_relation_label_cache", true);
}
