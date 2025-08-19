package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("hotspot_push_datasource_path_ab")
/* renamed from: X.00pq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C241900pq {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("hotspot_push_datasource_path_ab", "/aweme/v1/hotspot/aladdin/item/list/");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
