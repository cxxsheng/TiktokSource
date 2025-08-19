package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("pad_playlet_triple_section_header")
/* renamed from: X.00pu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C242300pu {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("pad_playlet_triple_section_header", "精彩推荐");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
