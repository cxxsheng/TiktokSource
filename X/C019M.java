package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("close_vframe_upload")
/* renamed from: X.019M, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019M {
    @JvmStatic
    public static final int LIZ() {
        return SettingsManager.getInstance().getIntValue("close_vframe_upload", 0);
    }
}
