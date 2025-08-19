package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("login_fetch_did_timeout")
/* renamed from: X.00CS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00CS {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("login_fetch_did_timeout", true);
}
