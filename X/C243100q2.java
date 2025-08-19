package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("pay_settings_schema")
/* renamed from: X.00q2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C243100q2 {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("pay_settings_schema", "sslocal://webcast_lynxview/?page_name=paymng-combine&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Ffe_lynx_ttpay%2Frouter%2Ftemplate.js&hide_loading=1&show_error=1&trans_status_bar=1&type=fullscreen&hide_nav_bar=1&merchant_id=800010000160013&app_id=NA202008272032554177543173&initialProps=%5B%22storage.cj_initial%22%5D&support_exchange_theme=1&tea_source=awe_usercenter_setting");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
