package X;

import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.setting.SearchAdMonitorSetting;
import com.ss.android.ugc.aweme.commercialize.utils.AdEventUtil;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0YOQ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YOQ {
    public static void LIZLLL(String str, AwemeRawAd awemeRawAd, int i) {
        boolean z;
        if ((i & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ("preload_start", str, awemeRawAd, null, null, null, null, z, 64);
    }

    public static void LIZ(String str, AwemeRawAd awemeRawAd, Integer num, int i) {
        boolean z;
        Integer num2 = num;
        if ((i & 4) != 0) {
            num2 = null;
        }
        if ((i & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ("data_received", str, awemeRawAd, null, null, num2, null, z, 64);
        LIZIZ("search_data_received", str, awemeRawAd, null, null, num2, null, z, 64);
    }

    public static void LIZJ(String str, AwemeRawAd awemeRawAd, int i, String str2, int i2) {
        boolean z;
        String str3 = str2;
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        if ((i2 & 32) != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ("preload_result", str, awemeRawAd, Integer.valueOf(i), str3, null, null, z, 64);
    }

    public static void LJ(String str, AwemeRawAd awemeRawAd, int i, String str2, int i2) {
        boolean z;
        String str3 = str2;
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        if ((i2 & 32) != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ("show_result", str, awemeRawAd, Integer.valueOf(i), str3, null, null, z, 64);
    }

    public static void LIZIZ(String str, String str2, AwemeRawAd awemeRawAd, Integer num, String str3, Integer num2, Map map, boolean z, int i) {
        String string;
        int i2;
        String creativeIdStr;
        C21403318ii c21403318ii;
        Integer num3 = num2;
        String str4 = str3;
        Integer num4 = num;
        Map map2 = null;
        if ((i & 8) != 0) {
            num4 = null;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) != 0) {
            num3 = null;
        }
        if ((i & 64) == 0) {
            map2 = map;
        }
        if ((i & 128) != 0) {
            z = true;
        }
        if (str2 != null && str2.length() != 0 && awemeRawAd != null) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) C21403418ij.LIZ;
            C21403318ii c21403318ii2 = (C21403318ii) linkedHashMap.get(awemeRawAd.getCreativeIdStr());
            IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
            String creativeIdStr2 = awemeRawAd.getCreativeIdStr();
            if (creativeIdStr2 == null) {
                creativeIdStr2 = "0";
            }
            String logExtra = awemeRawAd.getLogExtra();
            Long groupId = awemeRawAd.getGroupId();
            String str5 = "";
            if (groupId == null || (string = groupId.toString()) == null) {
                string = "";
            }
            C19818112Zc c19818112ZcLIZ = iAdLogServiceLIZIZ.LIZ("result_ad", str, creativeIdStr2, logExtra, string, null);
            c19818112ZcLIZ.LIZLLL("search_lynx", "refer");
            c19818112ZcLIZ.LIZJ(Integer.valueOf(awemeRawAd.getAdStyleType()), "type");
            c19818112ZcLIZ.LIZJ(str2, "schema");
            c19818112ZcLIZ.LIZJ(num4, "result");
            c19818112ZcLIZ.LIZJ(str4, MiPushCommandMessage.KEY_REASON);
            c19818112ZcLIZ.LIZJ(num3, "order");
            if (c21403318ii2 != null) {
                i2 = c21403318ii2.LJJIFFI;
            } else {
                i2 = -1;
            }
            c19818112ZcLIZ.LIZJ(Integer.valueOf(i2), "show_pos");
            c19818112ZcLIZ.LIZ(map2);
            c19818112ZcLIZ.LIZJ(C0YOZ.LIZIZ, "search_source");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (SearchAdMonitorSetting.INSTANCE.isOpen() && (creativeIdStr = awemeRawAd.getCreativeIdStr()) != null && (c21403318ii = (C21403318ii) linkedHashMap.get(creativeIdStr)) != null) {
                linkedHashMap2.put("pricing_type", Integer.valueOf(c21403318ii.LIZIZ));
                Object displayType = awemeRawAd.getDisplayType();
                if (displayType == null) {
                    displayType = "";
                }
                linkedHashMap2.put("display_type", displayType);
                linkedHashMap2.put("ad_style_type", Integer.valueOf(awemeRawAd.getAdStyleType()));
                linkedHashMap2.put("rit", Integer.valueOf(c21403318ii.LIZ));
                String cardName = c21403318ii.LJIJ;
                if (!z) {
                    if (StringExtKt.isNotNullOrEmpty(str2)) {
                        cardName = AdEventUtil.INSTANCE.getCardName(3, Integer.valueOf(c21403318ii.LJIIZILJ), str2, false);
                    } else {
                        cardName = AdEventUtil.INSTANCE.getCardName(3, Integer.valueOf(c21403318ii.LJIIZILJ), awemeRawAd, false);
                    }
                }
                if (cardName != null) {
                    str5 = cardName;
                }
                linkedHashMap2.put("card_name", str5);
            }
            c19818112ZcLIZ.LIZ(linkedHashMap2);
            c19818112ZcLIZ.LJIIIZ();
        }
    }
}
