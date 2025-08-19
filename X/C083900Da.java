package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("familiar_friends_count_sync")
/* renamed from: X.00Da, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C083900Da {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("familiar_friends_count_sync", true);
}
