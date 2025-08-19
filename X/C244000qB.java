package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("user_fill_pinyin_version")
/* renamed from: X.00qB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C244000qB {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("user_fill_pinyin_version", ProfileManager.VERSION);
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
