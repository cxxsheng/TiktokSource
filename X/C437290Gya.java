package X;

import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

/* renamed from: X.0Gya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C437290Gya {
    public static long LIZ(String str) throws ParseException {
        Logger.debug();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        long time = 0;
        try {
            Date date = simpleDateFormat.parse(str);
            if (date != null) {
                time = date.getTime();
                return time;
            }
        } catch (ParseException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.uti.NetworklibUtils", "parseUTCTimeToLocal", "java/text/ParseException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return time;
    }

    public static boolean LIZJ(String str, List<Long> list) throws ParseException {
        if (TextUtils.isEmpty(str) || !str.contains(Constants.WAVE_SEPARATOR)) {
            return false;
        }
        String[] strArrSplit = str.split(Constants.WAVE_SEPARATOR);
        if (strArrSplit.length == 2 && !TextUtils.isEmpty(strArrSplit[0]) && !TextUtils.isEmpty(strArrSplit[1])) {
            long jLIZ = LIZ(strArrSplit[0]);
            long jLIZ2 = LIZ(strArrSplit[1]);
            if (jLIZ > 0 && jLIZ2 > 0 && jLIZ < jLIZ2) {
                list.add(Long.valueOf(jLIZ));
                list.add(Long.valueOf(jLIZ2));
                return true;
            }
        }
        return false;
    }

    public static boolean LIZIZ(String str, String str2, List list) {
        String[] strArrSplit;
        String[] strArrSplit2;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty("=") || (strArrSplit = str.split(str2)) == null) {
            return false;
        }
        for (int i = 0; i < strArrSplit.length; i++) {
            if (!TextUtils.isEmpty(strArrSplit[i]) && (strArrSplit2 = strArrSplit[i].trim().split("=")) != null && strArrSplit2.length == 2 && !TextUtils.isEmpty(strArrSplit2[0]) && !TextUtils.isEmpty(strArrSplit2[1])) {
                ((ArrayList) list).add(new Pair(strArrSplit2[0].trim(), strArrSplit2[1].trim()));
            }
        }
        if (((ArrayList) list).size() == 0) {
            return false;
        }
        return true;
    }
}
