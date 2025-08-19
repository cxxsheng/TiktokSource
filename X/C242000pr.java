package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("profile_slide_video_theater_schema")
/* renamed from: X.00pr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C242000pr {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("profile_slide_video_theater_schema", "aweme://lvideo_page?channel_id=94349595269&title=放映厅");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
