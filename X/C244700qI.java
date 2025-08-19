package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("pc_entrance_dialog_height_percent")
/* renamed from: X.00qI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C244700qI {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("pc_entrance_dialog_height_percent", "78");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
