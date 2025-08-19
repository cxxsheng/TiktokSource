package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("main_nearby_search_type")
/* renamed from: X.00pg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C240900pg {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("main_nearby_search_type", "homepage_fresh_2");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
