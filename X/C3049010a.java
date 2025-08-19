package X;

import android.text.TextUtils;
import com.bytedance.ies.abmock.SettingsManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.010a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3049010a {
    @JvmStatic
    public static final String LIZ() {
        String stringValue = SettingsManager.getInstance().getStringValue("aweme_detail_feed_browse_record_tab_count_zero_hint", "暂无浏览者");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        if (TextUtils.isEmpty(stringValue)) {
            return "暂无浏览者";
        }
        return stringValue;
    }
}
