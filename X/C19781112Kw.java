package X;

import O.O;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.EnvDetectWindow;
import java.math.BigDecimal;
import java.text.DecimalFormat;

/* renamed from: X.12Kw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19781112Kw {
    public static final /* synthetic */ int LIZ = 0;

    public static double LIZIZ(double d, int i) {
        try {
            return new BigDecimal(d).setScale(i, 4).doubleValue();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.uti.num7", "fordec22", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("NumberFormat", O.C("formatDecimals exception ", th.getMessage()));
            return 0.0d;
        }
    }

    public static String LIZ(Long l, boolean z) {
        boolean z2;
        String str;
        String str2;
        String str3 = "";
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(jLongValue);
                if (z) {
                    str3 = " ";
                }
                sb.append(str3);
                return StringBuilderCache.release(sb);
            }
            if (ImSdkSlowDbOpCostLimitSettings.DEFAULT <= jLongValue && jLongValue < 100000000) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (jLongValue / 10000 >= 1000) {
                    int iCeil = (int) Math.ceil(jLongValue / 10000);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(iCeil);
                    if (z) {
                        str2 = " 万";
                    } else {
                        str2 = "万";
                    }
                    sb2.append(str2);
                    return StringBuilderCache.release(sb2);
                }
                DecimalFormat decimalFormat = new DecimalFormat();
                decimalFormat.setMaximumFractionDigits(1);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(decimalFormat.format(jLongValue / 10000));
                if (z) {
                    str3 = " ";
                }
                sb3.append(str3);
                sb3.append((char) 19975);
                return StringBuilderCache.release(sb3);
            }
            if (jLongValue >= 100000000) {
                if (jLongValue / EnvDetectWindow.WINDOW_MASK >= 1000) {
                    int iCeil2 = (int) Math.ceil(jLongValue / EnvDetectWindow.WINDOW_MASK);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(iCeil2);
                    if (z) {
                        str = " 亿";
                    } else {
                        str = "亿";
                    }
                    sb4.append(str);
                    return StringBuilderCache.release(sb4);
                }
                DecimalFormat decimalFormat2 = new DecimalFormat();
                decimalFormat2.setMaximumFractionDigits(1);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(decimalFormat2.format(jLongValue / EnvDetectWindow.WINDOW_MASK));
                if (z) {
                    str3 = " ";
                }
                sb5.append(str3);
                sb5.append((char) 20159);
                return StringBuilderCache.release(sb5);
            }
        }
        return "";
    }
}
