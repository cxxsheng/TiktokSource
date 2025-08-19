package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("feed_follow_button_dislike_text")
/* renamed from: X.00zg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C302900zg {
    public static String LIZ() {
        String stringValue = SettingsManager.getInstance().getStringValue("feed_follow_button_dislike_text", "");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }
}
