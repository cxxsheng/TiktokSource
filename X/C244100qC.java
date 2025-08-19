package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("series_bar_lynx_schema")
/* renamed from: X.00qC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C244100qC {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("series_bar_lynx_schema", "");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
