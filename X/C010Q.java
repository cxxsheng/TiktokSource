package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("watch_later_disallow_types")
/* renamed from: X.010Q, reason: invalid class name */
/* loaded from: classes.dex */
public final class C010Q {
    public static final int[] LIZ = (int[]) SettingsManager.getInstance().getValueSafely("watch_later_disallow_types", int[].class, null);
}
