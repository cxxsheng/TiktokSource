package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("weixin_disable_remind")
/* renamed from: X.017t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3250017t {
    static {
        new C3250017t();
    }

    @JvmStatic
    public static final boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("weixin_disable_remind", false);
    }
}
