package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.util.DateUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Date;

/* renamed from: X.0ive, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1265550ive {
    public C1266400ix1 LIZ;
    public long LIZIZ;
    public int LIZJ;

    public static String LIZIZ(String str) throws NumberFormatException {
        String[] strArrSplit = str.split(" ");
        if (strArrSplit.length != 4) {
            return null;
        }
        try {
            long j = Long.parseLong(strArrSplit[0]);
            String str2 = strArrSplit[1];
            int i = Integer.parseInt(strArrSplit[2]);
            int i2 = Integer.parseInt(strArrSplit[3]);
            if (i2 >= 0 && i2 < C1265440ivT.LJIILL.length) {
                return LIZ(i, i2, j, str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.tra8.ActivityLifecycle$LifecycleTrace", "formatLine", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    public static String LIZ(int i, int i2, long j, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DateUtils.getDateInstance().format(new Date(j)));
        sb.append(" : ");
        sb.append(str);
        sb.append('.');
        sb.append(C1265440ivT.LJIILL[i2]);
        sb.append('@');
        sb.append(Long.toHexString(i));
        return StringBuilderCache.release(sb);
    }
}
