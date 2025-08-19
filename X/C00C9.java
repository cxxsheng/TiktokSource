package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("flow_feed_entrance_event_type")
/* renamed from: X.00C9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00C9 {
    public static final String[] LIZ = (String[]) SettingsManager.getInstance().getValueSafely("flow_feed_entrance_event_type", String[].class, new String[0]);
}
