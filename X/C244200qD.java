package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("flow_feed_entrance_icon")
/* renamed from: X.00qD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C244200qD {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("flow_feed_entrance_icon", "");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
