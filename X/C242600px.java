package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("playlet_internal_recommend_schema")
/* renamed from: X.00px, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C242600px {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("playlet_internal_recommend_schema", "sslocal://annie_redirect?entry=playlet_internal_recommend");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
