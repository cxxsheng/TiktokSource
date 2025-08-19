package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("react_mic_status")
/* renamed from: X.014g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3159014g {
    @JvmStatic
    public static final int LIZ() {
        return SettingsManager.getInstance().getIntValue("react_mic_status", 1);
    }
}
