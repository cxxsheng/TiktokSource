package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("familiar_feed_tolerate_toast")
/* renamed from: X.00q9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C243800q9 {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("familiar_feed_tolerate_toast", "内容加载失败，请稍后重试");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
