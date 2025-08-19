package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("enable_cocreate_entrance")
/* renamed from: X.019U, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019U {
    @JvmStatic
    public static final boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("enable_cocreate_entrance", true);
    }
}
