package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("flow_feed_entrance_aweme_type")
/* renamed from: X.010P, reason: invalid class name */
/* loaded from: classes.dex */
public final class C010P {
    public static final int[] LIZ = (int[]) SettingsManager.getInstance().getValueSafely("flow_feed_entrance_aweme_type", int[].class, new int[0]);
}
