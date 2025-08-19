package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("enable_cover_effect")
/* renamed from: X.0S7k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C720370S7k {
    @JvmStatic
    public static final boolean LIZ() {
        if (SettingsManager.getInstance().getIntValue("enable_cover_effect", 0) != 1) {
            return false;
        }
        return true;
    }
}
