package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("storyV2_tab_not_friend_footer_hint")
/* renamed from: X.0m2s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385350m2s {
    public static String LIZ() {
        String stringValue = SettingsManager.getInstance().getStringValue("storyV2_tab_not_friend_footer_hint", "非朋友最多查看 3 条{social_brand}封面");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return BrandService.INSTANCE.getString(stringValue);
    }
}
