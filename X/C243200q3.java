package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("douyin_dou_plus_xiaodian_schema")
/* renamed from: X.00q3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C243200q3 {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("douyin_dou_plus_xiaodian_schema", "https://aweme.snssdk.com/falcon/douyin_falcon/douplus_ecommerce/order_list?from=navigation_panel&shop_source=douyin&shop_sub_source=origin_entrance&shop_medium=douapp_more_hot&hide_nav_bar=1&hide_status_bar=0&status_bar_color=ffffff&status_bar_style_type=0&loading_bgcolor=ffffff&utm_source=qianchuan-origin-entrance&utm_medium=douyin&utm_campaign=dou-app-more-hot");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
