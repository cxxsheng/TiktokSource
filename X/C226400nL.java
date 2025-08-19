package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_con_msg_limit")
/* renamed from: X.00nL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C226400nL {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("im_con_msg_limit", 50);
}
