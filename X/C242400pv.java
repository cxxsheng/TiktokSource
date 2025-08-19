package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("playlet_payment_user_notice")
/* renamed from: X.00pv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C242400pv {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("playlet_payment_user_notice", "sslocal://webcast_webview?open_animate=0&height_percent=100&url=https%3A%2F%2Flf9-cdn-tos.draftstatic.com%2Fobj%2Fies-hotsoon-draft%2Flive%2Fdouyin_entertainment_payment.html%3F%3D%26rights%3D%255B%2522%25E5%258F%25AF%25E9%2587%258D%25E5%25A4%258D%25E8%25A7%2582%25E7%259C%258B%2522%252C%2522%25E4%25B8%258D%25E5%258F%25AF%25E9%2580%2580%25E6%25AC%25BE%2522%255D%26category%3D4%26has_free_ticket%3D%26geo_ban%3D&type=popup&gravity=bottom");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
