package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("search_visual_pucture_detail_schema")
/* renamed from: X.00pz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C242800pz {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("search_visual_pucture_detail_schema", "aweme://lynxview/?channel=morphling_high&bundle=aweme_visual_image_card/index/template.js&group=morphling_high&dynamic=1&hide_status_bar=0&hide_nav_bar=1&status_bar_color=f3f4f6");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
