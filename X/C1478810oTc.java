package X;

import android.content.Context;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.ICustomToast;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0oTc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1478810oTc {
    public static final String LJ(long j) {
        return LIZLLL(j, "万");
    }

    public static void LIZ(Context context, int i) {
        if (context == null) {
            return;
        }
        LIZIZ(context, context.getString(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(Context context, String str) {
        if (context != 0 && !StringUtils.isEmpty(str)) {
            if (context instanceof ICustomToast) {
                ((ICustomToast) context).showCustomToast(str);
                return;
            }
            try {
                Toast toastMakeText = Toast.makeText(context, str, 0);
                if (toastMakeText == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.uik.uti.IESUIUtils", "dis1toa", "java/lang/Exception", ProfileManager.VERSION);
                Logger.throwException(e);
            }
        }
    }

    public static final String LIZLLL(long j, String str) {
        if (j > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            String str2 = String.format("%.1f", Double.valueOf((j * 1.0d) / 10000.0d));
            if ('0' == str2.charAt(str2.length() - 1)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2.substring(0, str2.length() - 2));
                sb.append(str);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append(str);
            return StringBuilderCache.release(sb2);
        }
        return String.valueOf(j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(Context context, String str, long j) {
        if (context != 0 && !StringUtils.isEmpty(str)) {
            if (context instanceof InterfaceC1478820oTd) {
                ((InterfaceC1478820oTd) context).LIZ();
                return;
            }
            try {
                Toast toastMakeText = Toast.makeText(context, str, 0);
                if (toastMakeText == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.uik.uti.IESUIUtils", "dis1toa", "java/lang/Exception", ProfileManager.VERSION);
                Logger.throwException(e);
            }
        }
    }
}
