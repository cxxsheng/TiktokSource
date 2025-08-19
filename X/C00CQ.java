package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("connectivity_change_receiver_register")
/* renamed from: X.00CQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00CQ {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("connectivity_change_receiver_register", true);
}
