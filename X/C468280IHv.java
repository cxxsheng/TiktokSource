package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;

/* renamed from: X.0IHv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468280IHv {
    public static C0II4 LIZ;

    public static boolean LIZIZ() {
        if (LIZ != null) {
            return true;
        }
        C0II4 c0ii4 = C468320IHz.LIZ.LIZ;
        if (c0ii4 != null) {
            LIZ = c0ii4;
            return true;
        }
        return false;
    }

    public static void LIZ(String str, String str2) {
        if (LIZIZ()) {
            C0II4 c0ii4 = LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("YZ_ALOG_");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            c0ii4.getClass();
            ALog.i(strRelease, str2);
        }
    }
}
