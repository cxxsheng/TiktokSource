package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("enable_no_upload_publish")
/* renamed from: X.0TAt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C746720TAt {
    @JvmStatic
    public static final boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("enable_no_upload_publish", true);
    }
}
