package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("diamond_enable_fluency_collection")
/* renamed from: X.01AO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01AO {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("diamond_enable_fluency_collection", true);
}
