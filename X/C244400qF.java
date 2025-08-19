package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("familiar_preload_tip_text")
/* renamed from: X.00qF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C244400qF {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("familiar_preload_tip_text", "已加载最新作品");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
