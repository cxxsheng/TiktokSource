package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("enable_ecom_video_store_schema_update")
/* renamed from: X.00n7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C225000n7 {
    public static final boolean LIZ;

    static {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("enable_ecom_video_store_schema_update", 0) == 1) {
            z = true;
        }
        LIZ = z;
    }
}
