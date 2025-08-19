package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdEggData;
import com.ss.android.ugc.aweme.commercialize.setting.SearchAdEcommerceGetRitByLogExtra;
import com.ss.android.ugc.aweme.commercialize.setting.SearchAdMonitorSetting;
import com.ss.android.ugc.aweme.commercialize.utils.AdEventUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.wechat.WeChatMiniAppInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YOZ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YOZ {
    public static final C0YOZ LIZ = new C0YOZ();
    public static String LIZIZ;

    public static int LIZ(AwemeRawAd awemeRawAd) {
        if (awemeRawAd == null) {
            return -1;
        }
        int i = awemeRawAd.pricingType;
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        if (awemeRawAd.getSystemOrigin() != 1) {
            return 1;
        }
        return 3;
    }

    public static void LJFF(SearchAdEggData eggData) {
        C21403318ii c21403318ii;
        Intrinsics.checkNotNullParameter(eggData, "eggData");
        String creativeId = eggData.getCreativeId();
        if (creativeId != null) {
            C21403318ii c21403318ii2 = new C21403318ii(40020, 2, "search_ad", "1003", -1, 0, null, null, null, 0, 0, 0, false, 0, false, 67108800);
            Map<String, C21403318ii> map = C21403418ij.LIZ;
            map.put(creativeId, c21403318ii2);
            String creativeId2 = eggData.getCreativeId();
            if (creativeId2 != null && (c21403318ii = (C21403318ii) ((LinkedHashMap) map).get(creativeId2)) != null) {
                C18TE c18teLIZ = C18TC.LIZ(new C18TD("result_ad", "receive", creativeId2, eggData.getLogExtra(), "0"));
                c18teLIZ.LIZIZ = Integer.valueOf(c21403318ii.LIZ);
                c18teLIZ.LIZJ = Integer.valueOf(c21403318ii.LIZIZ);
                c18teLIZ.LIZLLL = c21403318ii.LIZJ;
                c18teLIZ.LJ = c21403318ii.LIZLLL;
                c18teLIZ.LIZ();
            }
        }
    }

    public static void LIZJ(AwemeRawAd awemeRawAd) {
        C21403318ii c21403318ii;
        String string;
        String string2;
        String creativeIdStr = awemeRawAd.getCreativeIdStr();
        if (creativeIdStr == null || (c21403318ii = (C21403318ii) ((LinkedHashMap) C21403418ij.LIZ).get(creativeIdStr)) == null) {
            return;
        }
        Long creativeId = awemeRawAd.getCreativeId();
        String str = "";
        if (creativeId == null || (string = creativeId.toString()) == null) {
            string = "";
        }
        String logExtra = awemeRawAd.getLogExtra();
        Long groupId = awemeRawAd.getGroupId();
        if (groupId == null || (string2 = groupId.toString()) == null) {
            string2 = "";
        }
        C18TD c18td = new C18TD("result_ad", "receive", string, logExtra, string2);
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("rit", Integer.valueOf(awemeRawAd.getRit()));
        String str2 = c21403318ii.LJIJ;
        if (str2 == null) {
            str2 = "";
        }
        pairArr[1] = TuplesKt.to("card_name", str2);
        String str3 = LIZIZ;
        if (str3 != null) {
            str = str3;
        }
        pairArr[2] = TuplesKt.to("search_source", str);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        int i = c21403318ii.LJJIFFI;
        if (i != -1) {
            mapMutableMapOf.put("show_pos", Integer.valueOf(i));
        }
        C18TE c18teLIZ = C18TC.LIZ(c18td);
        c18teLIZ.LIZIZ = Integer.valueOf(c21403318ii.LIZ);
        c18teLIZ.LIZJ = Integer.valueOf(c21403318ii.LIZIZ);
        c18teLIZ.LIZLLL = c21403318ii.LIZJ;
        c18teLIZ.LJ = c21403318ii.LIZLLL;
        c18teLIZ.LJIIL.LIZ(mapMutableMapOf);
        c18teLIZ.LIZ();
    }

    public static void LJIIIIZZ(Aweme aweme, C21403318ii c21403318ii) {
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) != null) {
            Map<String, C21403318ii> map = C21403418ij.LIZ;
            C21403318ii c21403318ii2 = (C21403318ii) ((LinkedHashMap) map).get(creativeIdStr);
            if (c21403318ii2 == null) {
                c21403318ii2 = new C21403318ii(0, 0, null, null, 0, 0, null, null, null, 0, 0, 0, false, 0, false, 67108863);
            }
            map.put(creativeIdStr, c21403318ii2);
            LJI(aweme, c21403318ii, c21403318ii2);
        }
    }

    public static void LJ(int i, AwemeRawAd awemeRawAd) {
        Integer numValueOf;
        int rit = i;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        if (TextUtils.isEmpty(awemeRawAd.getCreativeIdStr())) {
            return;
        }
        String creativeIdStr = awemeRawAd.getCreativeIdStr();
        if (creativeIdStr != null) {
            int iLIZ = LIZ(awemeRawAd);
            String strValueOf = String.valueOf(awemeRawAd.getAdStyleType());
            if (((Boolean) SearchAdEcommerceGetRitByLogExtra.LIZ.getValue()).booleanValue() && awemeRawAd.getRit() > 0) {
                rit = awemeRawAd.getRit();
            }
            C21403318ii c21403318ii = new C21403318ii(rit, iLIZ, "search_ad", strValueOf, -1, 0, null, null, null, 0, 0, 0, false, 0, false, 67108800);
            WeChatMiniAppInfo weChatMiniAppInfo = awemeRawAd.getWeChatMiniAppInfo();
            if (weChatMiniAppInfo == null || weChatMiniAppInfo.getWcSkipType() != 0) {
                WeChatMiniAppInfo weChatMiniAppInfo2 = awemeRawAd.getWeChatMiniAppInfo();
                if (weChatMiniAppInfo2 != null) {
                    numValueOf = Integer.valueOf(weChatMiniAppInfo2.getWcSkipType());
                } else {
                    numValueOf = null;
                }
                c21403318ii.LJIIL = numValueOf;
            }
            C21403418ij.LIZ.put(creativeIdStr, c21403318ii);
        }
        LIZJ(awemeRawAd);
    }

    public static void LJII(Aweme aweme, C21403318ii c21403318ii) {
        String creativeIdStr;
        Integer numValueOf;
        WeChatMiniAppInfo weChatMiniAppInfo;
        WeChatMiniAppInfo weChatMiniAppInfo2;
        WeChatMiniAppInfo weChatMiniAppInfo3;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) != null) {
            Map<String, C21403318ii> map = C21403418ij.LIZ;
            C21403318ii c21403318ii2 = (C21403318ii) ((LinkedHashMap) map).get(creativeIdStr);
            if (c21403318ii2 == null) {
                c21403318ii2 = new C21403318ii(0, 0, null, null, 0, 0, null, null, null, 0, 0, 0, false, 0, false, 67108863);
            }
            map.put(creativeIdStr, c21403318ii2);
            c21403318ii2.LJI = c21403318ii.LJI;
            c21403318ii2.LJII = c21403318ii.LJII;
            c21403318ii2.LJIIIIZZ = c21403318ii.LJIIIIZZ;
            LJI(aweme, c21403318ii, c21403318ii2);
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null && (weChatMiniAppInfo3 = awemeRawAdLIZIZ2.getWeChatMiniAppInfo()) != null) {
                c21403318ii2.LJIIL = Integer.valueOf(Integer.valueOf(weChatMiniAppInfo3.getWcSkipType()).intValue());
            }
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ3 != null && (weChatMiniAppInfo2 = awemeRawAdLIZIZ3.getWeChatMiniAppInfo()) != null && weChatMiniAppInfo2.getWcSkipType() == 0) {
                return;
            }
            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ4 != null && (weChatMiniAppInfo = awemeRawAdLIZIZ4.getWeChatMiniAppInfo()) != null) {
                numValueOf = Integer.valueOf(weChatMiniAppInfo.getWcSkipType());
            } else {
                numValueOf = null;
            }
            c21403318ii2.LJIIL = numValueOf;
        }
    }

    public static void LJI(Aweme aweme, C21403318ii c21403318ii, C21403318ii c21403318ii2) {
        int rit;
        AwemeRawAd awemeRawAdLIZIZ;
        if (SearchAdMonitorSetting.INSTANCE.isOpen()) {
            c21403318ii2.LIZIZ = c21403318ii.LIZIZ;
            c21403318ii2.LJIIZILJ = c21403318ii.LJIIZILJ;
            c21403318ii2.LJIJ = c21403318ii.LJIJ;
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                rit = awemeRawAdLIZIZ.getRit();
            } else {
                rit = 40016;
            }
            c21403318ii2.LIZ = rit;
            int searchPosition = -1;
            if (aweme != null) {
                if (aweme.getSearchPosition() != -1) {
                    searchPosition = aweme.getSearchPosition();
                } else {
                    return;
                }
            }
            c21403318ii2.LJJIFFI = searchPosition;
        }
    }

    public final void LIZLLL(AwemeRawAd awemeRawAd, int i, Integer num, Integer num2) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        if (TextUtils.isEmpty(awemeRawAd.getCreativeIdStr())) {
            return;
        }
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = -1;
        }
        LIZIZ(this, awemeRawAd, num, 0, i, null, iIntValue, 20);
        LIZJ(awemeRawAd);
    }

    public static void LIZIZ(C0YOZ c0yoz, AwemeRawAd awemeRawAd, Integer num, int i, int i2, String str, int i3, int i4) {
        String strValueOf;
        boolean z;
        String strRelease = str;
        int i5 = i2;
        int rit = i;
        Integer numValueOf = null;
        if ((i4 & 2) != 0) {
            num = null;
        }
        if ((i4 & 4) != 0) {
            rit = 40016;
        }
        int i6 = -1;
        if ((i4 & 8) != 0) {
            i5 = -1;
        }
        if ((i4 & 16) != 0) {
            strRelease = "";
        }
        if ((i4 & 32) == 0) {
            i6 = i3;
        }
        c0yoz.getClass();
        String creativeIdStr = awemeRawAd.getCreativeIdStr();
        if (creativeIdStr != null) {
            int iLIZ = LIZ(awemeRawAd);
            if (num == null || (strValueOf = num.toString()) == null) {
                strValueOf = String.valueOf(awemeRawAd.getAdStyleType());
            }
            if (((Boolean) SearchAdEcommerceGetRitByLogExtra.LIZ.getValue()).booleanValue() && awemeRawAd.getRit() > 0) {
                rit = awemeRawAd.getRit();
            }
            C21403318ii c21403318ii = new C21403318ii(rit, iLIZ, "search_ad", strValueOf, -1, 0, null, null, null, 0, 0, 0, false, 0, false, 67108800);
            c21403318ii.LJJIFFI = i6;
            WeChatMiniAppInfo weChatMiniAppInfo = awemeRawAd.getWeChatMiniAppInfo();
            if (weChatMiniAppInfo == null || weChatMiniAppInfo.getWcSkipType() != 0) {
                WeChatMiniAppInfo weChatMiniAppInfo2 = awemeRawAd.getWeChatMiniAppInfo();
                if (weChatMiniAppInfo2 != null) {
                    numValueOf = Integer.valueOf(weChatMiniAppInfo2.getWcSkipType());
                }
                c21403318ii.LJIIL = numValueOf;
            }
            if (i5 >= 0) {
                c21403318ii.LJIIZILJ = i5;
                if (strRelease == null || strRelease.length() == 0) {
                    AdEventUtil adEventUtil = AdEventUtil.INSTANCE;
                    if (i5 != 999 && i5 != 14) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String strLIZ = adEventUtil.LIZ(awemeRawAd, z);
                    if (strLIZ.length() == 0 && ((awemeRawAd.getOutFlowButtonStyle() == 2 || awemeRawAd.getOutFlowButtonStyle() == 1) && awemeRawAd.getNativeAnchorInfo() == null)) {
                        strLIZ = "native_default";
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("3|");
                    sb.append(i5);
                    sb.append('|');
                    sb.append(strLIZ);
                    strRelease = StringBuilderCache.release(sb);
                }
                c21403318ii.LJIJ = strRelease;
            }
            C21403418ij.LIZ.put(creativeIdStr, c21403318ii);
        }
    }
}
