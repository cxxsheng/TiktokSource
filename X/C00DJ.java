package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("f2f_track_errormsg")
/* renamed from: X.00DJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00DJ {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("f2f_track_errormsg", true);
}
