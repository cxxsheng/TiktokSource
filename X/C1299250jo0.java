package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.im.platform.PlatformAbility;
import kotlin.jvm.JvmStatic;

@SettingsKey("im_enable_chat_call")
/* renamed from: X.0jo0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299250jo0 {
    @JvmStatic
    public static final boolean LIZ() {
        if (PlatformAbility.LIZIZ.getAccount().LJI()) {
            return false;
        }
        return SettingsManager.getInstance().getBooleanValue("im_enable_chat_call", true);
    }
}
