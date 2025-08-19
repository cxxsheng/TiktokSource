package X;

import android.text.TextUtils;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HO4, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HO4 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JvmStatic
    public static final int LIZIZ(String str) {
        if (!TextUtils.isEmpty(str) && str != null) {
            switch (str.hashCode()) {
                case -2116720984:
                    if (str.equals("kakao_talk")) {
                        return 16;
                    }
                    break;
                case -1837180097:
                    if (str.equals("whatsapp_status")) {
                        return 31;
                    }
                    break;
                case -1436108013:
                    if (str.equals("messenger")) {
                        return 13;
                    }
                    break;
                case -1374807695:
                    if (str.equals("naver_blog")) {
                        return 24;
                    }
                    break;
                case -1374788756:
                    if (str.equals("naver_cafe")) {
                        return 23;
                    }
                    break;
                case -1322993519:
                    if (str.equals("chat_merge")) {
                        return 112;
                    }
                    break;
                case -1295234920:
                    if (str.equals("snapchat_story")) {
                        return 19;
                    }
                    break;
                case -1194195335:
                    if (str.equals("kakao_story")) {
                        return 17;
                    }
                    break;
                case -1134307907:
                    if (str.equals("toutiao")) {
                        return 6;
                    }
                    break;
                case -929929834:
                    if (!str.equals("weixin_moments")) {
                        return -1;
                    }
                    return 2;
                case -916346253:
                    if (str.equals("twitter")) {
                        return 9;
                    }
                    break;
                case -816556504:
                    if (str.equals("instagram_story")) {
                        return 11;
                    }
                    break;
                case -791575966:
                    if (str.equals("weixin")) {
                        return 1;
                    }
                    break;
                case 3616:
                    if (str.equals("qq")) {
                        return 5;
                    }
                    break;
                case 3765:
                    if (str.equals("vk")) {
                        return 29;
                    }
                    break;
                case 114009:
                    if (str.equals("sms")) {
                        return 21;
                    }
                    break;
                case 3016245:
                    if (str.equals("band")) {
                        return 22;
                    }
                    break;
                case 3321844:
                    if (str.equals("line")) {
                        return 15;
                    }
                    break;
                case 3357525:
                    if (str.equals("more")) {
                        return 20;
                    }
                    break;
                case 3731178:
                    if (str.equals("zalo")) {
                        return 30;
                    }
                    break;
                case 28903346:
                    if (str.equals("instagram")) {
                        return 10;
                    }
                    break;
                case 96619420:
                    if (str.equals("email")) {
                        return 25;
                    }
                    break;
                case 108102557:
                    if (str.equals("qzone")) {
                        return 4;
                    }
                    break;
                case 112200956:
                    if (str.equals("viber")) {
                        return 26;
                    }
                    break;
                case 113011944:
                    if (str.equals("weibo")) {
                        return 3;
                    }
                    break;
                case 497130182:
                    if (str.equals("facebook")) {
                        return 8;
                    }
                    break;
                case 1355475581:
                    if (!str.equals("weixin_moment")) {
                        return -1;
                    }
                    return 2;
                case 1934780818:
                    if (str.equals("whatsapp")) {
                        return 12;
                    }
                    break;
            }
        }
        return -1;
    }

    @JvmStatic
    public static final boolean LIZ(String str, Map<String, ? extends List<String>> map) {
        String str2;
        List<String> list;
        List<String> list2;
        if (!Intrinsics.areEqual(str, "qr_code")) {
            return false;
        }
        String str3 = null;
        if (map != null && (list2 = map.get("qrcode_alert_platform")) != null) {
            str2 = list2.get(0);
        } else {
            str2 = null;
        }
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        if (map != null && (list = map.get("code")) != null) {
            str3 = list.get(0);
        }
        if (!TextUtils.equals(str3, "0")) {
            return false;
        }
        return true;
    }
}
