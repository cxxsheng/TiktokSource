package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("clean_following_sub_title_settings")
/* renamed from: X.00pn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C241600pn {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("clean_following_sub_title_settings", "这里是近期与你互动最少的用户，互动少的原因可能包括Ta的账号已失效、你对Ta的作品不再感兴趣等。");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
