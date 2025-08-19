package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("personal_auth_schema_settings")
/* renamed from: X.00q0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C242900q0 {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("personal_auth_schema_settings", "https://fe.amemv.com/falcon/douyin_falcon/certification/personalApplyEnter/index.html?enter_from=");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
