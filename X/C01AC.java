package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("feed_request_enable_location_info")
/* renamed from: X.01AC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01AC {
    public static final C01AC LIZ = new C01AC();
    public static final boolean LIZIZ = SettingsManager.getInstance().getBooleanValue("feed_request_enable_location_info", false);
}
