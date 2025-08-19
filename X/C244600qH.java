package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("comment_empty_page_text")
/* renamed from: X.00qH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C244600qH {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("comment_empty_page_text", "平等表达，友善交流");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
