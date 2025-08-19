package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("edit_toolbar_fans_interaction_sticker_button_text")
/* renamed from: X.00q6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C243500q6 {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("edit_toolbar_fans_interaction_sticker_button_text", "互动");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
