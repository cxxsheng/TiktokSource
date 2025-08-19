package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("trends_page_capcut_download_url")
/* renamed from: X.00pc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C240500pc {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("trends_page_capcut_download_url", "https://ugurl.cn/dS5fm");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
