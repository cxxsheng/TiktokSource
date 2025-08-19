package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("im_aweme_anchor_prop_share_enable")
/* renamed from: X.00gB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C182000gB {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("im_aweme_anchor_prop_share_enable", true);

    @JvmStatic
    public static final boolean LIZ() {
        return LIZ;
    }
}
