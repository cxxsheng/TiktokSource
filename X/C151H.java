package X;

import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogSettingsManager;

/* renamed from: X.151H, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C151H {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(ILuckyDogCommonSettingsService.Channel channel, String str) {
        String staticSettings;
        LuckyDogLocalSettings localSettings;
        switch (str.hashCode()) {
            case -1049376625:
                if (str.equals("needle")) {
                    return 2;
                }
                return 0;
            case -412512784:
                if (!str.equals("hot_start")) {
                    return 0;
                }
                return 5;
            case -408413369:
                if (!str.equals("cold_start")) {
                    return 0;
                }
                int i = AnonymousClass1512.LIZ[channel.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3 && (localSettings = LuckyDogSettingsManager.getLocalSettings()) != null) {
                            staticSettings = localSettings.getPollSettings();
                        } else {
                            return 1;
                        }
                    } else {
                        LuckyDogLocalSettings localSettings2 = LuckyDogSettingsManager.getLocalSettings();
                        if (localSettings2 != null) {
                            staticSettings = localSettings2.getDynamicSettings();
                        } else {
                            return 1;
                        }
                    }
                } else {
                    LuckyDogLocalSettings localSettings3 = LuckyDogSettingsManager.getLocalSettings();
                    if (localSettings3 != null) {
                        staticSettings = localSettings3.getStaticSettings();
                    } else {
                        return 1;
                    }
                }
                if (staticSettings != null && staticSettings.length() != 0) {
                    return 3;
                }
                return 1;
            case -397904957:
                if (!str.equals("polling")) {
                    return 0;
                }
                return 4;
            case 3452698:
                if (str.equals("push")) {
                    return 2;
                }
                return 0;
            case 964892555:
                if (!str.equals("domain_change")) {
                    return 0;
                }
                return 6;
            default:
                return 0;
        }
    }
}
