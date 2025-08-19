package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_multi_choose_msg_send_delay_ms")
/* renamed from: X.00Dg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C084500Dg {
    public static final long LIZ = SettingsManager.getInstance().getIntValue("im_multi_choose_msg_send_delay_ms", 70);
}
