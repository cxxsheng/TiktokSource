package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("follow_detected_relocated")
/* renamed from: X.00Eg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C087100Eg {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("follow_detected_relocated", true);
}
