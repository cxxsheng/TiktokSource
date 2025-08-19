package X;

import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.ReadableMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Sr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19546611Sr {
    public static Integer LIZ(String str) {
        boolean z;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        Integer numValueOf = null;
        if (z) {
            return null;
        }
        try {
            if (str.length() == 9) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#" + ((Object) str.subSequence(7, 9)) + ((Object) str.subSequence(1, 7)));
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            }
            numValueOf = Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            return numValueOf;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.dow4.DownloadBeans", "gdowcol", "java/lang/Exception", ProfileManager.VERSION);
            return numValueOf;
        }
    }

    public static C19603711g8 LIZLLL(ReadableMap readableMap) {
        if (readableMap != null) {
            try {
                String string = readableMap.getString("text", "");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                int i = readableMap.getInt("textSize", 15);
                int i2 = readableMap.getInt("textSizeUnit", 2);
                int i3 = readableMap.getInt("textFontWeight", 0);
                Integer numLIZ = LIZ(readableMap.getString("textColor", ""));
                int i4 = readableMap.getInt("leftMargin", 0);
                int i5 = readableMap.getInt("rightMargin", 0);
                int i6 = readableMap.getInt("topMargin", 0);
                int i7 = readableMap.getInt("bottomMargin", 0);
                if (string.length() > 0 && i != 0) {
                    return new C19603711g8(string, i, i2, i3, numLIZ, UtilityKotlinExtentionsKt.LIZJ(i4), UtilityKotlinExtentionsKt.LIZJ(i5), UtilityKotlinExtentionsKt.LIZJ(i6), UtilityKotlinExtentionsKt.LIZJ(i7));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.dow4.DownloadBeans", "parseDownloadText", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return null;
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        return null;
    }

    public static C11TW LIZJ(ReadableMap readableMap) {
        int iLIZJ;
        int iLIZJ2;
        if (readableMap != null) {
            try {
                String string = readableMap.getString("icon", "");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                int i = readableMap.getInt("width", 18);
                int i2 = readableMap.getInt("height", 18);
                int i3 = readableMap.getInt("rightMargin", 0);
                int i4 = readableMap.getInt("leftMargin", 0);
                int i5 = readableMap.getInt("topMargin", 0);
                int i6 = readableMap.getInt("bottomMargin", 0);
                int i7 = readableMap.getInt("adaptBigFont", 1);
                if (string.length() > 0 && i != 0 && i2 != 0) {
                    if (i7 == 1) {
                        iLIZJ = UtilityKotlinExtentionsKt.LJ(i);
                    } else {
                        iLIZJ = UtilityKotlinExtentionsKt.LIZJ(i);
                    }
                    if (i7 == 1) {
                        iLIZJ2 = UtilityKotlinExtentionsKt.LJ(i2);
                    } else {
                        iLIZJ2 = UtilityKotlinExtentionsKt.LIZJ(i2);
                    }
                    return new C11TW(string, iLIZJ, iLIZJ2, UtilityKotlinExtentionsKt.LIZJ(i3), UtilityKotlinExtentionsKt.LIZJ(i4), UtilityKotlinExtentionsKt.LIZJ(i5), UtilityKotlinExtentionsKt.LIZJ(i6));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.dow4.DownloadBeans", "parseDownloadIcon", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return null;
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        return null;
    }

    public static C11TV LIZIZ(String name, ReadableMap data) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            ReadableMap map = data.getMap(name);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parseDownloadButtonInfo: ");
            sb.append(name);
            sb.append(" \n ");
            sb.append(map);
            GameCPLogger.LIZJ("LynxDownload", StringBuilderCache.release(sb));
            if (map != null) {
                C19603711g8 c19603711g8LIZLLL = LIZLLL(map.getMap("mainText"));
                C19603711g8 c19603711g8LIZLLL2 = LIZLLL(map.getMap("subText"));
                C11TW c11twLIZJ = LIZJ(map.getMap("mainTextPrefixIcon"));
                Integer numLIZ = LIZ(map.getString("backgroundColor", ""));
                if (map.isNull("backgroundRadius")) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(map.getInt("backgroundRadius", 4));
                }
                Integer numLIZ2 = LIZ(map.getString("progressBackgroundColor", ""));
                Integer numLIZ3 = LIZ(map.getString("progressColor", ""));
                if (map.isNull("progressRadius")) {
                    numValueOf2 = null;
                } else {
                    numValueOf2 = Integer.valueOf(map.getInt("progressRadius", 4));
                }
                if (numValueOf != null) {
                    numValueOf3 = Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ(numValueOf.intValue()));
                } else {
                    numValueOf3 = null;
                }
                if (numValueOf2 == null) {
                    numValueOf4 = null;
                } else {
                    numValueOf4 = Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ(numValueOf2.intValue()));
                }
                return new C11TV(name, c19603711g8LIZLLL, c19603711g8LIZLLL2, c11twLIZJ, numLIZ, numValueOf3, numLIZ2, numLIZ3, numValueOf4);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.dow4.DownloadBeans", "parseDownloadButtonInfo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }
}
