package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.legoImp.task.MonitorInitTask;

/* renamed from: X.0jQp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1284880jQp implements InterfaceC1284300jPt {
    public final void LIZ(String str, String str2) {
        if (C374201Qr.LIZ && MonitorInitTask.b.contains(str)) {
            return;
        }
        if (str2.length() > 2048) {
            int length = str2.length() / 2048;
            if (str2.length() % 2048 != 0) {
                length++;
            }
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                String strSubstring = str2.substring(i * 2048, Math.min(i2 * 2048, str2.length()));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("long log line = ");
                sb.append(strSubstring);
                ALog.i(str, StringBuilderCache.release(sb));
                i = i2;
            }
            return;
        }
        ALog.i(str, str2);
    }
}
